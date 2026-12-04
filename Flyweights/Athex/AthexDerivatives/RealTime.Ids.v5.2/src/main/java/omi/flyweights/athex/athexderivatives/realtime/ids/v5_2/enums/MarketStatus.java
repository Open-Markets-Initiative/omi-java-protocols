package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The Market status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketStatus {

    /**
     * Pre-Call
     */
    PRE_CALL('P'),

    /**
     * Projected Auction
     */
    PROJECTED_AUCTION('J'),

    /**
     * Continuous / Auction Event
     */
    CONTINUOUS('T'),

    /**
     * Closing Price Trading
     */
    CLOSING_PRICE_TRADING('C'),

    /**
     * Run Off, signalling the conclusion of all trading activity pertinent to the instruments listed under the given market
     */
    RUN_OFF('R'),

    /**
     * End of Day
     */
    END_OF_DAY('E'),

    /**
     * Halt
     */
    HALT('H');

    private static final MarketStatus[] BY_WIRE = new MarketStatus[256];

    static {
        for (MarketStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketStatus(char wire) {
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
    public static MarketStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
