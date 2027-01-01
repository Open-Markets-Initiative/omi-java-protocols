package omi.flyweights.cme.globex.settlements.sbe.v7_0.enums;

/**
 * Put or call indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PutOrCall {

    /**
     * Put or call indicator
     */
    NO_VALUE((short) 255),

    /**
     * Put Option
     */
    PUT((short) 0),

    /**
     * Call Option
     */
    CALL((short) 1);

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
