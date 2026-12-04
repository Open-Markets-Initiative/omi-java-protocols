package omi.flyweights.miax.miaxoptions.clearingtradedrop.ctd.v1_8_a.enums;

/**
 * When the liquidity is involved in a trade occurring in a MIAX PRIME Auction or Timer Event such as a Route and Liquidity Refresh, this field contains the role of the contra liquidity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraLiquidityTimerRole {

    /**
     * Timer Initiator or PRIME Agency Order or PRIME Qualified Contingent Cross Agency Order
     */
    TIMER_INITIATOR('I'),

    /**
     * Timer Joiner on same side as Timer Initiator
     */
    TIMER_JOINER('J'),

    /**
     * Liquidity received before and on the same side as Timer Initiator or PRIME Agency Order
     */
    RECEIVED_BEFORE_ON_SAME_SIDE('T'),

    /**
     * Received on opposite side of Initiator/Agency order before Timer/Auction started
     */
    RECEIVED_ON_OPPOSITE_SIDE_BEFORE('B'),

    /**
     * Received on opposite side of Initiator/Agency order after Timer/Auction started
     */
    RECEIVED_ON_OPPOSITE_SIDE_AFTER('A'),

    /**
     * Received as a response and on opposite side of Timer Initiator or PRIME Agency Order after event started
     */
    RESPONSE('R'),

    /**
     * Managed interest filled by PRIME Agency order before the auction starts
     */
    MANAGED_INTEREST('E'),

    /**
     * PRIME Contra order that trades with agency order at the end of auction or PRIME Qualified Contingent Cross Contra Order that trades with Agency Order
     */
    PRIME_CONTRA('K'),

    /**
     * Prime Customer Cross
     */
    PRIME_CUSTOMER_CROSS('P'),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' '),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final ContraLiquidityTimerRole[] BY_WIRE = new ContraLiquidityTimerRole[256];

    static {
        for (ContraLiquidityTimerRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraLiquidityTimerRole(char wire) {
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
    public static ContraLiquidityTimerRole get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
