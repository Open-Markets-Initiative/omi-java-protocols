package omi.bmv.bmvmarketdata.product25.intra.v1_1.enums;

import java.util.Optional;

/**
 * See Marketability Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Marketability {

    /**
     * High
     */
    HIGH('A', "High"),

    /**
     * Medium
     */
    MEDIUM('M', "Medium"),

    /**
     * Low
     */
    LOW('B', "Low"),

    /**
     * Minimum
     */
    MINIMUM('N', "Minimum"),

    /**
     * Recent Quotation
     */
    RECENT_QUOTATION('R', "Recent Quotation"),

    /**
     * Null Or Inapplicable
     */
    NULL_OR_INAPPLICABLE(' ', "Null Or Inapplicable");

    private final char wire;

    private final String description;

    Marketability(char wire, String description) {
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
    public static Optional<Marketability> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(HIGH);
            case 'M' -> Optional.of(MEDIUM);
            case 'B' -> Optional.of(LOW);
            case 'N' -> Optional.of(MINIMUM);
            case 'R' -> Optional.of(RECENT_QUOTATION);
            case ' ' -> Optional.of(NULL_OR_INAPPLICABLE);
            default -> Optional.empty();
        };
    }
}
