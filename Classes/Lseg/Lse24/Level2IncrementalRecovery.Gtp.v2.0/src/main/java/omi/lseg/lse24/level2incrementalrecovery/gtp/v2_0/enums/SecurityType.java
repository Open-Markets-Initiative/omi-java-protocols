package omi.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums;

import java.util.Optional;

/**
 * Type of security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityType {

    /**
     * Uk Equity
     */
    UK_EQUITY((short) 45, "Uk Equity"),

    /**
     * Structured Products
     */
    STRUCTURED_PRODUCTS((short) 69, "Structured Products");

    private final short wire;

    private final String description;

    SecurityType(short wire, String description) {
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
    public static Optional<SecurityType> fromWire(short wire) {
        return switch (wire) {
            case 45 -> Optional.of(UK_EQUITY);
            case 69 -> Optional.of(STRUCTURED_PRODUCTS);
            default -> Optional.empty();
        };
    }
}
