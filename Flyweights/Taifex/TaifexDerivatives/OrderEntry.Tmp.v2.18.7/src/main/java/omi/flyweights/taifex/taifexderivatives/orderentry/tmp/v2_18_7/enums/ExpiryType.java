package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

/**
 * Expiry type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExpiryType {

    /**
     * Flexible European Style Exercise Cash Settlement
     */
    FLEXIBLE_EUROPEAN_STYLE_EXERCISE_CASH_SETTLEMENT('X');

    private static final ExpiryType[] BY_WIRE = new ExpiryType[256];

    static {
        for (ExpiryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExpiryType(char wire) {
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
    public static ExpiryType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
