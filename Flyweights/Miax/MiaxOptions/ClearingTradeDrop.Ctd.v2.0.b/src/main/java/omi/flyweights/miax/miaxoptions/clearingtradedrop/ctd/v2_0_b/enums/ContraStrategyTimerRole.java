package omi.flyweights.miax.miaxoptions.clearingtradedrop.ctd.v2_0_b.enums;

/**
 * When the liquidity is involved in a trade occurring in a Complex Auction as defined in field Strategy Auction Type, this field contains the role of the liquidity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraStrategyTimerRole {

    /**
     * Auction Initiator
     */
    INITIATOR('I'),

    /**
     * Joiner (un-related) on the same side of initiator and received after auction started
     */
    JOINER('J'),

    /**
     * Pre-existing on the same side of initiator and received before auction started
     */
    PRE_EXISTING_ON_SAME_SIDE('T'),

    /**
     * Pre-existing on opposite side of Initiator and received before auction started
     */
    PRE_EXISTING_ON_OPPOSITE_SIDE('B'),

    /**
     * Un-related on opposite side of Initiator and received after auction started
     */
    UN_RELATED_ON_OPPOSITE_SIDE('A'),

    /**
     * Response on opposite side of Initiator and received after event started
     */
    RESPONSE_ON_OPPOSITE_SIDE('R'),

    /**
     * Response on the same side of initiator and received after auction started
     */
    RESPONSE_ON_SAME_SIDE('G'),

    /**
     * These are possible values in all other situations: ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' '),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final ContraStrategyTimerRole[] BY_WIRE = new ContraStrategyTimerRole[256];

    static {
        for (ContraStrategyTimerRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraStrategyTimerRole(char wire) {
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
    public static ContraStrategyTimerRole get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
