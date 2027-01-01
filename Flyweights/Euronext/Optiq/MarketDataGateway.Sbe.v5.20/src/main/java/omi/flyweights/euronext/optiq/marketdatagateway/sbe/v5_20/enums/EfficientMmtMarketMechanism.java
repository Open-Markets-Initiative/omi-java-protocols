package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_20.enums;

/**
 * efficientMMTMarketMechanism
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EfficientMmtMarketMechanism {

    /**
     * Central_Limit_Order_Book
     */
    CENTRAL_LIMIT_ORDER_BOOK((short) 1),

    /**
     * Quote_Driven_Market
     */
    QUOTE_DRIVEN_MARKET((short) 2),

    /**
     * Dark_Order_Book
     */
    DARK_ORDER_BOOK((short) 3),

    /**
     * Off_Book_including_Voice_or_Messaging_Trading
     */
    OFF_BOOK_INCLUDING_VOICE_OR_MESSAGING_TRADING((short) 4),

    /**
     * Periodic_Auction_equal_Uncrossing
     */
    PERIODIC_AUCTION_EQUAL_UNCROSSING((short) 5),

    /**
     * Request_for_Quotes
     */
    REQUEST_FOR_QUOTES((short) 6),

    /**
     * Other
     */
    OTHER((short) 7),

    /**
     * efficientMMTMarketMechanism
     */
    NO_VALUE((short) 255);

    private static final EfficientMmtMarketMechanism[] BY_WIRE = new EfficientMmtMarketMechanism[256];

    static {
        for (EfficientMmtMarketMechanism value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EfficientMmtMarketMechanism(short wire) {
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
    public static EfficientMmtMarketMechanism get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
