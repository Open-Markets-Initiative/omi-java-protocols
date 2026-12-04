package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MDEntryType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryTypeOptional {

    /**
     * Bid
     */
    BID('0', "Bid"),

    /**
     * Offer
     */
    OFFER('1', "Offer"),

    /**
     * Trade
     */
    TRADE('2', "Trade"),

    /**
     * OpeningPrice
     */
    OPENING_PRICE('4', "OpeningPrice"),

    /**
     * ClosingPrice
     */
    CLOSING_PRICE('5', "ClosingPrice"),

    /**
     * HighPrice
     */
    HIGH_PRICE('7', "HighPrice"),

    /**
     * LowPrice
     */
    LOW_PRICE('8', "LowPrice"),

    /**
     * VWAP
     */
    VWAP('9', "VWAP"),

    /**
     * LastTradedPrice
     */
    LAST_TRADED_PRICE('g', "LastTradedPrice"),

    /**
     * NullMarket
     */
    NULL_MARKET('J', "NullMarket"),

    /**
     * MDEntryType
     */
    NO_VALUE('0', "MDEntryType");

    private final char wire;

    private final String description;

    MdEntryTypeOptional(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<MdEntryTypeOptional> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(BID);
            case '1' -> Optional.of(OFFER);
            case '2' -> Optional.of(TRADE);
            case '4' -> Optional.of(OPENING_PRICE);
            case '5' -> Optional.of(CLOSING_PRICE);
            case '7' -> Optional.of(HIGH_PRICE);
            case '8' -> Optional.of(LOW_PRICE);
            case '9' -> Optional.of(VWAP);
            case 'g' -> Optional.of(LAST_TRADED_PRICE);
            case 'J' -> Optional.of(NULL_MARKET);
            default -> Optional.empty();
        };
    }
}
