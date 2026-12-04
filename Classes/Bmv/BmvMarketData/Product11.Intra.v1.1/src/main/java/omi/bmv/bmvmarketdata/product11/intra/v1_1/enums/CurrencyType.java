package omi.bmv.bmvmarketdata.product11.intra.v1_1.enums;

import java.util.Optional;

/**
 * N – Mexican currency D-Dollar
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrencyType {

    /**
     * Mexican Currency
     */
    MEXICAN_CURRENCY('N', "Mexican Currency"),

    /**
     * Dollar
     */
    DOLLAR('D', "Dollar");

    private final char wire;

    private final String description;

    CurrencyType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<CurrencyType> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(MEXICAN_CURRENCY);
            case 'D' -> Optional.of(DOLLAR);
            default -> Optional.empty();
        };
    }
}
