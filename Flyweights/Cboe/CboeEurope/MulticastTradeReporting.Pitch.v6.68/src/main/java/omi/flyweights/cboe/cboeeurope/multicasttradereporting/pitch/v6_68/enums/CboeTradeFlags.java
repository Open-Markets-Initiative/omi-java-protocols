package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

/**
 * Cboe Trade Flags
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CboeTradeFlags {

    /**
     * The trade was reported to Cboe on time and in the Main Session
     */
    ON_TIME_IN_THE_MAIN_SESSION('4'),

    /**
     * The trade was reported to Cboe 'late'
     */
    LATE('5'),

    /**
     * The trade was reported to Cboe out of the Main Session
     */
    OUT_OF_THE_MAIN_SESSION('6'),

    /**
     * The trade was reported to Cboe late and out of the Main Session
     */
    LATE_AND_OUT_OF_THE_MAIN_SESSION('7'),

    /**
     * The trade was reported to Cboe on time, in the Main Session and trade venue is an ESMA non-recognised 3rd Country venue
     */
    ON_TIME_IN_THE_MAIN_SESSION_3_RD_COUNTRY_VENUE('C'),

    /**
     * The trade was reported to Cboe 'late' and trade venue is an ESMA non-recognised 3rd Country venue
     */
    LATE_3_RD_COUNTRY_VENUE('D'),

    /**
     * The trade was reported to Cboe out of the Main Session and trade venue is an ESMA non-recognised 3rd Country venue
     */
    OUT_OF_THE_MAIN_SESSION_3_RD_COUNTRY_VENUE('E'),

    /**
     * The trade was reported to Cboe late, out of the Main Session and trade venue is an ESMA non-recognised 3rd Country venue
     */
    LATE_AND_OUT_OF_THE_MAIN_SESSION_3_RD_COUNTRY_VENUE('F'),

    /**
     * Uk The Trade Was Reported To Cboe On Time And In The Main Session
     */
    UK_THE_TRADE_WAS_REPORTED_TO_CBOE_ON_TIME_AND_IN_THE_MAIN_SESSION('-'),

    /**
     * Uk The Trade Was Reported To Cboe Late
     */
    UK_THE_TRADE_WAS_REPORTED_TO_CBOE_LATE('1'),

    /**
     * Uk The Trade Was Reported To Cboe Out Of The Main Session
     */
    UK_THE_TRADE_WAS_REPORTED_TO_CBOE_OUT_OF_THE_MAIN_SESSION('2'),

    /**
     * Uk The Trade Was Reported To Cboe Late And Out Of The Main Session
     */
    UK_THE_TRADE_WAS_REPORTED_TO_CBOE_LATE_AND_OUT_OF_THE_MAIN_SESSION('3'),

    /**
     * Uk The Trade Was An Execution Against Retail Only Liquidity
     */
    UK_THE_TRADE_WAS_AN_EXECUTION_AGAINST_RETAIL_ONLY_LIQUIDITY('G'),

    /**
     * Eu The Trade Was An Execution Against Retail Only Liquidity
     */
    EU_THE_TRADE_WAS_AN_EXECUTION_AGAINST_RETAIL_ONLY_LIQUIDITY('K');

    private static final CboeTradeFlags[] BY_WIRE = new CboeTradeFlags[256];

    static {
        for (CboeTradeFlags value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CboeTradeFlags(char wire) {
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
    public static CboeTradeFlags get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
