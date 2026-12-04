package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Member Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraMemberType {

    /**
     * Option leg: Electronic Exchange Member (EEM)
     */
    ELECTRONIC_EXCHANGE_MEMBER('E', "Option leg: Electronic Exchange Member (EEM)"),

    /**
     * Option leg: Market Maker
     */
    MARKET_MAKER('M', "Option leg: Market Maker"),

    /**
     * Option leg: Routing Broker
     */
    ROUTING_BROKER('R', "Option leg: Routing Broker"),

    /**
     * Option leg: Floor Broker
     */
    FLOOR_BROKER('B', "Option leg: Floor Broker"),

    /**
     * Option leg: Floor Market Maker
     */
    FLOOR_MARKET_MAKER('F', "Option leg: Floor Market Maker"),

    /**
     * Option leg: ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "Option leg: \u2018*\u2019 (asterisk) = downgraded for older version"),

    /**
     * Stock leg: ‘ ‘ (space) = Not applicable
     */
    NOT_APPLICABLE(' ', "Stock leg: \u2018 \u2018 (space) = Not applicable");

    private final char wire;

    private final String description;

    ContraMemberType(char wire, String description) {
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
    public static Optional<ContraMemberType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(ELECTRONIC_EXCHANGE_MEMBER);
            case 'M' -> Optional.of(MARKET_MAKER);
            case 'R' -> Optional.of(ROUTING_BROKER);
            case 'B' -> Optional.of(FLOOR_BROKER);
            case 'F' -> Optional.of(FLOOR_MARKET_MAKER);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
