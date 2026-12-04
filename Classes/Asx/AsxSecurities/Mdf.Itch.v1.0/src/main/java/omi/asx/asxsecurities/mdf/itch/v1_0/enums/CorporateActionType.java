package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * The type of the CA Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorporateActionType {

    /**
     * Basis of Quotation
     */
    BASIS_OF_QUOTATION('B', "Basis of Quotation"),

    /**
     * Status Note
     */
    STATUS_NOTE('S', "Status Note");

    private final char wire;

    private final String description;

    CorporateActionType(char wire, String description) {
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
    public static Optional<CorporateActionType> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BASIS_OF_QUOTATION);
            case 'S' -> Optional.of(STATUS_NOTE);
            default -> Optional.empty();
        };
    }
}
