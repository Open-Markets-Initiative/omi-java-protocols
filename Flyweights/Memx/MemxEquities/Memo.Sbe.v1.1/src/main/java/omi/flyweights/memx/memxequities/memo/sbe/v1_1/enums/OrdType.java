package omi.flyweights.memx.memxequities.memo.sbe.v1_1.enums;

/**
 * Type of the order. MEMO SBE v1.12 COPYRIGHT MEMX LLC 2023. ALL RIGHTS RESERVED. 25 Field Offset Length Type Tag Ref Num Req'd Description
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdType {

    /**
     * Market
     */
    MARKET((short) 1),

    /**
     * Limit
     */
    LIMIT((short) 2),

    /**
     * Pegged
     */
    PEGGED((short) 3),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final OrdType[] BY_WIRE = new OrdType[256];

    static {
        for (OrdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrdType(short wire) {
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
    public static OrdType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
