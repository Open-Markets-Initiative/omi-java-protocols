package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_24.enums;

/**
 * ‘1’ The trade was reported to Cboe ‘late’, ‘2’ The trade was reported to Cboe out of the Main Session, ‘3’ The trade was reported to Cboe late and out of the Main Session ‘-’ otherwise. NOTE:2and3are not valid values on the Trade Reporting Facility.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CboeTradeTimingIndicator {

    /**
     * The Trade Was Reported To Cboe Late
     */
    THE_TRADE_WAS_REPORTED_TO_CBOE_LATE('1'),

    /**
     * The Trade Was Reported To Cboe Out Of The Main Session
     */
    THE_TRADE_WAS_REPORTED_TO_CBOE_OUT_OF_THE_MAIN_SESSION('2'),

    /**
     * The Trade Was Reported To Cboe Late And Out Of The Main Session
     */
    THE_TRADE_WAS_REPORTED_TO_CBOE_LATE_AND_OUT_OF_THE_MAIN_SESSION('3'),

    /**
     * Otherwise Note 2and 3are Not Valid Values On The Trade Reporting Facility
     */
    OTHERWISE_NOTE_2_AND_3_ARE_NOT_VALID_VALUES_ON_THE_TRADE_REPORTING_FACILITY('-');

    private static final CboeTradeTimingIndicator[] BY_WIRE = new CboeTradeTimingIndicator[256];

    static {
        for (CboeTradeTimingIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CboeTradeTimingIndicator(char wire) {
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
    public static CboeTradeTimingIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
