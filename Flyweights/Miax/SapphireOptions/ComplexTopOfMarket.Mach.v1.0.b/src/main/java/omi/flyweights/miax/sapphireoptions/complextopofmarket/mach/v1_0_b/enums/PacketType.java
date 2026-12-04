package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

/**
 * Mach protocol packet type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PacketType {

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

    private static final PacketType[] BY_WIRE = new PacketType[256];

    static {
        for (PacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PacketType(short wire) {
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
    public static PacketType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
