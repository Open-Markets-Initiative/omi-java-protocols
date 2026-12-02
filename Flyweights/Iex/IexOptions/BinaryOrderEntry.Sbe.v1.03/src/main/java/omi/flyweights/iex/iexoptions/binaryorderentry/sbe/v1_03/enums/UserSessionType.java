package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * userSessionType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum UserSessionType {

    /**
     * BinaryOrderEntry
     */
    BINARY_ORDER_ENTRY((byte) 1),

    /**
     * MMQuoting
     */
    MM_QUOTING((byte) 2),

    /**
     * Purge
     */
    PURGE((byte) 3);

    private static final UserSessionType[] BY_WIRE = new UserSessionType[256];

    static {
        for (UserSessionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    UserSessionType(byte wire) {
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
    public static UserSessionType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
