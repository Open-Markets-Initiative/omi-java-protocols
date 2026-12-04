package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Contra side capacity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraCustomerOrFirm {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0, "Not Applicable"),

    /**
     * Customer
     */
    CUSTOMER((short) 1, "Customer"),

    /**
     * Firm
     */
    FIRM((short) 2, "Firm"),

    /**
     * Broker
     */
    BROKER((short) 3, "Broker"),

    /**
     * Market Maker
     */
    MARKET_MAKER((short) 4, "Market Maker"),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER((short) 5, "Away Market Maker"),

    /**
     * Prof customer
     */
    PROF_CUSTOMER((short) 6, "Prof customer");

    private final short wire;

    private final String description;

    ContraCustomerOrFirm(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<ContraCustomerOrFirm> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(CUSTOMER);
            case 2 -> Optional.of(FIRM);
            case 3 -> Optional.of(BROKER);
            case 4 -> Optional.of(MARKET_MAKER);
            case 5 -> Optional.of(AWAY_MARKET_MAKER);
            case 6 -> Optional.of(PROF_CUSTOMER);
            default -> Optional.empty();
        };
    }
}
