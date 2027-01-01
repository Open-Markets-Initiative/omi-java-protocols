package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums;

/**
 * rFQUpdateType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqUpdateType {

    /**
     * New
     */
    NEW((short) 1),

    /**
     * Cancelled_by_the_RFQ_issuer
     */
    CANCELLED_BY_THE_RFQ_ISSUER((short) 2),

    /**
     * Expired
     */
    EXPIRED((short) 3),

    /**
     * Partially_or_Fully_Matched
     */
    PARTIALLY_OR_FULLY_MATCHED((short) 4);

    private static final RfqUpdateType[] BY_WIRE = new RfqUpdateType[256];

    static {
        for (RfqUpdateType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqUpdateType(short wire) {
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
    public static RfqUpdateType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
