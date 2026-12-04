package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * This field provides more RestatementReason info when applicable/available.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExtendedRestatementReason {

    /**
     * None
     */
    NONE((short) 0, "None"),

    /**
     * MatchTradeCancelNewest
     */
    MATCH_TRADE_CANCEL_NEWEST((short) 3, "MatchTradeCancelNewest"),

    /**
     * MatchTradeCancelOldest
     */
    MATCH_TRADE_CANCEL_OLDEST((short) 4, "MatchTradeCancelOldest"),

    /**
     * MatchTradeCancelBoth
     */
    MATCH_TRADE_CANCEL_BOTH((short) 6, "MatchTradeCancelBoth"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * ExtendedRestatementReason
     */
    NO_VALUE((short) 255, "ExtendedRestatementReason");

    private final short wire;

    private final String description;

    ExtendedRestatementReason(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<ExtendedRestatementReason> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 3 -> Optional.of(MATCH_TRADE_CANCEL_NEWEST);
            case 4 -> Optional.of(MATCH_TRADE_CANCEL_OLDEST);
            case 6 -> Optional.of(MATCH_TRADE_CANCEL_BOTH);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
