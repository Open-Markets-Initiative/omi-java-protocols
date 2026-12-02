package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_1.enums;

/**
 * Indicates the start or end of communication
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CommunicationStartEndFlag {

    /**
     * Health Check Control
     */
    HEALTH_CHECK_CONTROL((short) 0),

    /**
     * Communication Start
     */
    COMMUNICATION_START((short) 1),

    /**
     * Communication End
     */
    COMMUNICATION_END((short) 2);

    private static final CommunicationStartEndFlag[] BY_WIRE = new CommunicationStartEndFlag[256];

    static {
        for (CommunicationStartEndFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CommunicationStartEndFlag(short wire) {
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
    public static CommunicationStartEndFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
