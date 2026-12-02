package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.itch.v3_0_2024.enums;

/**
 * Sale Condition Modifier Level 2, used for SEC Regulation NMS Trade Through Exemption Codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeThroughExemption {

    /**
     * Intermarket Sweep
     */
    INTERMARKET_SWEEP('F'),

    /**
     * Opening Print
     */
    OPENING_PRINT('O'),

    /**
     * Derivative Priced
     */
    DERIVATIVE_PRICED('4'),

    /**
     * Re-Opening Print
     */
    RE_OPENING_PRINT('5'),

    /**
     * Closing Print
     */
    CLOSING_PRINT('6'),

    /**
     * Qualified Contingent Trade (QCT)
     */
    QUALIFIED_CONTINGENT_TRADE('7'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final TradeThroughExemption[] BY_WIRE = new TradeThroughExemption[256];

    static {
        for (TradeThroughExemption value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeThroughExemption(char wire) {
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
    public static TradeThroughExemption get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
