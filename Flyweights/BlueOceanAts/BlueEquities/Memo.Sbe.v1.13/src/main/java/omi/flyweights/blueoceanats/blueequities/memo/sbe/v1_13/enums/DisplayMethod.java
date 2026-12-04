package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_13.enums;

/**
 * The method used when refreshing displayed quantity of a reserve order; null for a fully displayed order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayMethod {

    /**
     * Initial
     */
    INITIAL('1'),

    /**
     * Random
     */
    RANDOM('3'),

    /**
     * Undisclosed
     */
    UNDISCLOSED('4'),

    /**
     * DisplayMethod
     */
    NO_VALUE('0');

    private static final DisplayMethod[] BY_WIRE = new DisplayMethod[256];

    static {
        for (DisplayMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayMethod(char wire) {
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
    public static DisplayMethod get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
