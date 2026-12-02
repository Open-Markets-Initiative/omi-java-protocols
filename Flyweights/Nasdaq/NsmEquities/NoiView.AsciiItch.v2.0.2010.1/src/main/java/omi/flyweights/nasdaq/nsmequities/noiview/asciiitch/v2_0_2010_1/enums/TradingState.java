package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v2_0_2010_1.enums;

/**
 * Indicates the current trading state for the stock.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Halted Or Paused On Nasdaq And All Utp Participants
     */
    HALTED_OR_PAUSED_ON_NASDAQ_AND_ALL_UTP_PARTICIPANTS('H'),

    /**
     * Halted Or Paused On Nasdaq Omx
     */
    HALTED_OR_PAUSED_ON_NASDAQ_OMX('V'),

    /**
     * Quotation Only Period For Cross Sro Halt Or Pause
     */
    QUOTATION_ONLY_PERIOD_FOR_CROSS_SRO_HALT_OR_PAUSE('Q'),

    /**
     * Quotation Only Period For Nasdaq Omx Only Halt Or Pause
     */
    QUOTATION_ONLY_PERIOD_FOR_NASDAQ_OMX_ONLY_HALT_OR_PAUSE('R'),

    /**
     * Trading On Nasdaq Omx
     */
    TRADING_ON_NASDAQ_OMX('T');

    private static final TradingState[] BY_WIRE = new TradingState[256];

    static {
        for (TradingState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingState(char wire) {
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
    public static TradingState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
