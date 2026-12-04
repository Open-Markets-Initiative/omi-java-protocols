package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

/**
 * Call/put option code, left blank for futures.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CallPutCode {

    /**
     * Call
     */
    CALL('C'),

    /**
     * Put
     */
    PUT('P');

    private static final CallPutCode[] BY_WIRE = new CallPutCode[256];

    static {
        for (CallPutCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CallPutCode(char wire) {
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
    public static CallPutCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
