package omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.enums;

/**
 * Indicates the type of price improvement available
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterestFlag {

    /**
     * PI orders available on the buy side
     */
    BUY_SIDE('B'),

    /**
     * PI orders available on the sell side
     */
    SELL_SIDE('S'),

    /**
     * PI orders available on both sides (buy and sell)
     */
    BOTH_SIDES('A'),

    /**
     * No PI orders available
     */
    NO_PI_AVAILABLE('N');

    private static final InterestFlag[] BY_WIRE = new InterestFlag[256];

    static {
        for (InterestFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InterestFlag(char wire) {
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
    public static InterestFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
