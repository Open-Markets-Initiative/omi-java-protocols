package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_1.enums;

/**
 * The side of this individual leg (multileg security). See Side (54) field for description and values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegSide {

    /**
     * BUY
     */
    BUY('1'),

    /**
     * SELL
     */
    SELL('2'),

    /**
     * The side of this individual leg (multileg security). See Side (54) field for description and values.
     */
    NO_VALUE('0');

    private static final LegSide[] BY_WIRE = new LegSide[256];

    static {
        for (LegSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegSide(char wire) {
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
    public static LegSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
