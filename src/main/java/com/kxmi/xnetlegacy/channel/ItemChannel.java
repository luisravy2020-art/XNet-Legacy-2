package com.kxmi.xnetlegacy.channel;

import com.kxmi.xnetlegacy.tile.TileConnector;
import java.util.List;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;

/**
 * Transfers items between inventories attached to network connectors.
 * The caller supplies the remaining network-wide item budget.
 */
public final class ItemChannel {
    private ItemChannel() {}

    public static int transfer(ChannelConfig cfg, List<TileConnector> connectors, int maxItems) {
        int budget = Math.max(0, Math.min(maxItems, cfg.getRate()));
        int initialBudget = budget;

        transferLoop:
        for (TileConnector source : connectors) {
            if (budget <= 0) {
                break;
            }
            if (!source.canExtract()) {
                continue;
            }

            TileEntity sourceTile = adjacent(source);
            if (!(sourceTile instanceof IInventory)) {
                continue;
            }

            IInventory from = (IInventory) sourceTile;
            int sourceSide = source.getFacing().getOpposite().ordinal();
            int[] sourceSlots = accessibleSlots(from, sourceSide);

            for (int sourceSlot : sourceSlots) {
                if (budget <= 0) {
                    break transferLoop;
                }
                if (sourceSlot < 0 || sourceSlot >= from.getSizeInventory()) {
                    continue;
                }

                ItemStack stack = from.getStackInSlot(sourceSlot);
                if (stack == null) {
                    continue;
                }
                if (from instanceof ISidedInventory
                        && !((ISidedInventory) from).canExtractItem(sourceSlot, stack, sourceSide)) {
                    continue;
                }

                for (TileConnector destination : connectors) {
                    if (budget <= 0) {
                        break transferLoop;
                    }
                    if (destination == source || !destination.canInsert()) {
                        continue;
                    }

                    TileEntity destinationTile = adjacent(destination);
                    if (destinationTile == sourceTile || !(destinationTile instanceof IInventory)) {
                        continue;
                    }

                    IInventory to = (IInventory) destinationTile;
                    int destinationSide = destination.getFacing().getOpposite().ordinal();
                    int[] destinationSlots = accessibleSlots(to, destinationSide);

                    for (int destinationSlot : destinationSlots) {
                        if (stack == null || budget <= 0) {
                            break;
                        }
                        if (destinationSlot < 0 || destinationSlot >= to.getSizeInventory()) {
                            continue;
                        }
                        if (to instanceof ISidedInventory
                                && !((ISidedInventory) to).canInsertItem(destinationSlot, stack, destinationSide)) {
                            continue;
                        }
                        if (!to.isItemValidForSlot(destinationSlot, stack)) {
                            continue;
                        }

                        ItemStack existing = to.getStackInSlot(destinationSlot);
                        if (existing != null
                                && (!existing.isItemEqual(stack)
                                || !ItemStack.areItemStackTagsEqual(existing, stack))) {
                            continue;
                        }

                        int slotLimit = Math.min(to.getInventoryStackLimit(), stack.getMaxStackSize());
                        int room = slotLimit - (existing == null ? 0 : existing.stackSize);
                        int moved = Math.min(room, Math.min(stack.stackSize,
                                Math.min(budget, destination.getTransferLimit())));
                        if (moved <= 0) {
                            continue;
                        }

                        if (existing == null) {
                            ItemStack inserted = stack.copy();
                            inserted.stackSize = moved;
                            to.setInventorySlotContents(destinationSlot, inserted);
                        } else {
                            existing.stackSize += moved;
                            to.setInventorySlotContents(destinationSlot, existing);
                        }

                        stack.stackSize -= moved;
                        budget -= moved;
                        if (stack.stackSize <= 0) {
                            stack = null;
                        }
                        from.setInventorySlotContents(sourceSlot, stack);
                        from.markDirty();
                        to.markDirty();
                    }
                }
            }
        }

        return initialBudget - budget;
    }

    private static int[] accessibleSlots(IInventory inventory, int side) {
        if (inventory instanceof ISidedInventory) {
            int[] slots = ((ISidedInventory) inventory).getAccessibleSlotsFromSide(side);
            return slots == null ? new int[0] : slots;
        }

        int[] slots = new int[inventory.getSizeInventory()];
        for (int i = 0; i < slots.length; i++) {
            slots[i] = i;
        }
        return slots;
    }

    private static TileEntity adjacent(TileConnector connector) {
        ForgeDirection direction = connector.getFacing();
        return connector.getWorld().getTileEntity(
                connector.xCoord + direction.offsetX,
                connector.yCoord + direction.offsetY,
                connector.zCoord + direction.offsetZ);
    }
}
