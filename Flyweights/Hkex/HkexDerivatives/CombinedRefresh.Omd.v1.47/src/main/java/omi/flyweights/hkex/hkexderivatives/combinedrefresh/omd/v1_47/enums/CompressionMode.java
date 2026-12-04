package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums;

/**
 * Indicates if compression is applied on messages in the packet
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CompressionMode {

    /**
     * No compression applied on messages in the packet
     */
    NO_COMPRESSION_APPLIED((short) 0),

    /**
     * Compression applied on messages in the packet
     */
    COMPRESSION_APPLIED((short) 1);

    private static final CompressionMode[] BY_WIRE = new CompressionMode[256];

    static {
        for (CompressionMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CompressionMode(short wire) {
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
    public static CompressionMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
