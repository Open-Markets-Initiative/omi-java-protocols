package omi.flyweights.nasdaq.utdf.output.utp.v1_5.enums;

/**
 * Reason for TT Exemption
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Level2 {

    /**
     * Intermarket Sweep
     */
    INTERMARKET_SWEEP('F'),

    /**
     * Opening Prints
     */
    OPENING_PRINTS('O'),

    /**
     * Derivatively Priced
     */
    DERIVATIVELY_PRICED('4'),

    /**
     * Re-Opening Prints
     */
    RE_OPENING_PRINTS('5'),

    /**
     * Closing Prints
     */
    CLOSING_PRINTS('6'),

    /**
     * Qualified Contingent Trade
     */
    QUALIFIED_CONTINGENT_TRADE('7'),

    /**
     * Placeholder For 611 Exempt
     */
    PLACEHOLDER_FOR_611_EXEMPT('8'),

    /**
     * Corrected Consolidated Close
     */
    CORRECTED_CONSOLIDATED_CLOSE('9'),

    /**
     * Not Available
     */
    NOT_AVAILABLE(' ');

    private static final Level2[] BY_WIRE = new Level2[256];

    static {
        for (Level2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Level2(char wire) {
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
    public static Level2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
