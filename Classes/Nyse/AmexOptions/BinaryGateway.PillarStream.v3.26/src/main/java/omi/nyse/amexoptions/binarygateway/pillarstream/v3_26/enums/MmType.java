package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

import java.util.Optional;

/**
 * Market maker role/type for the appointed symbol
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmType {

    /**
     * NYSE American Options Market Maker
     */
    NYSE_AMERICAN_OPTIONS_MARKET_MAKER((short) 1, "NYSE American Options Market Maker"),

    /**
     * NYSE American Options Specialist
     */
    NYSE_AMERICAN_OPTIONS_SPECIALIST((short) 2, "NYSE American Options Specialist"),

    /**
     * NYSE American Options e-Specialist
     */
    NYSE_AMERICAN_OPTIONSE_SPECIALIST((short) 3, "NYSE American Options e-Specialist"),

    /**
     * NYSE American Options DOMM
     */
    NYSE_AMERICAN_OPTIONS_DOMM((short) 4, "NYSE American Options DOMM"),

    /**
     * NYSE American Options Specialist and DOMM
     */
    NYSE_AMERICAN_OPTIONS_SPECIALIST_AND_DOMM((short) 5, "NYSE American Options Specialist and DOMM"),

    /**
     * NYSE American Options e-Specialist and DOMM
     */
    NYSE_AMERICAN_OPTIONSE_SPECIALIST_AND_DOMM((short) 6, "NYSE American Options e-Specialist and DOMM");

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
            case 1 -> Optional.of(NYSE_AMERICAN_OPTIONS_MARKET_MAKER);
            case 2 -> Optional.of(NYSE_AMERICAN_OPTIONS_SPECIALIST);
            case 3 -> Optional.of(NYSE_AMERICAN_OPTIONSE_SPECIALIST);
            case 4 -> Optional.of(NYSE_AMERICAN_OPTIONS_DOMM);
            case 5 -> Optional.of(NYSE_AMERICAN_OPTIONS_SPECIALIST_AND_DOMM);
            case 6 -> Optional.of(NYSE_AMERICAN_OPTIONSE_SPECIALIST_AND_DOMM);
            default -> Optional.empty();
        };
    }
}
