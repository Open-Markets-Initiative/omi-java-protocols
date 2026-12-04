package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Denotes whether the order is originated from a retail investor, retail liquidity provider or not.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OwnerType {

    /**
     * Non Retail
     */
    NON_RETAIL((short) 0, "Non Retail"),

    /**
     * Retail
     */
    RETAIL((short) 1, "Retail"),

    /**
     * Retail Lp
     */
    RETAIL_LP((short) 2, "Retail Lp");

    private final short wire;

    private final String description;

    OwnerType(short wire, String description) {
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
    public static Optional<OwnerType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NON_RETAIL);
            case 1 -> Optional.of(RETAIL);
            case 2 -> Optional.of(RETAIL_LP);
            default -> Optional.empty();
        };
    }
}
