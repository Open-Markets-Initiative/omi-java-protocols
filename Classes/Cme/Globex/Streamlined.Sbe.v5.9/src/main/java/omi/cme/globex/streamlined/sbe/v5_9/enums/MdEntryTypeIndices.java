package omi.cme.globex.streamlined.sbe.v5_9.enums;

import java.util.Optional;

/**
 * Indicates Market Data Entry Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryTypeIndices {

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
     * Index Value
     */
    INDEX_VALUE('3', "Index Value"),

    /**
     * Opening Value
     */
    OPENING_VALUE('4', "Opening Value"),

    /**
     * Closing Price
     */
    CLOSING_PRICE('5', "Closing Price"),

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE('6', "Settlement Price"),

    /**
     * Session High Price
     */
    SESSION_HIGH_PRICE('7', "Session High Price"),

    /**
     * Session Low Price
     */
    SESSION_LOW_PRICE('8', "Session Low Price"),

    /**
     * Trade Volume
     */
    TRADE_VOLUME('e', "Trade Volume");

    private final char wire;

    private final String description;

    MdEntryTypeIndices(char wire, String description) {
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
    public static Optional<MdEntryTypeIndices> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(BID);
            case '1' -> Optional.of(OFFER);
            case '2' -> Optional.of(TRADE);
            case '3' -> Optional.of(INDEX_VALUE);
            case '4' -> Optional.of(OPENING_VALUE);
            case '5' -> Optional.of(CLOSING_PRICE);
            case '6' -> Optional.of(SETTLEMENT_PRICE);
            case '7' -> Optional.of(SESSION_HIGH_PRICE);
            case '8' -> Optional.of(SESSION_LOW_PRICE);
            case 'e' -> Optional.of(TRADE_VOLUME);
            default -> Optional.empty();
        };
    }
}
