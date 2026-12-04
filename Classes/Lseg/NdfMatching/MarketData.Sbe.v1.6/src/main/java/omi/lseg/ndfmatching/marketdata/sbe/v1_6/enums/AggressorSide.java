package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * AggressorSide
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AggressorSide {

    /**
     * Buyer
     */
    BUYER('1', "Buyer"),

    /**
     * Seller
     */
    SELLER('2', "Seller"),

    /**
     * AggressorSide
     */
    NO_VALUE('0', "AggressorSide");

    private final char wire;

    private final String description;

    AggressorSide(char wire, String description) {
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
    public static Optional<AggressorSide> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(BUYER);
            case '2' -> Optional.of(SELLER);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
