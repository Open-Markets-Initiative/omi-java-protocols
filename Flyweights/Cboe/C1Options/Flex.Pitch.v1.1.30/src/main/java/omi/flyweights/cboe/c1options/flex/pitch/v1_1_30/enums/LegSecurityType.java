package omi.flyweights.cboe.c1options.flex.pitch.v1_1_30.enums;

/**
 * The instrument type of this leg.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegSecurityType {

    /**
     * Flex Option
     */
    FLEX_OPTION('X'),

    /**
     * Equity
     */
    EQUITY('E'),

    /**
     * Listed Option
     */
    LISTED_OPTION('O');

    private static final LegSecurityType[] BY_WIRE = new LegSecurityType[256];

    static {
        for (LegSecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegSecurityType(char wire) {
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
    public static LegSecurityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
