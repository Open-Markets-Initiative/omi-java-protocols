package omi.flyweights.nasdaq.nsmequities.qbbo.itch.v2_1_2026.enums;

/**
 * Reflects the current trading state for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentTradingState {

    /**
     * Halted/Paused on Nasdaq and all UTP participants
     */
    HALTED_PAUSED('H'),

    /**
     * Quotation only period for cross-SRO halt or pause
     */
    QUOTATION_ONLY('Q'),

    /**
     * Paused across all U.S. equity markets / SROs (Nasdaq-listed securities only)
     */
    PAUSED('P'),

    /**
     * Trading on Nasdaq Market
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
