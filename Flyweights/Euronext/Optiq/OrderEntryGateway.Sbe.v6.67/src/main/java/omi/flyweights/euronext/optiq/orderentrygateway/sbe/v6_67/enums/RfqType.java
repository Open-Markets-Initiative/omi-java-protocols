package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_67.enums;

/**
 * rFQType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqType {

    /**
     * Manual_RFQ
     */
    MANUAL_RFQ((short) 1),

    /**
     * Auto_RFQ
     */
    AUTO_RFQ((short) 2),

    /**
     * rFQType
     */
    NO_VALUE((short) 255);

    private static final RfqType[] BY_WIRE = new RfqType[256];

    static {
        for (RfqType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqType(short wire) {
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
    public static RfqType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
