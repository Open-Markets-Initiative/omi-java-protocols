package omi.flyweights.memx.memxequities.memo.sbe.v1_6.enums;

/**
 * Defines the replenishment size behavior for a reserve order. This should be MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 26 Field Offset Length Type Tag Ref Num Req'd Description null for a fully displayed order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DisplayMethod {

    /**
     * Initial
     */
    INITIAL((short) 1),

    /**
     * Random
     */
    RANDOM((short) 2),

    /**
     * Undisclosed
     */
    UNDISCLOSED((short) 3),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * DisplayMethod
     */
    NO_VALUE((short) 255);

    private static final DisplayMethod[] BY_WIRE = new DisplayMethod[256];

    static {
        for (DisplayMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DisplayMethod(short wire) {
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
    public static DisplayMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
