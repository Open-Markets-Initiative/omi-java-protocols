package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Option leg: This is the Minimum Price Variation as agreed to by the Options industry (penny pilot program) and as published by Sapphire
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SapphireBboPostingIncrementIndicator {

    /**
     * Price &lt;= $3: Penny (0.01); Price &gt; $3: Penny (0.01)
     */
    PENNY('P', "Price <= $3: Penny (0.01); Price > $3: Penny (0.01)"),

    /**
     * Price &lt;= $3: Penny (0.01); Price &gt; $3: Nickel (0.05)
     */
    PENNY_NICKEL('N', "Price <= $3: Penny (0.01); Price > $3: Nickel (0.05)"),

    /**
     * Price &lt;= $3: Nickel (0.05); Price &gt; $3: Dime (0.10)
     */
    NICKEL_DIME('D', "Price <= $3: Nickel (0.05); Price > $3: Dime (0.10)"),

    /**
     * Stock leg: ‘-’ = N/A (Not Applicable)
     */
    NOT_APPLICABLE('-', "Stock leg: \u2018-\u2019 = N/A (Not Applicable)");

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
            case 'N' -> Optional.of(PENNY_NICKEL);
            case 'D' -> Optional.of(NICKEL_DIME);
            case '-' -> Optional.of(NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
