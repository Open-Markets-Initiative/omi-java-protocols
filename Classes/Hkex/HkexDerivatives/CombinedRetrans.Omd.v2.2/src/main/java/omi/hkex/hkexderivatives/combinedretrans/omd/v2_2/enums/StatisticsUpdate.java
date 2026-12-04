package omi.hkex.hkexderivatives.combinedretrans.omd.v2_2.enums;

import java.util.Optional;

/**
 * Statistics update indicator.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StatisticsUpdate {

    /**
     * No Update
     */
    NO_UPDATE((short) 0, "No Update"),

    /**
     * Open High Low Last Price And Turnover Update
     */
    OPEN_HIGH_LOW_LAST_PRICE_AND_TURNOVER_UPDATE((short) 1, "Open High Low Last Price And Turnover Update"),

    /**
     * Turnover Update Only
     */
    TURNOVER_UPDATE_ONLY((short) 2, "Turnover Update Only");

    private final short wire;

    private final String description;

    StatisticsUpdate(short wire, String description) {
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
    public static Optional<StatisticsUpdate> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NO_UPDATE);
            case 1 -> Optional.of(OPEN_HIGH_LOW_LAST_PRICE_AND_TURNOVER_UPDATE);
            case 2 -> Optional.of(TURNOVER_UPDATE_ONLY);
            default -> Optional.empty();
        };
    }
}
