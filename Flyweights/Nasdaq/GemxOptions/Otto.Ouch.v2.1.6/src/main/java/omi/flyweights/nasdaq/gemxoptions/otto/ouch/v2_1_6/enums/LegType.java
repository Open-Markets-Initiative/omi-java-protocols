package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * Defines the LegType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegType {

    /**
     * Option
     */
    OPTION('O'),

    /**
     * Stock
     */
    STOCK('S');

    private static final LegType[] BY_WIRE = new LegType[256];

    static {
        for (LegType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegType(char wire) {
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
    public static LegType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
