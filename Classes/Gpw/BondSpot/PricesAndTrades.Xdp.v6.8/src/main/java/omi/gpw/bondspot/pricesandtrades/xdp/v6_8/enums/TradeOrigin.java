package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * This field indicates the origin of the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeOrigin {

    /**
     * Orders From The Book
     */
    ORDERS_FROM_THE_BOOK('B', "Orders From The Book"),

    /**
     * Block Trade
     */
    BLOCK_TRADE('O', "Block Trade"),

    /**
     * Ipo Trade
     */
    IPO_TRADE('I', "Ipo Trade"),

    /**
     * Tender Offer Trade
     */
    TENDER_OFFER_TRADE('T', "Tender Offer Trade"),

    /**
     * Biso Trade
     */
    BISO_TRADE('S', "Biso Trade"),

    /**
     * Trade Reporting For Future Use
     */
    TRADE_REPORTING_FOR_FUTURE_USE('R', "Trade Reporting For Future Use");

    private final char wire;

    private final String description;

    TradeOrigin(char wire, String description) {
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
    public static Optional<TradeOrigin> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(ORDERS_FROM_THE_BOOK);
            case 'O' -> Optional.of(BLOCK_TRADE);
            case 'I' -> Optional.of(IPO_TRADE);
            case 'T' -> Optional.of(TENDER_OFFER_TRADE);
            case 'S' -> Optional.of(BISO_TRADE);
            case 'R' -> Optional.of(TRADE_REPORTING_FOR_FUTURE_USE);
            default -> Optional.empty();
        };
    }
}
