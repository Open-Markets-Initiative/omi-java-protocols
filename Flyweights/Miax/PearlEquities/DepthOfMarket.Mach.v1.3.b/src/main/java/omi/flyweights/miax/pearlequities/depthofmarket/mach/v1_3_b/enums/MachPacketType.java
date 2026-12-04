package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.enums;

/**
 * Mach packet type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MachPacketType {

    /**
     * Mach Heartbeat Message
     */
    HEARTBEAT((short) 0),

    /**
     * Mach Start Of Session Message; Sequence Number is set to 0
     */
    START_OF_SESSION((short) 1),

    /**
     * Mach end of session Message
     */
    END_OF_SESSION((short) 2),

    /**
     * Mach Application Message
     */
    APPLICATION_MESSAGE((short) 3);

    private static final MachPacketType[] BY_WIRE = new MachPacketType[256];

    static {
        for (MachPacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MachPacketType(short wire) {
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
    public static MachPacketType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
