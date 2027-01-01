package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingPriceTypeCode {

    /**
     * Closing Price
     */
    CLOSING_PRICE('1'),

    /**
     * Quotation
     */
    QUOTATION('2'),

    /**
     * No Trades
     */
    NO_TRADES('3'),

    /**
     * Quotation of an Issue of which base price is settled with a today's single price
     */
    QUOTATION_WITH_TODAYS_SINGLE_PRICE_AS_BASE_PRICE('4'),

    /**
     * Initial value or not applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Closing Price Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final ClosingPriceTypeCode[] BY_WIRE = new ClosingPriceTypeCode[256];

    static {
        for (ClosingPriceTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingPriceTypeCode(char wire) {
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
    public static ClosingPriceTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
