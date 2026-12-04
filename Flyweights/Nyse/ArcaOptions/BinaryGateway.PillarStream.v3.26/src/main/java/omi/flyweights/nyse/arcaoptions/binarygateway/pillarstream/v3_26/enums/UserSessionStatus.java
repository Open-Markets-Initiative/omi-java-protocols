package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Status of the gateway session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserSessionStatus {

    /**
     * Permission to open read/write streams
     */
    ACTIVE((short) 1),

    /**
     * Permission to open read-only streams
     */
    INACTIVE((short) 2),

    /**
     * Prospect status with read-only access
     */
    PROSPECT((short) 3);

    private static final UserSessionStatus[] BY_WIRE = new UserSessionStatus[256];

    static {
        for (UserSessionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UserSessionStatus(short wire) {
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
    public static UserSessionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
