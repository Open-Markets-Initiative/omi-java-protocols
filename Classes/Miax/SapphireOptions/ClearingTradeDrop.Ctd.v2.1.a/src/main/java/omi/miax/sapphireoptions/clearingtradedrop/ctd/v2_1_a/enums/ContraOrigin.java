package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Origin
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraOrigin {

    /**
     * Priority Customer
     */
    PRIORITY_CUSTOMER('C', "Priority Customer"),

    /**
     * Non Priority Customer
     */
    NON_PRIORITY_CUSTOMER('N', "Non Priority Customer"),

    /**
     * Firm
     */
    FIRM('F', "Firm"),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('B', "Broker Dealer"),

    /**
     * Sapphire member Market Maker or Floor Market Maker
     */
    MEMBER_MARKET_MAKER('M', "Sapphire member Market Maker or Floor Market Maker"),

    /**
     * Away Exchange Market Maker
     */
    AWAY_EXCHANGE_MARKET_MAKER('A', "Away Exchange Market Maker");

    private final char wire;

    private final String description;

    ContraOrigin(char wire, String description) {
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
    public static Optional<ContraOrigin> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(PRIORITY_CUSTOMER);
            case 'N' -> Optional.of(NON_PRIORITY_CUSTOMER);
            case 'F' -> Optional.of(FIRM);
            case 'B' -> Optional.of(BROKER_DEALER);
            case 'M' -> Optional.of(MEMBER_MARKET_MAKER);
            case 'A' -> Optional.of(AWAY_EXCHANGE_MARKET_MAKER);
            default -> Optional.empty();
        };
    }
}
