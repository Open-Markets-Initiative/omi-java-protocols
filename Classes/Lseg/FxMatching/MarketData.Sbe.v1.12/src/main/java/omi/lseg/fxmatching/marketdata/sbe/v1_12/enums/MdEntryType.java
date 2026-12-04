package omi.lseg.fxmatching.marketdata.sbe.v1_12.enums;

import java.util.Optional;

/**
 * Market Data entry type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryType {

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
     * Opening Price
     */
    OPENINGPRICE('4', "Opening Price"),

    /**
     * Settlement Price
     */
    SETTLEMENTPRICE('6', "Settlement Price"),

    /**
     * Trading Session High Price
     */
    TRADINGSESSIONHIGHPRICE('7', "Trading Session High Price"),

    /**
     * Trading Session Low Price
     */
    TRADINGSESSIONLOWPRICE('8', "Trading Session Low Price"),

    /**
     * Trading Session VWAP
     */
    TRADINGSESSIONVWAP('9', "Trading Session VWAP"),

    /**
     * Trade Volume
     */
    TRADEVOLUME('B', "Trade Volume"),

    /**
     * Open Interest
     */
    OPENINTEREST('C', "Open Interest"),

    /**
     * Implied Bid
     */
    IMPLIEDBID('E', "Implied Bid"),

    /**
     * Implied Offer
     */
    IMPLIEDOFFER('F', "Implied Offer"),

    /**
     * Empty Book
     */
    EMPTYBOOK('J', "Empty Book"),

    /**
     * Session High Bid
     */
    SESSIONHIGHBID('N', "Session High Bid"),

    /**
     * Session Low Offer
     */
    SESSIONLOWOFFER('O', "Session Low Offer"),

    /**
     * Fixing Price
     */
    FIXINGPRICE('W', "Fixing Price"),

    /**
     * Electronic Volume
     */
    ELECTRONICVOLUME('e', "Electronic Volume"),

    /**
     * Threshold Limits and Price Band Variation
     */
    THRESHOLDLIMITSANDPRICEBANDVARIATION('g', "Threshold Limits and Price Band Variation");

    private final char wire;

    private final String description;

    MdEntryType(char wire, String description) {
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
    public static Optional<MdEntryType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(BID);
            case '1' -> Optional.of(OFFER);
            case '2' -> Optional.of(TRADE);
            case '4' -> Optional.of(OPENINGPRICE);
            case '6' -> Optional.of(SETTLEMENTPRICE);
            case '7' -> Optional.of(TRADINGSESSIONHIGHPRICE);
            case '8' -> Optional.of(TRADINGSESSIONLOWPRICE);
            case '9' -> Optional.of(TRADINGSESSIONVWAP);
            case 'B' -> Optional.of(TRADEVOLUME);
            case 'C' -> Optional.of(OPENINTEREST);
            case 'E' -> Optional.of(IMPLIEDBID);
            case 'F' -> Optional.of(IMPLIEDOFFER);
            case 'J' -> Optional.of(EMPTYBOOK);
            case 'N' -> Optional.of(SESSIONHIGHBID);
            case 'O' -> Optional.of(SESSIONLOWOFFER);
            case 'W' -> Optional.of(FIXINGPRICE);
            case 'e' -> Optional.of(ELECTRONICVOLUME);
            case 'g' -> Optional.of(THRESHOLDLIMITSANDPRICEBANDVARIATION);
            default -> Optional.empty();
        };
    }
}
