package omi.bmv.bmvmarketdata.product29.intra.v1_1.enums;

import java.util.Optional;

/**
 * L-Local / G-Global / T-ETF’s / F-REIT’s
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Market {

    /**
     * Local
     */
    LOCAL('L', "Local"),

    /**
     * Global
     */
    GLOBAL('G', "Global"),

    /**
     * ETF's
     */
    ET_FS('T', "ETF's"),

    /**
     * REIT's
     */
    REI_TS('F', "REIT's");

    private final char wire;

    private final String description;

    Market(char wire, String description) {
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
    public static Optional<Market> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LOCAL);
            case 'G' -> Optional.of(GLOBAL);
            case 'T' -> Optional.of(ET_FS);
            case 'F' -> Optional.of(REI_TS);
            default -> Optional.empty();
        };
    }
}
