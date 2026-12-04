package omi.hkex.hkexderivatives.fulltickretrans.omd.v1_47.enums;

import java.util.Optional;

/**
 * Specifics the pricing method used for the combo series
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceMethod {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0, "Not Available"),

    /**
     * Net Price
     */
    NET_PRICE((short) 1, "Net Price"),

    /**
     * Net Value
     */
    NET_VALUE((short) 2, "Net Value");

    private final short wire;

    private final String description;

    PriceMethod(short wire, String description) {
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
    public static Optional<PriceMethod> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_AVAILABLE);
            case 1 -> Optional.of(NET_PRICE);
            case 2 -> Optional.of(NET_VALUE);
            default -> Optional.empty();
        };
    }
}
