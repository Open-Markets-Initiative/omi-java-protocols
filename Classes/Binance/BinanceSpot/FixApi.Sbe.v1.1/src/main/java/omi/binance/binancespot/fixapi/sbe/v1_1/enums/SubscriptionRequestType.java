package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * SubscriptionRequestType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscriptionRequestType {

    /**
     * Subscribe
     */
    SUBSCRIBE('1', "Subscribe"),

    /**
     * Unsubscribe
     */
    UNSUBSCRIBE('2', "Unsubscribe"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable");

    private final char wire;

    private final String description;

    SubscriptionRequestType(char wire, String description) {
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
    public static Optional<SubscriptionRequestType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(SUBSCRIBE);
            case '2' -> Optional.of(UNSUBSCRIBE);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
