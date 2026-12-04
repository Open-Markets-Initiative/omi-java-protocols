package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Exectype {

    /**
     * For tick-by-tick orders
     */
    NEW_ORDER('0', "For tick-by-tick orders"),

    /**
     * For tick-by-tick orders
     */
    DELETE_ORDER('4', "For tick-by-tick orders"),

    /**
     * For tick-by-tick trades
     */
    TRADE('F', "For tick-by-tick trades");

    private final char wire;

    private final String description;

    Exectype(char wire, String description) {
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
    public static Optional<Exectype> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NEW_ORDER);
            case '4' -> Optional.of(DELETE_ORDER);
            case 'F' -> Optional.of(TRADE);
            default -> Optional.empty();
        };
    }
}
