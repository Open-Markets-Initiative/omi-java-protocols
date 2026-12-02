package omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.enums;

/**
 * C = Call P = Put
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CallPutIndicator {

    /**
     * Call
     */
    CALL('C'),

    /**
     * Put
     */
    PUT('P');

    private static final CallPutIndicator[] BY_WIRE = new CallPutIndicator[256];

    static {
        for (CallPutIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CallPutIndicator(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CallPutIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
