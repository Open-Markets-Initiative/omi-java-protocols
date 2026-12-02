package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums;

/**
 * Distinction of Put or Call is set; if the case is futures or combination series, 0 is set
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PutOrCall {

    /**
     * Futures Or Combination Series
     */
    FUTURES_OR_COMBINATION_SERIES((short) 0),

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
