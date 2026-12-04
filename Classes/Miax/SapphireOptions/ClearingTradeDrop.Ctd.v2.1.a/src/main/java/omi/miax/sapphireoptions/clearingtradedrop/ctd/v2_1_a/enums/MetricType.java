package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Metric Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MetricType {

    /**
     * Rate Of Executed Order Contracts
     */
    RATE_OF_EXECUTED_ORDER_CONTRACTS('C', "Rate Of Executed Order Contracts"),

    /**
     * Rate Of New Replace Orders Received
     */
    RATE_OF_NEW_REPLACE_ORDERS_RECEIVED('O', "Rate Of New Replace Orders Received"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    MetricType(char wire, String description) {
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
    public static Optional<MetricType> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(RATE_OF_EXECUTED_ORDER_CONTRACTS);
            case 'O' -> Optional.of(RATE_OF_NEW_REPLACE_ORDERS_RECEIVED);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
