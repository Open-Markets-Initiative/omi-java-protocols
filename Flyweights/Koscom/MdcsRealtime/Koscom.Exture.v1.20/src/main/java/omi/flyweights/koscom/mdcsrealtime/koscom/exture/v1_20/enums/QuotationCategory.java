package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums;

/**
 * 0:Weighted Avg Price,1:Quotation,2:No Trade.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuotationCategory {

    /**
     * Weighted Average Price
     */
    WEIGHTED_AVERAGE_PRICE('0'),

    /**
     * Quotation
     */
    QUOTATION('1'),

    /**
     * No Trade
     */
    NO_TRADE('2');

    private static final QuotationCategory[] BY_WIRE = new QuotationCategory[256];

    static {
        for (QuotationCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuotationCategory(char wire) {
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
    public static QuotationCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
