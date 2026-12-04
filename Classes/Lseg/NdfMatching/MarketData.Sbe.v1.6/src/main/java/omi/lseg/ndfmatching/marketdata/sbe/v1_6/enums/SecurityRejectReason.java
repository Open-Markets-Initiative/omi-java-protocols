package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * SecurityRejectReason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityRejectReason {

    /**
     * Market_Data_Subscription_Already_Requested
     */
    MARKET_DATA_SUBSCRIPTION_ALREADY_REQUESTED('1', "Market_Data_Subscription_Already_Requested"),

    /**
     * Security_Definition_Subscription_Already_Active
     */
    SECURITY_DEFINITION_SUBSCRIPTION_ALREADY_ACTIVE('2', "Security_Definition_Subscription_Already_Active"),

    /**
     * Inexistent_Security_Definition_Subscription
     */
    INEXISTENT_SECURITY_DEFINITION_SUBSCRIPTION('3', "Inexistent_Security_Definition_Subscription"),

    /**
     * Incorrect_Subscription_Request_Type
     */
    INCORRECT_SUBSCRIPTION_REQUEST_TYPE('4', "Incorrect_Subscription_Request_Type"),

    /**
     * Incorrect_Security_Request_Type
     */
    INCORRECT_SECURITY_REQUEST_TYPE('5', "Incorrect_Security_Request_Type"),

    /**
     * SecurityRejectReason
     */
    NO_VALUE('0', "SecurityRejectReason");

    private final char wire;

    private final String description;

    SecurityRejectReason(char wire, String description) {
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
    public static Optional<SecurityRejectReason> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(MARKET_DATA_SUBSCRIPTION_ALREADY_REQUESTED);
            case '2' -> Optional.of(SECURITY_DEFINITION_SUBSCRIPTION_ALREADY_ACTIVE);
            case '3' -> Optional.of(INEXISTENT_SECURITY_DEFINITION_SUBSCRIPTION);
            case '4' -> Optional.of(INCORRECT_SUBSCRIPTION_REQUEST_TYPE);
            case '5' -> Optional.of(INCORRECT_SECURITY_REQUEST_TYPE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
