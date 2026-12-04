package omi.miax.miaxoptions.ais.mach.v2_6_b.enums;

import java.util.Optional;

/**
 * Type of the Settlement Reference Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SettlementReferencePriceType {

    /**
     * TSRP
     */
    EXPECTED_OPENING_PRICE('E', "TSRP"),

    /**
     * TSRP
     */
    AUCTION_ONLY_PRICE('A', "TSRP"),

    /**
     * TSRP
     */
    OPENING_PRICE('O', "TSRP"),

    /**
     * FSRP
     */
    FINAL_SETTLEMENT_REFERENCE_PRICE('S', "FSRP");

    private final char wire;

    private final String description;

    SettlementReferencePriceType(char wire, String description) {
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
    public static Optional<SettlementReferencePriceType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(EXPECTED_OPENING_PRICE);
            case 'A' -> Optional.of(AUCTION_ONLY_PRICE);
            case 'O' -> Optional.of(OPENING_PRICE);
            case 'S' -> Optional.of(FINAL_SETTLEMENT_REFERENCE_PRICE);
            default -> Optional.empty();
        };
    }
}
