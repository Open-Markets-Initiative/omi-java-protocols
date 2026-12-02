package omi.flyweights.eurex.t7.xti.fbe.v12_0.enums;

/**
 * Defines the QuoteCancelReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteCancelReason {

    /**
     * Expired
     */
    EXPIRED((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteCancelReason[] BY_WIRE = new QuoteCancelReason[256];

    static {
        for (QuoteCancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteCancelReason(short wire) {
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
    public static QuoteCancelReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
