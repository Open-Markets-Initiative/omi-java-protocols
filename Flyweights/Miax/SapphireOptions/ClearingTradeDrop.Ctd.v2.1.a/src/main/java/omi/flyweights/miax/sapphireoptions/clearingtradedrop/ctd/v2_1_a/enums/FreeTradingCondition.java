package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Free Trading Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FreeTradingCondition {

    /**
     * Regular
     */
    REGULAR('1'),

    /**
     * Abbo Uncrossed
     */
    ABBO_UNCROSSED('2'),

    /**
     * ‘ ‘ (space) = Not applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final FreeTradingCondition[] BY_WIRE = new FreeTradingCondition[256];

    static {
        for (FreeTradingCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FreeTradingCondition(char wire) {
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
    public static FreeTradingCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
