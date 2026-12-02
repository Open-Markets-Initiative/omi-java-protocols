package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * side
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SideOptional {

    /**
     * BUY
     */
    BUY('1'),

    /**
     * SELL
     */
    SELL('2'),

    /**
     * side
     */
    NO_VALUE('0');

    private static final SideOptional[] BY_WIRE = new SideOptional[256];

    static {
        for (SideOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SideOptional(char wire) {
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
    public static SideOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
