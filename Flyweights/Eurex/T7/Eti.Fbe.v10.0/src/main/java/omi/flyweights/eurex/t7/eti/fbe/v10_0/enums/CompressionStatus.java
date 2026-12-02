package omi.flyweights.eurex.t7.eti.fbe.v10_0.enums;

/**
 * Defines the CompressionStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CompressionStatus {

    /**
     * Open
     */
    OPEN((short) 1),

    /**
     * Executed
     */
    EXECUTED((short) 2),

    /**
     * Cancelled by service provider
     */
    CANCELLED_BY_USER((short) 3),

    /**
     * Cancelled by System
     */
    CANCELLED_BY_SYSTEM((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final CompressionStatus[] BY_WIRE = new CompressionStatus[256];

    static {
        for (CompressionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CompressionStatus(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CompressionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
