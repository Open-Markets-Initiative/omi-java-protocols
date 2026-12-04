package omi.moex.spectra.futinfoincremental.simba.v9_12_0.enums;

import java.util.Optional;

/**
 * SectionID
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SectionIdOptional {

    /**
     * SectionID
     */
    NO_VALUE(-2147483648, "SectionID"),

    /**
     * All sections
     */
    ALL_SECTIONS(0, "All sections"),

    /**
     * Stock section
     */
    STOCK_SECTION(1, "Stock section"),

    /**
     * Commodity section
     */
    COMMODITY_SECTION(2, "Commodity section"),

    /**
     * Money section
     */
    MONEY_SECTION(3, "Money section");

    private final int wire;

    private final String description;

    SectionIdOptional(int wire, String description) {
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
    public static Optional<SectionIdOptional> fromWire(int wire) {
        return switch (wire) {
            case -2147483648 -> Optional.of(NO_VALUE);
            case 0 -> Optional.of(ALL_SECTIONS);
            case 1 -> Optional.of(STOCK_SECTION);
            case 2 -> Optional.of(COMMODITY_SECTION);
            case 3 -> Optional.of(MONEY_SECTION);
            default -> Optional.empty();
        };
    }
}
