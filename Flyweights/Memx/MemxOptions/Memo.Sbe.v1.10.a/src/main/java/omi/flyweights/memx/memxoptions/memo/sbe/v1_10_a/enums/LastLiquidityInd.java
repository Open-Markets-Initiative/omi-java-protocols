package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * Indicator denoting whether the MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 59 Field Offset Length Type Tag Ref Num Req'd Description referenced order removed liquidity from or added liquidity to the MEMX book.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastLiquidityInd {

    /**
     * Added
     */
    ADDED((short) 1),

    /**
     * Removed
     */
    REMOVED((short) 2),

    /**
     * Routed
     */
    ROUTED((short) 3),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final LastLiquidityInd[] BY_WIRE = new LastLiquidityInd[256];

    static {
        for (LastLiquidityInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LastLiquidityInd(short wire) {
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
    public static LastLiquidityInd get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
