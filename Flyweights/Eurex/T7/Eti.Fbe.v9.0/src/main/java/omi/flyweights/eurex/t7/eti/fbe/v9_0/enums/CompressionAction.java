package omi.flyweights.eurex.t7.eti.fbe.v9_0.enums;

/**
 * Defines the CompressionAction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CompressionAction {

    /**
     * Start Compression
     */
    START_COMPRESSION((short) 1),

    /**
     * Commit Compression
     */
    COMMIT_COMPRESSION((short) 2),

    /**
     * Cancel Compression
     */
    CANCEL_COMPRESSION((short) 3),

    /**
     * Inquire Compression
     */
    INQUIRE_COMPRESSION((short) 4),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final CompressionAction[] BY_WIRE = new CompressionAction[256];

    static {
        for (CompressionAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CompressionAction(short wire) {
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
    public static CompressionAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
