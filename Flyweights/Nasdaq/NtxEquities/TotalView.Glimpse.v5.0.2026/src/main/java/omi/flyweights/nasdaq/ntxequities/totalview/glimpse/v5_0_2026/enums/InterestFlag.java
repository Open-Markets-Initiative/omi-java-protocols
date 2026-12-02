package omi.flyweights.nasdaq.ntxequities.totalview.glimpse.v5_0_2026.enums;

/**
 * Retail interest indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterestFlag {

    /**
     * RPI orders available on the buy side
     */
    RPI_ORDERS_AVAILABLE_ON_THE_BUY_SIDE('B'),

    /**
     * RPI orders available on the sell side
     */
    RPI_ORDERS_AVAILABLE_ON_THE_SELL_SIDE('S'),

    /**
     * RPI orders available on both sides (buy and sell)
     */
    RPI_ORDERS_AVAILABLE_ON_BOTH_SIDES_BUY_AND_SELL('A'),

    /**
     * No RPI orders available
     */
    NO_RPI_ORDERS_AVAILABLE('N');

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
