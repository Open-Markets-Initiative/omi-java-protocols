package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.enums;

/**
 * legPutOrCall
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LegPutOrCall {

    /**
     * Call
     */
    CALL((short) 1),

    /**
     * Put
     */
    PUT((short) 0),

    /**
     * legPutOrCall
     */
    NO_VALUE((short) 255);

    private static final LegPutOrCall[] BY_WIRE = new LegPutOrCall[256];

    static {
        for (LegPutOrCall value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LegPutOrCall(short wire) {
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
    public static LegPutOrCall get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
