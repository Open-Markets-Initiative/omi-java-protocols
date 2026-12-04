package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

/**
 * Used for Cross Type Information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SalesConditionModifierLevel2 {

    /**
     * Regular (Last Sale Condition Matrix)
     */
    REGULAR(' '),

    /**
     * Internal
     */
    INTERNAL('I'),

    /**
     * Basis
     */
    BASIS('B'),

    /**
     * Contingent
     */
    CONTINGENT('C'),

    /**
     * VWAP
     */
    VWAP('V'),

    /**
     * Intentional
     */
    INTENTIONAL('X'),

    /**
     * Derivative Related
     */
    DERIVATIVE_RELATED('D');

    private static final SalesConditionModifierLevel2[] BY_WIRE = new SalesConditionModifierLevel2[256];

    static {
        for (SalesConditionModifierLevel2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SalesConditionModifierLevel2(char wire) {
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
    public static SalesConditionModifierLevel2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
