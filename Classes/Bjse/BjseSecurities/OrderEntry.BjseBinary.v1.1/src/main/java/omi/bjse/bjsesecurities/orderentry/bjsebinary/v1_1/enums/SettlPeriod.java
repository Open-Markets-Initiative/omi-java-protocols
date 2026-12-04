package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Settlement period
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlPeriod {

    /**
     * T Plus 0
     */
    T_PLUS_0('0', "T Plus 0"),

    /**
     * T Plus 1
     */
    T_PLUS_1('1', "T Plus 1"),

    /**
     * T Plus 2
     */
    T_PLUS_2('2', "T Plus 2"),

    /**
     * T Plus 3
     */
    T_PLUS_3('3', "T Plus 3");

    private final char wire;

    private final String description;

    SettlPeriod(char wire, String description) {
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
    public static Optional<SettlPeriod> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(T_PLUS_0);
            case '1' -> Optional.of(T_PLUS_1);
            case '2' -> Optional.of(T_PLUS_2);
            case '3' -> Optional.of(T_PLUS_3);
            default -> Optional.empty();
        };
    }
}
