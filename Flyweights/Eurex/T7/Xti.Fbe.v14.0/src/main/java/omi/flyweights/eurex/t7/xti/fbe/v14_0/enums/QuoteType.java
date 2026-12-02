package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the QuoteType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteType {

    /**
     * Indicative (for Continuous Auction Issuer trading model and Eurex/Xetra EnLight only)
     */
    INDICATIVE((short) 0),

    /**
     * Tradeable
     */
    TRADEABLE((short) 1),

    /**
     * Tradeable(Matching) - for Continuous Auction trading models only
     */
    TRADEABLE_MATCHING((short) 101),

    /**
     * Tradeable(Price without turnover) - for Continuous Auction trading models only
     */
    TRADEABLE_PWT((short) 102),

    /**
     * Special Auction
     */
    SPECIAL_AUCTION((short) 103),

    /**
     * PWT within Special Auction
     */
    PW_TWITHIN_SPECIAL_AUCTION((short) 104),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteType[] BY_WIRE = new QuoteType[256];

    static {
        for (QuoteType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteType(short wire) {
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
    public static QuoteType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
