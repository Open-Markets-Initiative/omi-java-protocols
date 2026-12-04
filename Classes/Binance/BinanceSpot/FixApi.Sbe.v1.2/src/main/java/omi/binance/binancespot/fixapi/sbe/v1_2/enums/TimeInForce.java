package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * TimeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * GoodTillCancel
     */
    GOOD_TILL_CANCEL('1', "GoodTillCancel"),

    /**
     * ImmediateOrCancel
     */
    IMMEDIATE_OR_CANCEL('3', "ImmediateOrCancel"),

    /**
     * FillOrKill
     */
    FILL_OR_KILL('4', "FillOrKill"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable"),

    /**
     * TimeInForce
     */
    NO_VALUE('0', "TimeInForce");

    private final char wire;

    private final String description;

    TimeInForce(char wire, String description) {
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
    public static Optional<TimeInForce> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(GOOD_TILL_CANCEL);
            case '3' -> Optional.of(IMMEDIATE_OR_CANCEL);
            case '4' -> Optional.of(FILL_OR_KILL);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
