package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums;

/**
 * Trading Action Reasons
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingActionReason {

    /**
     * Normal
     */
    NORMAL('N'),

    /**
     * Volatility Auction
     */
    VOLATILITY_AUCTION('H');

    private static final TradingActionReason[] BY_WIRE = new TradingActionReason[256];

    static {
        for (TradingActionReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingActionReason(char wire) {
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
    public static TradingActionReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
