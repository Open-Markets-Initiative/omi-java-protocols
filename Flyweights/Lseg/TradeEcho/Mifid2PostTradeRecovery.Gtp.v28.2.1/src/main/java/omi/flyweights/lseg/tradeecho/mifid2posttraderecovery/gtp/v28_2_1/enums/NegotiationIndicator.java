package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v28_2_1.enums;

/**
 * Negotiation indicator short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NegotiationIndicator {

    /**
     * Negotiation Trade
     */
    NEGOTIATION_TRADE('N'),

    /**
     * Negotiated Trade In Liquid Financial Instruments
     */
    NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS('1'),

    /**
     * Negotiated Trade In Illiquid Financial Instruments
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS('2'),

    /**
     * Negotiated Trade Subject To Conditions Other Than The Current Market Price
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE('3'),

    /**
     * Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_LARGER_THAN_LIS_BROUGHT_ONTO_A_VENUE('7'),

    /**
     * Negotiated Trade With Pre Trade Transparency Waiver
     */
    NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER('8'),

    /**
     * Not A Negotiated Trade
     */
    NOT_A_NEGOTIATED_TRADE('-');

    private static final NegotiationIndicator[] BY_WIRE = new NegotiationIndicator[256];

    static {
        for (NegotiationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NegotiationIndicator(char wire) {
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
    public static NegotiationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
