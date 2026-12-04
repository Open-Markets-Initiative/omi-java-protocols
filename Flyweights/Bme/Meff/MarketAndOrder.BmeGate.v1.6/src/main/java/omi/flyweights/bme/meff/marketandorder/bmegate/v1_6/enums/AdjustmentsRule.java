package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Adjustments rule
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AdjustmentsRule {

    /**
     * Extraordinary Dividend Adjustments Only
     */
    EXTRAORDINARY_DIVIDEND_ADJUSTMENTS_ONLY('E'),

    /**
     * Total
     */
    TOTAL('T');

    private static final AdjustmentsRule[] BY_WIRE = new AdjustmentsRule[256];

    static {
        for (AdjustmentsRule value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AdjustmentsRule(char wire) {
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
    public static AdjustmentsRule get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
