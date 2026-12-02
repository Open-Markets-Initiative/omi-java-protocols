package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * mmProtectionReset
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmProtectionReset {

    /**
     * false, N, 0
     */
    FALSE_VALUE((short) 0),

    /**
     * true, Y, 1
     */
    TRUE_VALUE((short) 1);

    private static final MmProtectionReset[] BY_WIRE = new MmProtectionReset[256];

    static {
        for (MmProtectionReset value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmProtectionReset(short wire) {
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
    public static MmProtectionReset get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
