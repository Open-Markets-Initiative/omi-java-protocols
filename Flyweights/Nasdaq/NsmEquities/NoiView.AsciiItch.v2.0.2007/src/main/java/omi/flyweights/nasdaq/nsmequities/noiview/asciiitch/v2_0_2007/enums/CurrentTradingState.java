package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v2_0_2007.enums;

/**
 * Reflects the current trading state for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halt In Effect
     */
    HALT_IN_EFFECT('H'),

    /**
     * Quotation Only Period In Effect
     */
    QUOTATION_ONLY_PERIOD_IN_EFFECT('Q'),

    /**
     * Trading On Nasdaq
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
