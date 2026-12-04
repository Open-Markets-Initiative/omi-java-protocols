package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

import java.util.Optional;

/**
 * Capacity Indicator. Not displayed for NOM and NTX Options
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderCapacity {

    /**
     * Customer
     */
    CUSTOMER('C', "Customer"),

    /**
     * Firm
     */
    FIRM('F', "Firm"),

    /**
     * Market Maker
     */
    MARKET_MAKER('M', "Market Maker"),

    /**
     * Other-Exchange Registered Market Maker (FARMM/AWAYMM)
     */
    OTHER_EXCHANGE_REGISTERED_MARKET_MAKER('O', "Other-Exchange Registered Market Maker (FARMM/AWAYMM)"),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('P', "Professional Customer"),

    /**
     * Broker/Dealer - Customer
     */
    BROKER_DEALER_CUSTOMER('B', "Broker/Dealer - Customer"),

    /**
     * Joint BackOffice (JBO)
     */
    JOINT_BACK_OFFICE('J', "Joint BackOffice (JBO)"),

    /**
     * N/A
     */
    NOT_APPLICABLE(' ', "N/A");

    private final char wire;

    private final String description;

    OrderCapacity(char wire, String description) {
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
    public static Optional<OrderCapacity> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CUSTOMER);
            case 'F' -> Optional.of(FIRM);
            case 'M' -> Optional.of(MARKET_MAKER);
            case 'O' -> Optional.of(OTHER_EXCHANGE_REGISTERED_MARKET_MAKER);
            case 'P' -> Optional.of(PROFESSIONAL_CUSTOMER);
            case 'B' -> Optional.of(BROKER_DEALER_CUSTOMER);
            case 'J' -> Optional.of(JOINT_BACK_OFFICE);
            case ' ' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
