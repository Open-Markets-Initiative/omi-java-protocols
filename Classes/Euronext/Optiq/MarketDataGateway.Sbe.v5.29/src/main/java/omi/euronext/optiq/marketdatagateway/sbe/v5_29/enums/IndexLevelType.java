package omi.euronext.optiq.marketdatagateway.sbe.v5_29.enums;

import java.util.Optional;

/**
 * indexLevelType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IndexLevelType {

    /**
     * Indicative_Index
     */
    INDICATIVE_INDEX((short) 0, "Indicative_Index"),

    /**
     * Official_Opening_Index
     */
    OFFICIAL_OPENING_INDEX((short) 1, "Official_Opening_Index"),

    /**
     * RealTime_Index
     */
    REAL_TIME_INDEX((short) 2, "RealTime_Index"),

    /**
     * Automatic_Indicative_Index
     */
    AUTOMATIC_INDICATIVE_INDEX((short) 3, "Automatic_Indicative_Index"),

    /**
     * Preliminary_Reference_Index
     */
    PRELIMINARY_REFERENCE_INDEX((short) 4, "Preliminary_Reference_Index"),

    /**
     * Closing_Reference_Index
     */
    CLOSING_REFERENCE_INDEX((short) 5, "Closing_Reference_Index"),

    /**
     * Confirmed_Reference_Index
     */
    CONFIRMED_REFERENCE_INDEX((short) 6, "Confirmed_Reference_Index"),

    /**
     * Options_Liquidation_Index
     */
    OPTIONS_LIQUIDATION_INDEX((short) 7, "Options_Liquidation_Index");

    private final short wire;

    private final String description;

    IndexLevelType(short wire, String description) {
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
    public static Optional<IndexLevelType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(INDICATIVE_INDEX);
            case 1 -> Optional.of(OFFICIAL_OPENING_INDEX);
            case 2 -> Optional.of(REAL_TIME_INDEX);
            case 3 -> Optional.of(AUTOMATIC_INDICATIVE_INDEX);
            case 4 -> Optional.of(PRELIMINARY_REFERENCE_INDEX);
            case 5 -> Optional.of(CLOSING_REFERENCE_INDEX);
            case 6 -> Optional.of(CONFIRMED_REFERENCE_INDEX);
            case 7 -> Optional.of(OPTIONS_LIQUIDATION_INDEX);
            default -> Optional.empty();
        };
    }
}
