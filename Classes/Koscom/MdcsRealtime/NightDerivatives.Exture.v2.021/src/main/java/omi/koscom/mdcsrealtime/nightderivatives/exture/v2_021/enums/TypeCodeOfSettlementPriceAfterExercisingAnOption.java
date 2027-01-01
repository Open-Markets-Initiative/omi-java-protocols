package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Type Code of Settlement Price after Exercising an Option 1: KOSPI200 Closing Price Index 2: No KOSPI200 3: Sprecial Quotation 4: Adjusted closing price 5: closing price on the recent day.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeCodeOfSettlementPriceAfterExercisingAnOption {

    /**
     * Kospi 200 Closing Price Index
     */
    KOSPI_200_CLOSING_PRICE_INDEX('1', "Kospi 200 Closing Price Index"),

    /**
     * No Kospi 200
     */
    NO_KOSPI_200('2', "No Kospi 200"),

    /**
     * Special Quotation
     */
    SPECIAL_QUOTATION('3', "Special Quotation"),

    /**
     * Adjusted Closing Price
     */
    ADJUSTED_CLOSING_PRICE('4', "Adjusted Closing Price"),

    /**
     * Closing Price On The Recent Day
     */
    CLOSING_PRICE_ON_THE_RECENT_DAY('5', "Closing Price On The Recent Day");

    private final char wire;

    private final String description;

    TypeCodeOfSettlementPriceAfterExercisingAnOption(char wire, String description) {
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
    public static Optional<TypeCodeOfSettlementPriceAfterExercisingAnOption> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(KOSPI_200_CLOSING_PRICE_INDEX);
            case '2' -> Optional.of(NO_KOSPI_200);
            case '3' -> Optional.of(SPECIAL_QUOTATION);
            case '4' -> Optional.of(ADJUSTED_CLOSING_PRICE);
            case '5' -> Optional.of(CLOSING_PRICE_ON_THE_RECENT_DAY);
            default -> Optional.empty();
        };
    }
}
