package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * subsessionType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SubsessionType {

    /**
     * ClientToGateway
     */
    CLIENT_TO_GATEWAY((byte) 0),

    /**
     * GatewayToClient
     */
    GATEWAY_TO_CLIENT((byte) 1),

    /**
     * ReferenceData
     */
    REFERENCE_DATA((byte) 2);

    private static final SubsessionType[] BY_WIRE = new SubsessionType[256];

    static {
        for (SubsessionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SubsessionType(byte wire) {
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
    public static SubsessionType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
