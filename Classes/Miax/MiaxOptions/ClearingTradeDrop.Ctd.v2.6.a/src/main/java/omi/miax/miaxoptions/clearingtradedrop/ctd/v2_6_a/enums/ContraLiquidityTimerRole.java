package omi.miax.miaxoptions.clearingtradedrop.ctd.v2_6_a.enums;

import java.util.Optional;

/**
 * When the liquidity is involved in a trade occurring in a MIAX PRIME Auction or Timer Event such as a Route and Liquidity Refresh, this field contains the role of the contra liquidity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraLiquidityTimerRole {

    /**
     * Timer Initiator or PRIME Agency Order or PRIME Qualified Contingent Cross Agency Order
     */
    TIMER_INITIATOR('I', "Timer Initiator or PRIME Agency Order or PRIME Qualified Contingent Cross Agency Order"),

    /**
     * Timer Joiner on same side as Timer Initiator
     */
    TIMER_JOINER('J', "Timer Joiner on same side as Timer Initiator"),

    /**
     * Liquidity received before and on the same side as Timer Initiator or PRIME Agency Order
     */
    RECEIVED_BEFORE_ON_SAME_SIDE('T', "Liquidity received before and on the same side as Timer Initiator or PRIME Agency Order"),

    /**
     * Received on opposite side of Initiator/Agency order before Timer/Auction started
     */
    RECEIVED_ON_OPPOSITE_SIDE_BEFORE('B', "Received on opposite side of Initiator/Agency order before Timer/Auction started"),

    /**
     * Received on opposite side of Initiator/Agency order after Timer/Auction started
     */
    RECEIVED_ON_OPPOSITE_SIDE_AFTER('A', "Received on opposite side of Initiator/Agency order after Timer/Auction started"),

    /**
     * Received as a response and on opposite side of Timer Initiator or PRIME Agency Order after event started
     */
    RESPONSE('R', "Received as a response and on opposite side of Timer Initiator or PRIME Agency Order after event started"),

    /**
     * Managed interest filled by PRIME Agency order before the auction starts
     */
    MANAGED_INTEREST('E', "Managed interest filled by PRIME Agency order before the auction starts"),

    /**
     * PRIME Contra order that trades with agency order at the end of auction or PRIME Qualified Contingent Cross Contra Order that trades with Agency Order
     */
    PRIME_CONTRA('K', "PRIME Contra order that trades with agency order at the end of auction or PRIME Qualified Contingent Cross Contra Order that trades with Agency Order"),

    /**
     * Prime Customer Cross
     */
    PRIME_CUSTOMER_CROSS('P', "Prime Customer Cross"),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = N/A (Not Applicable)"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    ContraLiquidityTimerRole(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ContraLiquidityTimerRole> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(TIMER_INITIATOR);
            case 'J' -> Optional.of(TIMER_JOINER);
            case 'T' -> Optional.of(RECEIVED_BEFORE_ON_SAME_SIDE);
            case 'B' -> Optional.of(RECEIVED_ON_OPPOSITE_SIDE_BEFORE);
            case 'A' -> Optional.of(RECEIVED_ON_OPPOSITE_SIDE_AFTER);
            case 'R' -> Optional.of(RESPONSE);
            case 'E' -> Optional.of(MANAGED_INTEREST);
            case 'K' -> Optional.of(PRIME_CONTRA);
            case 'P' -> Optional.of(PRIME_CUSTOMER_CROSS);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
