package omi.flyweights.siac.cqs.input.cta.v2_10_b.enums;

/**
 * Identifies the market condition of a quote for a security (Normal, Crossed, or Locked)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCondition {

    /**
     * Normal Auction Market
     */
    NORMAL_AUCTION_MARKET(' '),

    /**
     * Crossed Market
     */
    CROSSED_MARKET('A'),

    /**
     * Locked Market
     */
    LOCKED_MARKET('B');

    private static final MarketCondition[] BY_WIRE = new MarketCondition[256];

    static {
        for (MarketCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCondition(char wire) {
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
    public static MarketCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
