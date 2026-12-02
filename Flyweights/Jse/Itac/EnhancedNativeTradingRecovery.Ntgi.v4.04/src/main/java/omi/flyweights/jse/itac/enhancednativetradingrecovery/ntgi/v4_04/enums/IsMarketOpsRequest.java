package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Whether the request was submitted by Market Operations
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IsMarketOpsRequest {

    /**
     * No
     */
    NO((short) 0),

    /**
     * Yes
     */
    YES((short) 1);

    private static final IsMarketOpsRequest[] BY_WIRE = new IsMarketOpsRequest[256];

    static {
        for (IsMarketOpsRequest value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IsMarketOpsRequest(short wire) {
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
    public static IsMarketOpsRequest get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
