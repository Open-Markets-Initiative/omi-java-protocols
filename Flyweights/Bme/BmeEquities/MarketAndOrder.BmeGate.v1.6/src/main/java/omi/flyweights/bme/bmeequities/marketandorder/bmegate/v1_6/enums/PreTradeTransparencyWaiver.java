package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Pre-trade transparency waiver
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PreTradeTransparencyWaiver {

    /**
     * Negotiated Trade In Liquid Financial Instruments Nliq
     */
    NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS_NLIQ('0'),

    /**
     * Negotiated Trade In Illiquid Financial Instruments Oilq
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS_OILQ('1'),

    /**
     * Negotiated Trade Subject to Conditions Other Than The Current Market Price "PRIC"
     */
    NEGOTIATED_TRADE_OTHER_THAN_CURRENT_MARKET_PRICE_PRIC('2');

    private static final PreTradeTransparencyWaiver[] BY_WIRE = new PreTradeTransparencyWaiver[256];

    static {
        for (PreTradeTransparencyWaiver value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PreTradeTransparencyWaiver(char wire) {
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
    public static PreTradeTransparencyWaiver get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
