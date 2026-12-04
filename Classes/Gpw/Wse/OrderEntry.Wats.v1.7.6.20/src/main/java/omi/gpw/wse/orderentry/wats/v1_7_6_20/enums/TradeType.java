package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Type of trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * Privately negotiated trade
     */
    PRIVATELY_NEGOTIATED_TRADE((short) 22, "Privately negotiated trade"),

    /**
     * Block trade
     */
    BLOCK_TRADE((short) 38, "Block trade");

    private final short wire;

    private final String description;

    TradeType(short wire, String description) {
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
    public static Optional<TradeType> fromWire(short wire) {
        return switch (wire) {
            case 22 -> Optional.of(PRIVATELY_NEGOTIATED_TRADE);
            case 38 -> Optional.of(BLOCK_TRADE);
            default -> Optional.empty();
        };
    }
}
