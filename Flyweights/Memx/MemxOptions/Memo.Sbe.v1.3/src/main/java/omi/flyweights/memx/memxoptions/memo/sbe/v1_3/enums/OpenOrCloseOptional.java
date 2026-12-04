package omi.flyweights.memx.memxoptions.memo.sbe.v1_3.enums;

/**
 * OpenOrClose
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenOrCloseOptional {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Close
     */
    CLOSE('C'),

    /**
     * NullValue
     */
    NULL_VALUE('0'),

    /**
     * OpenOrClose
     */
    NO_VALUE('0');

    private static final OpenOrCloseOptional[] BY_WIRE = new OpenOrCloseOptional[256];

    static {
        for (OpenOrCloseOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenOrCloseOptional(char wire) {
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
    public static OpenOrCloseOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
