package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Direction of the change of the order price from the last traded price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NetChangeIndicator {

    /**
     * Increase
     */
    INCREASE('+', "Increase"),

    /**
     * Decrease
     */
    DECREASE('-', "Decrease"),

    /**
     * Equal to the previous value
     */
    NO_CHANGE(' ', "Equal to the previous value");

    private final char wire;

    private final String description;

    NetChangeIndicator(char wire, String description) {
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
    public static Optional<NetChangeIndicator> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(INCREASE);
            case '-' -> Optional.of(DECREASE);
            case ' ' -> Optional.of(NO_CHANGE);
            default -> Optional.empty();
        };
    }
}
