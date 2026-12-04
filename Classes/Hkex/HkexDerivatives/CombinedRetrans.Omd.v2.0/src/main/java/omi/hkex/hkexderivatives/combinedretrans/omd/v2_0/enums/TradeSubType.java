package omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.enums;

import java.util.Optional;

/**
 * Trade Sub Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeSubType {

    /**
     * Continuous Match
     */
    CONTINUOUS_MATCH((short) 0, "Continuous Match"),

    /**
     * Opening Uncross
     */
    OPENING_UNCROSS((short) 1, "Opening Uncross"),

    /**
     * Block Trade
     */
    BLOCK_TRADE((short) 2, "Block Trade");

    private final short wire;

    private final String description;

    TradeSubType(short wire, String description) {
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
    public static Optional<TradeSubType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(CONTINUOUS_MATCH);
            case 1 -> Optional.of(OPENING_UNCROSS);
            case 2 -> Optional.of(BLOCK_TRADE);
            default -> Optional.empty();
        };
    }
}
