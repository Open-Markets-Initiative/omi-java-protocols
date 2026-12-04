package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_38.enums;

/**
 * requestType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestType {

    /**
     * Set
     */
    SET((short) 1),

    /**
     * Get
     */
    GET((short) 2),

    /**
     * Adjust
     */
    ADJUST((short) 3);

    private static final RequestType[] BY_WIRE = new RequestType[256];

    static {
        for (RequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RequestType(short wire) {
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
    public static RequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
