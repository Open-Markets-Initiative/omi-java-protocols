package omi.miax.pearloptions.clearingtradedrop.ctd.v1_2_d.enums;

import java.util.Optional;

/**
 * Member Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraMemberType {

    /**
     * Electronic Exchange Member (EEM)
     */
    ELECTRONIC_EXCHANGE_MEMBER('E', "Electronic Exchange Member (EEM)"),

    /**
     * Market Maker
     */
    MARKET_MAKER('M', "Market Maker"),

    /**
     * Routing Broker
     */
    ROUTING_BROKER('R', "Routing Broker");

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
            default -> Optional.empty();
        };
    }
}
