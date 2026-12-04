package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Cross type of the contra side
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum ContraCrossType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(0, "Not Applicable"),

    /**
     * Price Improvement CUBE
     */
    PRICE_IMPROVEMENT_CUBE(5, "Price Improvement CUBE"),

    /**
     * AON CUBE (Solicitation)
     */
    AONCUBE_SOLICITATION(7, "AON CUBE (Solicitation)"),

    /**
     * QCC
     */
    QCC(10, "QCC"),

    /**
     * Customer to Customer Cross
     */
    CUSTOMER_TO_CUSTOMER_CROSS(11, "Customer to Customer Cross");

    private final int wire;

    private final String description;

    ContraCrossType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<ContraCrossType> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 5 -> Optional.of(PRICE_IMPROVEMENT_CUBE);
            case 7 -> Optional.of(AONCUBE_SOLICITATION);
            case 10 -> Optional.of(QCC);
            case 11 -> Optional.of(CUSTOMER_TO_CUSTOMER_CROSS);
            default -> Optional.empty();
        };
    }
}
