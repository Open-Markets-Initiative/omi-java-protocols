package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_20.enums;

/**
 * ‘1’ The trade was reported to Bats ‘late’, ‘2’ The trade was reported to Bats out of the Main Session, ‘3’The trade was reported to Bats late and out of the Main Session ‘-’ otherwise. NOTE:2and3are not valid values on the Trade Reporting Facility.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BatsTradeTimingIndicator {

    /**
     * The Trade Was Reported To Bats Late
     */
    THE_TRADE_WAS_REPORTED_TO_BATS_LATE('1'),

    /**
     * The Trade Was Reported To Bats Out Of The Main Session
     */
    THE_TRADE_WAS_REPORTED_TO_BATS_OUT_OF_THE_MAIN_SESSION('2'),

    /**
     * The Trade Was Reported To Bats Late And Out Of The Main Session
     */
    THE_TRADE_WAS_REPORTED_TO_BATS_LATE_AND_OUT_OF_THE_MAIN_SESSION('3'),

    /**
     * Otherwise Note 2and 3are Not Valid Values On The Trade Reporting Facility
     */
    OTHERWISE_NOTE_2_AND_3_ARE_NOT_VALID_VALUES_ON_THE_TRADE_REPORTING_FACILITY('-');

    private static final BatsTradeTimingIndicator[] BY_WIRE = new BatsTradeTimingIndicator[256];

    static {
        for (BatsTradeTimingIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BatsTradeTimingIndicator(char wire) {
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
    public static BatsTradeTimingIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
