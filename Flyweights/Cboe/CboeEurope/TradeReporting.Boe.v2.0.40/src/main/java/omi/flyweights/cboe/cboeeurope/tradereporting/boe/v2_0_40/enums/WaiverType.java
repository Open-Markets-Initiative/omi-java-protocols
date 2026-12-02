package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums;

/**
 * Defines the WaiverType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WaiverType {

    /**
     * No Waiver Type
     */
    NO_WAIVER_TYPE('-'),

    /**
     * Negotiated Trade in Liquid Instrument (for MTF only) (NLIQ)
     */
    NEGOTIATED_TRADE_IN_LIQUID_INSTRUMENT('0'),

    /**
     * Negotiated Trade in Illiquid Instrument (for MTF only) (OILQ)
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_INSTRUMENT('1'),

    /**
     * Negotiated Trade Subject to Conditions Other Than the Current Market Price (for MTF only) (PRIC)
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE('2'),

    /**
     * Negotiated Trade Subject to a Pre-Trade Transparency Waiver (for UK MTF only) (NETW)
     */
    NEGOTIATED_TRADE_SUBJECT_TO_A_PRE_TRADE_TRANSPARENCY_WAIVER('8'),

    /**
     * Negotiated Trade Larger Than LIS Brought Onto a Venue for which Pre-Trade Transparency Can be Waived (NTLS). Implies NETW. (For UK MTF only.)
     */
    NEGOTIATED_TRADE_LARGER_THAN_LIS_BROUGHT_ONTO_A_VENUE_FOR_WHICH_PRE_TRADE_TRANSPARENCY_CAN_BE_WAIVED('c'),

    /**
     * Reference Price (Dark Book) (for MTF only) (RFPT)
     */
    REFERENCE_PRICE('3'),

    /**
     * Pre-Trade Transparency Waiver for Illiquid Instrument (for SI only) (ILQD) (Deprecated)
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT('4'),

    /**
     * Pre-Trade Transparency Waiver for Above Standard Mar- ket Size (for SI only) (SIZE) (Deprecated)
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ABOVE_STANDARD_MARKET_SIZE('5'),

    /**
     * Pre-Trade Transparency Waiver for Illiquid Instrument (for SI only) (ILQD) AND Pre-Trade Transparency Waiver for Above Standard Market Size (for SI only) (SIZE) (Deprecated) Note, the values 4, 5 or B can only be used for EU APA with TradeTime set to a date before 2 March 2026 Negotiated Trade Indicators and Pre-Trade Transparency Waivers are MMT Level 3.2 values. Reference Price is a MMT Level 3.5 value. ALL values are mutually exclusive and so only one may be requested. The Negotiated Trade Indicators (NLIQ, OILQ, PRIC, NETW) and Reference Price Waiver (RFPT) are MTF Only. For MTF reporting to UK APA, the new Negotiated Trade Subject to a Pre-Trade Transparency Waiver (NETW) should be used instead of NLIQ, OLIQ and PRIC. The Pre-Trade Transparency Waivers ILQD and SIZE are SI Only. If both ILQD and SIZE are required then the discrete value B must be used. The business confirmation contains the waiver(s) that have been appplied.
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT_AND_FOR_ABOVE_STANDARD_MARKET_SIZE('B');

    private static final WaiverType[] BY_WIRE = new WaiverType[256];

    static {
        for (WaiverType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WaiverType(char wire) {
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
    public static WaiverType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
