package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Type of limit: 1 = Net Exposure 2 = Long Exposure 3 = Short Exposure 4 = Net Position 5 = Long Position 6 = Short Position
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitType {

    /**
     * Net Exposure
     */
    NET_EXPOSURE('1'),

    /**
     * Long Exposure
     */
    LONG_EXPOSURE('2'),

    /**
     * Short Exposure
     */
    SHORT_EXPOSURE('3'),

    /**
     * Net Position
     */
    NET_POSITION('4'),

    /**
     * Long Position
     */
    LONG_POSITION('5'),

    /**
     * Short Position
     */
    SHORT_POSITION('6');

    private static final LimitType[] BY_WIRE = new LimitType[256];

    static {
        for (LimitType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LimitType(char wire) {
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
    public static LimitType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
