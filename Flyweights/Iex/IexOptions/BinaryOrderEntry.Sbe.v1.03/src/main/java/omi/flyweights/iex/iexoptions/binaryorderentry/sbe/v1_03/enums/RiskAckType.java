package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * riskAckType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskAckType {

    /**
     * Solicited
     */
    SOLICITED((byte) 0),

    /**
     * Unsolicited
     */
    UNSOLICITED((byte) 1);

    private static final RiskAckType[] BY_WIRE = new RiskAckType[256];

    static {
        for (RiskAckType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RiskAckType(byte wire) {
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
    public static RiskAckType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
