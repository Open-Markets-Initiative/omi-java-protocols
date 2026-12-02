package omi.flyweights.bist.borsaistanbul.geniuminet.glimpse.v2_7.enums;

/**
 * Option type. A value of 0 indicates that Put or Call is undefined for the order book
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PutOrCall {

    /**
     * Undefined
     */
    UNDEFINED((short) 0),

    /**
     * Call
     */
    CALL((short) 1),

    /**
     * Put
     */
    PUT((short) 2);

    private static final PutOrCall[] BY_WIRE = new PutOrCall[256];

    static {
        for (PutOrCall value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PutOrCall(short wire) {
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
    public static PutOrCall get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
