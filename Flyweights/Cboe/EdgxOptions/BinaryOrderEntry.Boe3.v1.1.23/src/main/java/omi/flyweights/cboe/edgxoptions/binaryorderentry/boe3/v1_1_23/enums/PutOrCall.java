package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * When sending Cboe native symbology, set PutOrCall to ASCII NUL (0x00)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PutOrCall {

    /**
     * Put
     */
    PUT('0'),

    /**
     * Call
     */
    CALL('1');

    private static final PutOrCall[] BY_WIRE = new PutOrCall[256];

    static {
        for (PutOrCall value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PutOrCall(char wire) {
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
    public static PutOrCall get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
