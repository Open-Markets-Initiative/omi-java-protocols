package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

/**
 * MMT Levels 3.2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NegotiatedTrade {

    /**
     * Nliq Negotiated Trade In Liquid Financial Instruments
     */
    NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS('1'),

    /**
     * Oilq Negotiated Trade In Illiquid Financial Instruments
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS('2'),

    /**
     * Pric Negotiated Trade Subject To Conditions Other Than The Current Market Price
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE('3'),

    /**
     * Nego For Euesma Rts 2 Transactions Which Are Negotiated Privately But Reported Under The Rules Of A Trading Venue
     */
    NEGOTIATED_PRIVATELY_BUT_REPORTED_UNDER_THE_RULES_OF_A_TRADING_VENUE('N'),

    /**
     * Ilqd Pre Trade Transparency Waiver For Illiquid Instrument On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI('4'),

    /**
     * Size Pre Trade Transparency Waiver For Above Standard Market Size On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI('5'),

    /**
     * Ilqd Pre Trade Transparency Waiver For Illiquid Instrument On An Si Size Pre Trade Transparency Waiver For Above Standard Market Size On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVERS_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI_AND_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI('6'),

    /**
     * Not A Negotiated Trade
     */
    NOT_A_NEGOTIATED_TRADE('-'),

    /**
     * Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_LARGER_THAN_LIS_BROUGHT_ONTO_A_VENUE('7'),

    /**
     * Netw Negotiated Trade With Pre Trade Transparency Waiver
     */
    NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER('8'),

    /**
     * Nliq Negotiated Trade In Liquid Financial Instruments Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS_AND_LARGER_THAN_LIS('9'),

    /**
     * Oilq Negotiated Trade In Illiquid Financial Instruments Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS_AND_LARGER_THAN_LIS('a'),

    /**
     * Pric Negotiated Trade Subject To Conditions Other Than The Current Market Price Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE_AND_LARGER_THAN_LIS('b'),

    /**
     * Netw Negotiated Trade With Pre Trade Transparency Waiver Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER_AND_LARGER_THAN_LIS('c');

    private static final NegotiatedTrade[] BY_WIRE = new NegotiatedTrade[256];

    static {
        for (NegotiatedTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NegotiatedTrade(char wire) {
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
    public static NegotiatedTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
