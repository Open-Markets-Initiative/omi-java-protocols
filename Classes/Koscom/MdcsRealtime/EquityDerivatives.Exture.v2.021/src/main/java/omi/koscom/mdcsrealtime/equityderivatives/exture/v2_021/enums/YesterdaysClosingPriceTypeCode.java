package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Regular closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum YesterdaysClosingPriceTypeCode {

    /**
     * Regular Closing Price
     */
    REGULAR_CLOSING_PRICE('1', "Regular Closing Price"),

    /**
     * Quotation
     */
    QUOTATION('2', "Quotation"),

    /**
     * No Trades
     */
    NO_TRADES('3', "No Trades"),

    /**
     * Quotation of an Issue of which base price is settled with a today's single price
     */
    QUOTATION_WITH_TODAYS_SINGLE_PRICE_AS_BASE_PRICE('4', "Quotation of an Issue of which base price is settled with a today's single price");

    private final char wire;

    private final String description;

    YesterdaysClosingPriceTypeCode(char wire, String description) {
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
    public static Optional<YesterdaysClosingPriceTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(REGULAR_CLOSING_PRICE);
            case '2' -> Optional.of(QUOTATION);
            case '3' -> Optional.of(NO_TRADES);
            case '4' -> Optional.of(QUOTATION_WITH_TODAYS_SINGLE_PRICE_AS_BASE_PRICE);
            default -> Optional.empty();
        };
    }
}
