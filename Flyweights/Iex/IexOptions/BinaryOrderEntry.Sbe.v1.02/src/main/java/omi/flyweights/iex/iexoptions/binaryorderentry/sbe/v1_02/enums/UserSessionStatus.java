package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * userSessionStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum UserSessionStatus {

    /**
     * Active
     */
    ACTIVE((byte) 1),

    /**
     * Inactive
     */
    INACTIVE((byte) 2);

    private static final UserSessionStatus[] BY_WIRE = new UserSessionStatus[256];

    static {
        for (UserSessionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    UserSessionStatus(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static UserSessionStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
