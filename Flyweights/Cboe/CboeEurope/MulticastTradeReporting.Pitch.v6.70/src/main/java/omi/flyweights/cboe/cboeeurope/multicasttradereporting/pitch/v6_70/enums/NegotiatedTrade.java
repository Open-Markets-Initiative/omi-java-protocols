package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

/**
 * MMT Levels 3.2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NegotiatedTrade {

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
     * Negotiated Trade Where None Of The Above Apply
     */
    NEGOTIATED_TRADE_WHERE_NONE_OF_THE_ABOVE_APPLY('N'),

    /**
     * Pre Trade Transparency Waiver For Illiquid Instrument On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI('4'),

    /**
     * Pre Trade Transparency Waiver For Above Standard Market Size On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI('5'),

    /**
     * Pre Trade Transparency Waivers For Illiquid Instrument On An Si And Above Standard Market Size On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVERS_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI_AND_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI('6'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-'),

    /**
     * Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NTLS_NEGOTIATED_TRADE_LARGER_THAN_LIS_BROUGHT_ONTO_A_VENUE('7'),

    /**
     * Netw Negotiated Trade With Pre Trade Transparency Waiver
     */
    NETW_NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER('8'),

    /**
     * Nliq Negotiated Trade In Liquid Finan Ntls Negotiated Trade Larger Than Lis Cial Instruments Brought Onto A Venue
     */
    NLIQ_NEGOTIATED_TRADE_IN_LIQUID_FINAN_NTLS_NEGOTIATED_TRADE_LARGER_THAN_LIS_CIAL_INSTRUMENTS_BROUGHT_ONTO_A_VENUE('9'),

    /**
     * Oilq Negotiated Trade In Illiquid Finan Ntls Negotiated Trade Larger Than Lis Cial Instruments Brought Onto A Venue
     */
    OILQ_NEGOTIATED_TRADE_IN_ILLIQUID_FINAN_NTLS_NEGOTIATED_TRADE_LARGER_THAN_LIS_CIAL_INSTRUMENTS_BROUGHT_ONTO_A_VENUE('a'),

    /**
     * Pric Negotiated Trade Subject To Con Ntls Negotiated Trade Larger Than Lis Ditions Other Than The Current Market Brought Onto A Venue Price
     */
    PRIC_NEGOTIATED_TRADE_SUBJECT_TO_CON_NTLS_NEGOTIATED_TRADE_LARGER_THAN_LIS_DITIONS_OTHER_THAN_THE_CURRENT_MARKET_BROUGHT_ONTO_A_VENUE_PRICE('b'),

    /**
     * Netw Negotiated Trade With Pre Ntls Negotiated Trade Larger Than Lis Trade Transparency Waiver Brought Onto A Venue
     */
    NETW_NEGOTIATED_TRADE_WITH_PRE_NTLS_NEGOTIATED_TRADE_LARGER_THAN_LIS_TRADE_TRANSPARENCY_WAIVER_BROUGHT_ONTO_A_VENUE('c');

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
