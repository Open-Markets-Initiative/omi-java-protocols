package omi.hkex.hkexderivatives.combinedretrans.omd.v2_3.enums;

import java.util.Optional;

/**
 * The condition in which a trade was executed.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeSubtype {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0, "Not Available"),

    /**
     * Explicit Order Vs Explicit Order
     */
    EXPLICIT_ORDER_VS_EXPLICIT_ORDER((short) 1, "Explicit Order Vs Explicit Order"),

    /**
     * Explicit Order Vs Implied Order
     */
    EXPLICIT_ORDER_VS_IMPLIED_ORDER((short) 2, "Explicit Order Vs Implied Order");

    private final short wire;

    private final String description;

    TradeSubtype(short wire, String description) {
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
    public static Optional<TradeSubtype> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_AVAILABLE);
            case 1 -> Optional.of(EXPLICIT_ORDER_VS_EXPLICIT_ORDER);
            case 2 -> Optional.of(EXPLICIT_ORDER_VS_IMPLIED_ORDER);
            default -> Optional.empty();
        };
    }
}
