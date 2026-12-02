package omi.flyweights.cboe.cxeequities.multicastdepthofbook.pitch.v6_7.enums;

/**
 * MMT Level n/a
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BatsTradeTimingIndicator {

    /**
     * The Trade Was Reported To Bats Chi X Europe Late
     */
    THE_TRADE_WAS_REPORTED_TO_BATS_CHI_X_EUROPE_LATE('1'),

    /**
     * The Trade Was Reported To Bats Chi X Europe Out Of The Main Session
     */
    THE_TRADE_WAS_REPORTED_TO_BATS_CHI_X_EUROPE_OUT_OF_THE_MAIN_SESSION('2'),

    /**
     * The Trade Was Reported To Bats Chi X Europe Late And Out Of The Main Session
     */
    THE_TRADE_WAS_REPORTED_TO_BATS_CHI_X_EUROPE_LATE_AND_OUT_OF_THE_MAIN_SESSION('3'),

    /**
     * Otherwise Note This Flag Is Not Defined By Mmt
     */
    OTHERWISE_NOTE_THIS_FLAG_IS_NOT_DEFINED_BY_MMT('-');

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
