package omi.miax.sapphireoptions.liquidityfeed.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Sapphire
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SapphireBboPostingIncrementIndicator {

    /**
     * Penny (0.01) at all prices
     */
    PENNY('P', "Penny (0.01) at all prices"),

    /**
     * Penny if Price &lt;= $3, Nickel if Price &gt; $3
     */
    PENNY_OR_NICKEL('N', "Penny if Price <= $3, Nickel if Price > $3"),

    /**
     * Nickel if Price &lt;= $3, Dime if Price &gt; $3
     */
    NICKEL_OR_DIME('D', "Nickel if Price <= $3, Dime if Price > $3");

    private final char wire;

    private final String description;

    SapphireBboPostingIncrementIndicator(char wire, String description) {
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
    public static Optional<SapphireBboPostingIncrementIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'P' -> Optional.of(PENNY);
            case 'N' -> Optional.of(PENNY_OR_NICKEL);
            case 'D' -> Optional.of(NICKEL_OR_DIME);
            default -> Optional.empty();
        };
    }
}
