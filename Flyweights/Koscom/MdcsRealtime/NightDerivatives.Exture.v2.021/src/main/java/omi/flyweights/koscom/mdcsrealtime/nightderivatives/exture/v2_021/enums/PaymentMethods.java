package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

/**
 * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PaymentMethods {

    /**
     * Cash
     */
    CASH('C'),

    /**
     * Spot
     */
    SPOT('D'),

    /**
     * Cash + Spot
     */
    CASH_AND_SPOT('A'),

    /**
     * N/A
     */
    NOT_APPLICABLE('O');

    private static final PaymentMethods[] BY_WIRE = new PaymentMethods[256];

    static {
        for (PaymentMethods value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PaymentMethods(char wire) {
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
    public static PaymentMethods get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
