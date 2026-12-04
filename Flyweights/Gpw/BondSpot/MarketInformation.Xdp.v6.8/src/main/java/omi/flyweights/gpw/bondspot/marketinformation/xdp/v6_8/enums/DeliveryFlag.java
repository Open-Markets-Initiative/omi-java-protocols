package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Indicates delivery method, and a client reads it to determine whether the packet is ZliB compressed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DeliveryFlag {

    /**
     * Real Time message (Uncompressed)
     */
    REAL_TIME_MESSAGE_UNCOMPRESSED((short) 0),

    /**
     * Retransmission message (Uncompressed)
     */
    RETRANSMISSION_MESSAGE_UNCOMPRESSED((short) 2),

    /**
     * Real Time message (ZliB Compressed)
     */
    REAL_TIME_MESSAGE_ZLIB_COMPRESSED((short) 16),

    /**
     * Refresh message (ZliB Compressed)
     */
    REFRESH_MESSAGE_ZLIB_COMPRESSED((short) 17),

    /**
     * Retransmission message (Compressed)
     */
    RETRANSMISSION_MESSAGE_COMPRESSED((short) 18);

    private static final DeliveryFlag[] BY_WIRE = new DeliveryFlag[256];

    static {
        for (DeliveryFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DeliveryFlag(short wire) {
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
    public static DeliveryFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
