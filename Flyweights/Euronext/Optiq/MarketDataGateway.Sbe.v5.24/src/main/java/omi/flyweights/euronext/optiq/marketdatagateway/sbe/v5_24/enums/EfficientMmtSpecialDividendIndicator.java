package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24.enums;

/**
 * efficientMMTSpecialDividendIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtSpecialDividendIndicator {

    /**
     * SDIV
     */
    SDIV('E'),

    /**
     * No_Special_Dividend_Trade
     */
    NO_SPECIAL_DIVIDEND_TRADE('-'),

    /**
     * efficientMMTSpecialDividendIndicator
     */
    NO_VALUE('0');

    private static final EfficientMmtSpecialDividendIndicator[] BY_WIRE = new EfficientMmtSpecialDividendIndicator[256];

    static {
        for (EfficientMmtSpecialDividendIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EfficientMmtSpecialDividendIndicator(char wire) {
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
    public static EfficientMmtSpecialDividendIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
