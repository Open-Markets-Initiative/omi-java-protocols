package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums;

/**
 * ordStatus
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdStatus {

    /**
     * NEW
     */
    NEW('0'),

    /**
     * PARTIALLY_FILLED
     */
    PARTIALLY_FILLED('1'),

    /**
     * FILLED
     */
    FILLED('2'),

    /**
     * CANCELED
     */
    CANCELED('4'),

    /**
     * REPLACED
     */
    REPLACED('5'),

    /**
     * REJECTED
     */
    REJECTED('8'),

    /**
     * EXPIRED
     */
    EXPIRED('C'),

    /**
     * RESTATED
     */
    RESTATED('R'),

    /**
     * PREVIOUS_FINAL_STATE
     */
    PREVIOUS_FINAL_STATE('Z');

    private static final OrdStatus[] BY_WIRE = new OrdStatus[256];

    static {
        for (OrdStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdStatus(char wire) {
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
    public static OrdStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
