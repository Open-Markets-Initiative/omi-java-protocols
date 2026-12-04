package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_2_c.enums;

/**
 * Simple Market State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Free Trading
     */
    FREE_TRADING('T'),

    /**
     * Auction
     */
    AUCTION('A'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Non Tradable
     */
    NON_TRADABLE('N'),

    /**
     * ‘ ‘ (space) = Not applicable (for eg: not applicable for manual trades or for stock leg)
     */
    NOT_APPLICABLE(' ');

    private static final MarketState[] BY_WIRE = new MarketState[256];

    static {
        for (MarketState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketState(char wire) {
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
    public static MarketState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
