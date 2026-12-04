package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * Defines the desired behavior in the event of a wash. The UINT8 Null (0xFF) value disables match trade prevention.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MatchTradePrevention {

    /**
     * CancelNewest
     */
    CANCEL_NEWEST((short) 0, "CancelNewest"),

    /**
     * CancelOldest
     */
    CANCEL_OLDEST((short) 1, "CancelOldest"),

    /**
     * CancelBoth
     */
    CANCEL_BOTH((short) 3, "CancelBoth"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * MatchTradePrevention
     */
    NO_VALUE((short) 255, "MatchTradePrevention");

    private final short wire;

    private final String description;

    MatchTradePrevention(short wire, String description) {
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
    public static Optional<MatchTradePrevention> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(CANCEL_NEWEST);
            case 1 -> Optional.of(CANCEL_OLDEST);
            case 3 -> Optional.of(CANCEL_BOTH);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
