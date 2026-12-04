package omi.flyweights.miax.miaxoptions.clearingtradedrop.ctd.v2_6_d.enums;

/**
 * Strategy State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyState {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Standard Auction
     */
    STANDARD_AUCTION('A'),

    /**
     * Free Trading
     */
    FREE_TRADING('F'),

    /**
     * C Prime
     */
    C_PRIME('P'),

    /**
     * C C 2 C
     */
    CC2C('X'),

    /**
     * C Qcc
     */
    C_QCC('Q'),

    /**
     * Rfc
     */
    RFC('R'),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final StrategyState[] BY_WIRE = new StrategyState[256];

    static {
        for (StrategyState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrategyState(char wire) {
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
    public static StrategyState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
