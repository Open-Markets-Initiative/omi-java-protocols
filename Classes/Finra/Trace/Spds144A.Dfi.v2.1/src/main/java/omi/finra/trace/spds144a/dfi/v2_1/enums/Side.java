package omi.finra.trace.spds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Identifies the side from the reporting party's perspective
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Reporting Party Bought From Contra Party
     */
    REPORTING_PARTY_BOUGHT_FROM_CONTRA_PARTY('B', "Reporting Party Bought From Contra Party"),

    /**
     * Reporting Party Sold To Contra Party
     */
    REPORTING_PARTY_SOLD_TO_CONTRA_PARTY('S', "Reporting Party Sold To Contra Party");

    private final char wire;

    private final String description;

    Side(char wire, String description) {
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
    public static Optional<Side> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(REPORTING_PARTY_BOUGHT_FROM_CONTRA_PARTY);
            case 'S' -> Optional.of(REPORTING_PARTY_SOLD_TO_CONTRA_PARTY);
            default -> Optional.empty();
        };
    }
}
