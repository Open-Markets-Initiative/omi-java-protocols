package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * LimitType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitType {

    /**
     * OrderLimit
     */
    ORDER_LIMIT('1', "OrderLimit"),

    /**
     * MessageLimit
     */
    MESSAGE_LIMIT('2', "MessageLimit"),

    /**
     * SubscriptionLimit
     */
    SUBSCRIPTION_LIMIT('3', "SubscriptionLimit"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable");

    private final char wire;

    private final String description;

    LimitType(char wire, String description) {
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
    public static Optional<LimitType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(ORDER_LIMIT);
            case '2' -> Optional.of(MESSAGE_LIMIT);
            case '3' -> Optional.of(SUBSCRIPTION_LIMIT);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
