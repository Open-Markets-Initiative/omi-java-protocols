package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums;

/**
 * Identifies the type of an intentional cross.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Internal
     */
    INTERNAL('I'),

    /**
     * Basis
     */
    BASIS('B'),

    /**
     * Contingent
     */
    CONTINGENT('C'),

    /**
     * Derivative Related
     */
    DERIVATIVE_RELATED('D'),

    /**
     * Regular
     */
    REGULAR('R'),

    /**
     * Special Trading Session
     */
    SPECIAL_TRADING_SESSION('S'),

    /**
     * Volume Weighted Average Price
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE('V'),

    /**
     * Trade was not a cross
     */
    DEFAULT(' ');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
