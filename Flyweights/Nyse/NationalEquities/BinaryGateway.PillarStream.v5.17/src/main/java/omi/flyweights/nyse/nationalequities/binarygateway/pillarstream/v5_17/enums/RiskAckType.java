package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Indicates whether the acknowledgement is solicited or unsolicited.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskAckType {

    /**
     * Solicited acknowledgement
     */
    SOLICITED((short) 0),

    /**
     * Unsolicited acknowledgement
     */
    UNSOLICITED((short) 1);

    private static final RiskAckType[] BY_WIRE = new RiskAckType[256];

    static {
        for (RiskAckType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RiskAckType(short wire) {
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
    public static RiskAckType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
