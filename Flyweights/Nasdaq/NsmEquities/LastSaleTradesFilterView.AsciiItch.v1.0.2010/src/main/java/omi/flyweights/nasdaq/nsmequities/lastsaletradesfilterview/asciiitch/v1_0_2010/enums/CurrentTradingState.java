package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.enums;

/**
 * Reflects the current trading state for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halted or paused on NASDAQ and all UTP participants
     */
    HALTED_OR_PAUSED_ON_NASDAQ_AND_ALL_UTP_PARTICIPANTS('H'),

    /**
     * Halted or paused on NASDAQ OMX
     */
    HALTED_OR_PAUSED_ON_NASDAQ_OMX('V'),

    /**
     * Quotation only period for cross-SRO halt or pause
     */
    QUOTATION_ONLY_PERIOD_FOR_CROSS_SRO_HALT_OR_PAUSE('Q'),

    /**
     * Quotation only period for NASDAQ OMX only halt or pause
     */
    QUOTATION_ONLY_PERIOD_FOR_NASDAQ_OMX_ONLY_HALT_OR_PAUSE('R'),

    /**
     * Trading on NASDAQ
     */
    TRADING_ON_NASDAQ('T');

    private static final CurrentTradingState[] BY_WIRE = new CurrentTradingState[256];

    static {
        for (CurrentTradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CurrentTradingState(char wire) {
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
    public static CurrentTradingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
