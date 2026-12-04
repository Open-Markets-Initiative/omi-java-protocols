package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Status of request (Accepted or Rejected) AllocRejCode 78 2 AllocRejCodeType 88 C Populated when AllocStatus is not set to ‘Accepted’ NoAllocs - - RepeatingGroupDimensions 78 Y The dimensions of the Allocations Repeating Group. ReportedAllocations - - ReportAllocationsGroup N/A Y The allocations assigned to the trade - NOTE: this group contains IndividualAllocIDs for each unit of allocation, used to make further changes on those units. 5.2.11 AllocationInstructionAlert The AllocationInstructionAlert message provides an unsolicited notification of allocations applied to a previously reported Trade or Allocation. It contains the new state of the allocations with any modified fields updated and cleared fields removed. This message is sent to a customer when the contra party has applied a new Allocation Instruction to a Trade or Allocation. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 28
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllocStatus {

    /**
     * Accepted
     */
    ACCEPTED((short) 0),

    /**
     * BlockLevelReject
     */
    BLOCK_LEVEL_REJECT((short) 1),

    /**
     * AccountLevelReject
     */
    ACCOUNT_LEVEL_REJECT((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final AllocStatus[] BY_WIRE = new AllocStatus[256];

    static {
        for (AllocStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AllocStatus(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AllocStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
