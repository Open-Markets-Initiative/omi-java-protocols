package omi.blueoceanats.blueequities.memo.sbe.v1_14.enums;

import java.util.Optional;

/**
 * Defines the reason for a restatement
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecRestatementReason {

    /**
     * OrderReprice
     */
    ORDER_REPRICE((short) 3, "OrderReprice"),

    /**
     * SelfTradePrevention
     */
    SELF_TRADE_PREVENTION((short) 5, "SelfTradePrevention"),

    /**
     * Other
     */
    OTHER((short) 99, "Other"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    ExecRestatementReason(short wire, String description) {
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
    public static Optional<ExecRestatementReason> fromWire(short wire) {
        return switch (wire) {
            case 3 -> Optional.of(ORDER_REPRICE);
            case 5 -> Optional.of(SELF_TRADE_PREVENTION);
            case 99 -> Optional.of(OTHER);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
