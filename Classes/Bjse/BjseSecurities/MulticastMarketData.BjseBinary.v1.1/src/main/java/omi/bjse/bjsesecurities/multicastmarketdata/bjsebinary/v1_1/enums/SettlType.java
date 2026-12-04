package omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Settlement method
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlType {

    /**
     * Trade by trade gross settlement
     */
    GROSS('1', "Trade by trade gross settlement"),

    /**
     * Multilateral Net
     */
    MULTILATERAL_NET('2', "Multilateral Net");

    private final char wire;

    private final String description;

    SettlType(char wire, String description) {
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
    public static Optional<SettlType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(GROSS);
            case '2' -> Optional.of(MULTILATERAL_NET);
            default -> Optional.empty();
        };
    }
}
