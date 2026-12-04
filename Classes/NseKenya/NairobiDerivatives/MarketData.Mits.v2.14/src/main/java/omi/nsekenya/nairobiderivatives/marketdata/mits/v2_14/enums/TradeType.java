package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Specifies the type of trade that took place.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TradeType {

    /**
     * Normal
     */
    NORMAL(0, "Normal"),

    /**
     * Odd
     */
    ODD(1, "Odd");

    private final int wire;

    private final String description;

    TradeType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<TradeType> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(NORMAL);
            case 1 -> Optional.of(ODD);
            default -> Optional.empty();
        };
    }
}
