package omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums;

import java.util.Optional;

/**
 * Trade State
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeState {

    /**
     * The trade has been deleted
     */
    GIVEN_UP_TRADE((short) 1, "The trade has been deleted"),

    /**
     * The trade has been rectified
     */
    RECTIFIED((short) 2, "The trade has been rectified"),

    /**
     * Normal
     */
    DELETED((short) 3, "Normal");

    private final short wire;

    private final String description;

    TradeState(short wire, String description) {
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
    public static Optional<TradeState> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(GIVEN_UP_TRADE);
            case 2 -> Optional.of(RECTIFIED);
            case 3 -> Optional.of(DELETED);
            default -> Optional.empty();
        };
    }
}
