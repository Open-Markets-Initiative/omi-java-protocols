package omi.miax.miaxoptions.clearingtradedrop.ctd.v2_0_b.enums;

import java.util.Optional;

/**
 * When the liquidity is involved in a trade occurring in a Complex Auction as defined in field Strategy Auction Type, this field contains the role of the liquidity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraStrategyTimerRole {

    /**
     * Auction Initiator
     */
    INITIATOR('I', "Auction Initiator"),

    /**
     * Joiner (un-related) on the same side of initiator and received after auction started
     */
    JOINER('J', "Joiner (un-related) on the same side of initiator and received after auction started"),

    /**
     * Pre-existing on the same side of initiator and received before auction started
     */
    PRE_EXISTING_ON_SAME_SIDE('T', "Pre-existing on the same side of initiator and received before auction started"),

    /**
     * Pre-existing on opposite side of Initiator and received before auction started
     */
    PRE_EXISTING_ON_OPPOSITE_SIDE('B', "Pre-existing on opposite side of Initiator and received before auction started"),

    /**
     * Un-related on opposite side of Initiator and received after auction started
     */
    UN_RELATED_ON_OPPOSITE_SIDE('A', "Un-related on opposite side of Initiator and received after auction started"),

    /**
     * Response on opposite side of Initiator and received after event started
     */
    RESPONSE_ON_OPPOSITE_SIDE('R', "Response on opposite side of Initiator and received after event started"),

    /**
     * Response on the same side of initiator and received after auction started
     */
    RESPONSE_ON_SAME_SIDE('G', "Response on the same side of initiator and received after auction started"),

    /**
     * These are possible values in all other situations: ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' ', "These are possible values in all other situations: \u2018 \u2018 (space) = N/A (Not Applicable)"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    ContraStrategyTimerRole(char wire, String description) {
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
    public static Optional<ContraStrategyTimerRole> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(INITIATOR);
            case 'J' -> Optional.of(JOINER);
            case 'T' -> Optional.of(PRE_EXISTING_ON_SAME_SIDE);
            case 'B' -> Optional.of(PRE_EXISTING_ON_OPPOSITE_SIDE);
            case 'A' -> Optional.of(UN_RELATED_ON_OPPOSITE_SIDE);
            case 'R' -> Optional.of(RESPONSE_ON_OPPOSITE_SIDE);
            case 'G' -> Optional.of(RESPONSE_ON_SAME_SIDE);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
