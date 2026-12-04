package omi.miax.miaxoptions.ais.mach.v2_6_b.enums;

import java.util.Optional;

/**
 * Origin of either the single liquidity which initiated the event or origins of multiple liquidities which initiated the event if they are all of identical origin.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Origin {

    /**
     * Market Maker
     */
    MARKET_MAKER('1', "Market Maker"),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER('2', "Away Market Maker"),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('3', "Broker Dealer"),

    /**
     * Firm
     */
    FIRM('4', "Firm"),

    /**
     * Priority Customer
     */
    PRIORITY_CUSTOMER('5', "Priority Customer"),

    /**
     * Non Priority Customer
     */
    NON_PRIORITY_CUSTOMER('6', "Non Priority Customer"),

    /**
     * Multiple Initiators Of Varying Origin
     */
    MULTIPLE_INITIATORS_OF_VARYING_ORIGIN(' ', "Multiple Initiators Of Varying Origin");

    private final char wire;

    private final String description;

    Origin(char wire, String description) {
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
    public static Optional<Origin> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(MARKET_MAKER);
            case '2' -> Optional.of(AWAY_MARKET_MAKER);
            case '3' -> Optional.of(BROKER_DEALER);
            case '4' -> Optional.of(FIRM);
            case '5' -> Optional.of(PRIORITY_CUSTOMER);
            case '6' -> Optional.of(NON_PRIORITY_CUSTOMER);
            case ' ' -> Optional.of(MULTIPLE_INITIATORS_OF_VARYING_ORIGIN);
            default -> Optional.empty();
        };
    }
}
