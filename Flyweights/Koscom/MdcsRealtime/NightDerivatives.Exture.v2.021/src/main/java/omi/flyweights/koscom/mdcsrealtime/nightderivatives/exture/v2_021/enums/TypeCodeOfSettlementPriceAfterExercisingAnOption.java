package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * Type Code of Settlement Price after Exercising an Option 1: KOSPI200 Closing Price Index 2: No KOSPI200 3: Sprecial Quotation 4: Adjusted closing price 5: closing price on the recent day.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeCodeOfSettlementPriceAfterExercisingAnOption {

    /**
     * Kospi 200 Closing Price Index
     */
    KOSPI_200_CLOSING_PRICE_INDEX('1'),

    /**
     * No Kospi 200
     */
    NO_KOSPI_200('2'),

    /**
     * Special Quotation
     */
    SPECIAL_QUOTATION('3'),

    /**
     * Adjusted Closing Price
     */
    ADJUSTED_CLOSING_PRICE('4'),

    /**
     * Closing Price On The Recent Day
     */
    CLOSING_PRICE_ON_THE_RECENT_DAY('5');

    private static final TypeCodeOfSettlementPriceAfterExercisingAnOption[] BY_WIRE = new TypeCodeOfSettlementPriceAfterExercisingAnOption[256];

    static {
        for (TypeCodeOfSettlementPriceAfterExercisingAnOption value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeCodeOfSettlementPriceAfterExercisingAnOption(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TypeCodeOfSettlementPriceAfterExercisingAnOption get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
