package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Market maker role/type for the appointed symbol
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmType {

    /**
     * NYSE Arca Options Lead Market Maker
     */
    NYSE_ARCA_OPTIONS_LEAD_MARKET_MAKER((short) 1, "NYSE Arca Options Lead Market Maker"),

    /**
     * NYSE Arca Options Market Maker
     */
    NYSE_ARCA_OPTIONS_MARKET_MAKER((short) 2, "NYSE Arca Options Market Maker");

    private final short wire;

    private final String description;

    MmType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<MmType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NYSE_ARCA_OPTIONS_LEAD_MARKET_MAKER);
            case 2 -> Optional.of(NYSE_ARCA_OPTIONS_MARKET_MAKER);
            default -> Optional.empty();
        };
    }
}
