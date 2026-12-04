package omi.hkex.hkexderivatives.combinedretrans.omd.v2_0.enums;

import java.util.Optional;

/**
 * The condition in which a trade was executed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCondition {

    /**
     * Na
     */
    NA((short) 0, "Na"),

    /**
     * Explicit Order Vs Explicit Order
     */
    EXPLICIT_ORDER_VS_EXPLICIT_ORDER((short) 1, "Explicit Order Vs Explicit Order"),

    /**
     * Explicit Order Vs Implied Order
     */
    EXPLICIT_ORDER_VS_IMPLIED_ORDER((short) 2, "Explicit Order Vs Implied Order"),

    /**
     * Implied Order Vs Explicit Order
     */
    IMPLIED_ORDER_VS_EXPLICIT_ORDER((short) 3, "Implied Order Vs Explicit Order"),

    /**
     * Implied Order Vs Implied Order
     */
    IMPLIED_ORDER_VS_IMPLIED_ORDER((short) 4, "Implied Order Vs Implied Order"),

    /**
     * Exchange Reported On Behalf Trade
     */
    EXCHANGE_REPORTED_ON_BEHALF_TRADE((short) 5, "Exchange Reported On Behalf Trade");

    private final short wire;

    private final String description;

    TradeCondition(short wire, String description) {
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
    public static Optional<TradeCondition> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NA);
            case 1 -> Optional.of(EXPLICIT_ORDER_VS_EXPLICIT_ORDER);
            case 2 -> Optional.of(EXPLICIT_ORDER_VS_IMPLIED_ORDER);
            case 3 -> Optional.of(IMPLIED_ORDER_VS_EXPLICIT_ORDER);
            case 4 -> Optional.of(IMPLIED_ORDER_VS_IMPLIED_ORDER);
            case 5 -> Optional.of(EXCHANGE_REPORTED_ON_BEHALF_TRADE);
            default -> Optional.empty();
        };
    }
}
