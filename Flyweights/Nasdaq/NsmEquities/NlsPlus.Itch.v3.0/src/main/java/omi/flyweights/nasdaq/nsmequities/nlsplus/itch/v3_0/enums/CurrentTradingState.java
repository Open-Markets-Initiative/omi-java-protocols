package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums;

/**
 * Reflects the current trading state for the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halt in effect across all US equity exchanges
     */
    HALTED('H'),

    /**
     * Paused across all US equity markets and Sros, Nasdaq listed securities only
     */
    PAUSED('P'),

    /**
     * Quote only period in effect across all US equity exchanges
     */
    QUOTATION_ONLY('Q'),

    /**
     * Trading on the Nasdaq market
     */
    TRADING('T');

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
