package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums;

/**
 * Sale Condition Modifier Level 2 value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionModifierLevel2 {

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
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final SaleConditionModifierLevel2[] BY_WIRE = new SaleConditionModifierLevel2[256];

    static {
        for (SaleConditionModifierLevel2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionModifierLevel2(char wire) {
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
    public static SaleConditionModifierLevel2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
