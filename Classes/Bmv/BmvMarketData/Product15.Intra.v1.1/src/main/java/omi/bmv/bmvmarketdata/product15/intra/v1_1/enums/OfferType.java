package omi.bmv.bmvmarketdata.product15.intra.v1_1.enums;

import java.util.Optional;

/**
 * See the Public Offerings Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OfferType {

    /**
     * Public Offering
     */
    PUBLIC_OFFERING('P', "Public Offering"),

    /**
     * Registration Operation
     */
    REGISTRATION_OPERATION('R', "Registration Operation"),

    /**
     * Buy Public Offering
     */
    BUY_PUBLIC_OFFERING('C', "Buy Public Offering"),

    /**
     * Overallocation
     */
    OVERALLOCATION('A', "Overallocation"),

    /**
     * Reciprocal Subscription
     */
    RECIPROCAL_SUBSCRIPTION('S', "Reciprocal Subscription");

    private final char wire;

    private final String description;

    OfferType(char wire, String description) {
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
    public static Optional<OfferType> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PUBLIC_OFFERING);
            case 'R' -> Optional.of(REGISTRATION_OPERATION);
            case 'C' -> Optional.of(BUY_PUBLIC_OFFERING);
            case 'A' -> Optional.of(OVERALLOCATION);
            case 'S' -> Optional.of(RECIPROCAL_SUBSCRIPTION);
            default -> Optional.empty();
        };
    }
}
