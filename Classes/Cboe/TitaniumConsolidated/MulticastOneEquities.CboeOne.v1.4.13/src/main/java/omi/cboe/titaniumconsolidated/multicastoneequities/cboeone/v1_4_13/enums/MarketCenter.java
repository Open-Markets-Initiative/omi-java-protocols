package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums;

import java.util.Optional;

/**
 * All Cboe Markets for this feed
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenter {

    /**
     * All Cboe Markets for this feed
     */
    ALL_CBOE_MARKETS('*', "All Cboe Markets for this feed"),

    /**
     * Byx
     */
    BYX('Y', "Byx"),

    /**
     * Bzx
     */
    BZX('Z', "Bzx"),

    /**
     * Edga
     */
    EDGA('A', "Edga"),

    /**
     * Edgx
     */
    EDGX('X', "Edgx"),

    /**
     * Neo L
     */
    NEO_L('L', "Neo L"),

    /**
     * Neo N
     */
    NEO_N('N', "Neo N"),

    /**
     * Neo D
     */
    NEO_D('D', "Neo D"),

    /**
     * Match Now
     */
    MATCH_NOW('M', "Match Now"),

    /**
     * Neo Cross
     */
    NEO_CROSS('r', "Neo Cross"),

    /**
     * Neo Sst
     */
    NEO_SST('t', "Neo Sst");

    private final char wire;

    private final String description;

    MarketCenter(char wire, String description) {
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
    public static Optional<MarketCenter> fromWire(char wire) {
        return switch (wire) {
            case '*' -> Optional.of(ALL_CBOE_MARKETS);
            case 'Y' -> Optional.of(BYX);
            case 'Z' -> Optional.of(BZX);
            case 'A' -> Optional.of(EDGA);
            case 'X' -> Optional.of(EDGX);
            case 'L' -> Optional.of(NEO_L);
            case 'N' -> Optional.of(NEO_N);
            case 'D' -> Optional.of(NEO_D);
            case 'M' -> Optional.of(MATCH_NOW);
            case 'r' -> Optional.of(NEO_CROSS);
            case 't' -> Optional.of(NEO_SST);
            default -> Optional.empty();
        };
    }
}
