package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

/**
 * Used for Settlement Terms Information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SalesConditionModifierLevel3 {

    /**
     * Regular (Last Sale Condition Matrix)
     */
    REGULAR(' '),

    /**
     * Cash Today
     */
    CASH_TODAY('T'),

    /**
     * Cash Tomorrow
     */
    CASH_TOMORROW('C'),

    /**
     * Delayed Delivery
     */
    DELAYED_DELIVERY('D');

    private static final SalesConditionModifierLevel3[] BY_WIRE = new SalesConditionModifierLevel3[256];

    static {
        for (SalesConditionModifierLevel3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SalesConditionModifierLevel3(char wire) {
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
    public static SalesConditionModifierLevel3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
