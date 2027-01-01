package omi.flyweights.eurex.t7.xti.fbe.v13_0.enums;

/**
 * Defines the OrdStatus values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW('0'),

    /**
     * Partially filled
     */
    PARTIALLY_FILLED('1'),

    /**
     * Filled
     */
    FILLED('2'),

    /**
     * Cancelled
     */
    CANCELED('4'),

    /**
     * Pending Cancel (i.e. result of Order Cancel Request)
     */
    PENDING_CANCEL('6'),

    /**
     * Suspended
     */
    SUSPENDED('9'),

    /**
     * Pending New
     */
    PENDING_NEW('A'),

    /**
     * Pending Replace
     */
    PENDING_REPLACE('E');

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
