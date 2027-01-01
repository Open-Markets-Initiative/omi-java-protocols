package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_67.enums;

/**
 * mMTMarketMechanism
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtMarketMechanism {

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
     * Hybrid_System
     */
    HYBRID_SYSTEM((short) 8),

    /**
     * Any_Other_Excluding_Hybrid
     */
    ANY_OTHER_EXCLUDING_HYBRID((short) 9),

    /**
     * mMTMarketMechanism
     */
    NO_VALUE((short) 255);

    private static final MmtMarketMechanism[] BY_WIRE = new MmtMarketMechanism[256];

    static {
        for (MmtMarketMechanism value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtMarketMechanism(short wire) {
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
    public static MmtMarketMechanism get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
