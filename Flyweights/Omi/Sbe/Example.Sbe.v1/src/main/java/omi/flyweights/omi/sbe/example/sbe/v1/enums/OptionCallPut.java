package omi.flyweights.omi.sbe.example.sbe.v1.enums;

/**
 * optionCallPut
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionCallPut {

    /**
     * CALL
     */
    CALL('C'),

    /**
     * PUT
     */
    PUT('P'),

    /**
     * UNSET
     */
    UNSET('U');

    private static final OptionCallPut[] BY_WIRE = new OptionCallPut[256];

    static {
        for (OptionCallPut value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionCallPut(char wire) {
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
    public static OptionCallPut get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
