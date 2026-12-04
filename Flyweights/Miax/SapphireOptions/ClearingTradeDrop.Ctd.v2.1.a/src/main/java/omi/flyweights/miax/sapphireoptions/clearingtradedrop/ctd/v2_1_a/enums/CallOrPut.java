package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Option leg: Option Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CallOrPut {

    /**
     * Call
     */
    CALL('C'),

    /**
     * Put
     */
    PUT('P'),

    /**
     * Stock leg: ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' ');

    private static final CallOrPut[] BY_WIRE = new CallOrPut[256];

    static {
        for (CallOrPut value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CallOrPut(char wire) {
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
    public static CallOrPut get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
