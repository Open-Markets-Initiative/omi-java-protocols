package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * M = Midpoint Peg; R = Primary Peg; x = Minimum Price Improvement; S = Seek Price Improvement; L = M-ELO (CXC Only); o = Odd Lot Liquidity Providing (OLP) (CXD Only)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PegType {

    /**
     * Midpoint Peg
     */
    MIDPOINT_PEG('M'),

    /**
     * Primary Peg
     */
    PRIMARY_PEG('R'),

    /**
     * Minimum Price Improvement
     */
    MINIMUM_PRICE_IMPROVEMENT('x'),

    /**
     * Seek Price Improvement
     */
    SEEK_PRICE_IMPROVEMENT('S'),

    /**
     * M-ELO (CXC Only)
     */
    M_ELO('L'),

    /**
     * Odd Lot Liquidity Providing (OLP) (CXD Only)
     */
    ODD_LOT_LIQUIDITY_PROVIDING('o');

    private static final PegType[] BY_WIRE = new PegType[256];

    static {
        for (PegType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PegType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PegType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
