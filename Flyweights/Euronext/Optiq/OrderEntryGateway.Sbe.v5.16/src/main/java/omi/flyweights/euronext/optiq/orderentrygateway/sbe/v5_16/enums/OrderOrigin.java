package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums;

/**
 * orderOrigin
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderOrigin {

    /**
     * COB
     */
    COB((short) 1),

    /**
     * LP_Answer
     */
    LP_ANSWER((short) 2),

    /**
     * orderOrigin
     */
    NO_VALUE((short) 255);

    private static final OrderOrigin[] BY_WIRE = new OrderOrigin[256];

    static {
        for (OrderOrigin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderOrigin(short wire) {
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
    public static OrderOrigin get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
