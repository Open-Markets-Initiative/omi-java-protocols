package omi.euronext.optiq.marketdatagateway.sbe.v5_56.enums;

import java.util.Optional;

/**
 * mMTMarketMechanism
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtMarketMechanism {

    /**
     * Central_Limit_Order_Book
     */
    CENTRAL_LIMIT_ORDER_BOOK((short) 1, "Central_Limit_Order_Book"),

    /**
     * Quote_Driven_Market
     */
    QUOTE_DRIVEN_MARKET((short) 2, "Quote_Driven_Market"),

    /**
     * Dark_Order_Book
     */
    DARK_ORDER_BOOK((short) 3, "Dark_Order_Book"),

    /**
     * Off_Book_including_Voice_or_Messaging_Trading
     */
    OFF_BOOK_INCLUDING_VOICE_OR_MESSAGING_TRADING((short) 4, "Off_Book_including_Voice_or_Messaging_Trading"),

    /**
     * Periodic_Auction_equal_Uncrossing
     */
    PERIODIC_AUCTION_EQUAL_UNCROSSING((short) 5, "Periodic_Auction_equal_Uncrossing"),

    /**
     * Request_for_Quotes
     */
    REQUEST_FOR_QUOTES((short) 6, "Request_for_Quotes"),

    /**
     * Hybrid_System
     */
    HYBRID_SYSTEM((short) 8, "Hybrid_System"),

    /**
     * Any_Other_Excluding_Hybrid
     */
    ANY_OTHER_EXCLUDING_HYBRID((short) 9, "Any_Other_Excluding_Hybrid"),

    /**
     * mMTMarketMechanism
     */
    NO_VALUE((short) 255, "mMTMarketMechanism");

    private final short wire;

    private final String description;

    MmtMarketMechanism(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MmtMarketMechanism> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CENTRAL_LIMIT_ORDER_BOOK);
            case 2 -> Optional.of(QUOTE_DRIVEN_MARKET);
            case 3 -> Optional.of(DARK_ORDER_BOOK);
            case 4 -> Optional.of(OFF_BOOK_INCLUDING_VOICE_OR_MESSAGING_TRADING);
            case 5 -> Optional.of(PERIODIC_AUCTION_EQUAL_UNCROSSING);
            case 6 -> Optional.of(REQUEST_FOR_QUOTES);
            case 8 -> Optional.of(HYBRID_SYSTEM);
            case 9 -> Optional.of(ANY_OTHER_EXCLUDING_HYBRID);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
