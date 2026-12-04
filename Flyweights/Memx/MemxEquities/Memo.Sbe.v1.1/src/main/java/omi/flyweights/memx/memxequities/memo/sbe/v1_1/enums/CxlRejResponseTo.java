package omi.flyweights.memx.memxequities.memo.sbe.v1_1.enums;

/**
 * Identifies the request that this cancel reject is responding to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejResponseTo {

    /**
     * OrderCancelRequest
     */
    ORDER_CANCEL_REQUEST((short) 1),

    /**
     * OrderCancelReplaceRequest
     */
    ORDER_CANCEL_REPLACE_REQUEST((short) 2),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final CxlRejResponseTo[] BY_WIRE = new CxlRejResponseTo[256];

    static {
        for (CxlRejResponseTo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CxlRejResponseTo(short wire) {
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
    public static CxlRejResponseTo get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
