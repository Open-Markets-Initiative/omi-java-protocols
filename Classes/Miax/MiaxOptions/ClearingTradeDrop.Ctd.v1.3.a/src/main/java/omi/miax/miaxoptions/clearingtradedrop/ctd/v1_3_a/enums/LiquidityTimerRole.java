package omi.miax.miaxoptions.clearingtradedrop.ctd.v1_3_a.enums;

import java.util.Optional;

/**
 * When the liquidity is involved in a trade that occurred in an auction/timer event, this field contains the role of the liquidity in that timer.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LiquidityTimerRole {

    /**
     * Initiator
     */
    INITIATOR('I', "Initiator"),

    /**
     * Joiner on same side as Initiator
     */
    JOINER('J', "Joiner on same side as Initiator"),

    /**
     * Liquidity received before timer on same side as Initiator
     */
    RECEIVED_BEFORE_ON_SAME_SIDE('T', "Liquidity received before timer on same side as Initiator"),

    /**
     * Received on opposite side of Initiator before event started
     */
    RECEIVED_ON_OPPOSITE_SIDE_BEFORE('B', "Received on opposite side of Initiator before event started"),

    /**
     * Received on opposite side of Initiator after event started
     */
    RECEIVED_ON_OPPOSITE_SIDE_AFTER('A', "Received on opposite side of Initiator after event started"),

    /**
     * Received as a response to the event on opposite side of Initiator after event started
     */
    RESPONSE('R', "Received as a response to the event on opposite side of Initiator after event started"),

    /**
     * ‘ ‘ (space) = N/A (Not Applicable)
     */
    NOT_APPLICABLE(' ', "\u2018 \u2018 (space) = N/A (Not Applicable)");

    private final char wire;

    private final String description;

    LiquidityTimerRole(char wire, String description) {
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
    public static Optional<LiquidityTimerRole> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(INITIATOR);
            case 'J' -> Optional.of(JOINER);
            case 'T' -> Optional.of(RECEIVED_BEFORE_ON_SAME_SIDE);
            case 'B' -> Optional.of(RECEIVED_ON_OPPOSITE_SIDE_BEFORE);
            case 'A' -> Optional.of(RECEIVED_ON_OPPOSITE_SIDE_AFTER);
            case 'R' -> Optional.of(RESPONSE);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
