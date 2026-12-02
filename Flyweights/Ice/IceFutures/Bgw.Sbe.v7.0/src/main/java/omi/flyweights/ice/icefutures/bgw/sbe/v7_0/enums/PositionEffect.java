package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * positionEffect
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PositionEffect {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Close
     */
    CLOSE('C'),

    /**
     * positionEffect
     */
    NO_VALUE('0');

    private static final PositionEffect[] BY_WIRE = new PositionEffect[256];

    static {
        for (PositionEffect value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PositionEffect(char wire) {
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
    public static PositionEffect get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
