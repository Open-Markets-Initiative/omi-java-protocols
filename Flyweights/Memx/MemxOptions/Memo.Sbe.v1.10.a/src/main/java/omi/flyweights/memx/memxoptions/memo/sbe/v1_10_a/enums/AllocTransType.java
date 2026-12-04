package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Identifies allocation transaction type being requested (New or Replace) RefAllocID 37 20 CHAR 72 C Required when AllocTransType = Replace, contains the IndividualAllocID of the MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 51 Field Offset Length Type Tag Ref Num Req'd Description allocation unit being changed.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AllocTransType {

    /**
     * New
     */
    NEW((short) 0),

    /**
     * Replace
     */
    REPLACE((short) 1),

    /**
     * Cancel
     */
    CANCEL((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final AllocTransType[] BY_WIRE = new AllocTransType[256];

    static {
        for (AllocTransType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AllocTransType(short wire) {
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
    public static AllocTransType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
