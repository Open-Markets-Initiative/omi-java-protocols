package omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.enums;

import java.util.Optional;

/**
 * The actual status of the series
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SeriesStatus {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0, "Not Available"),

    /**
     * both expired and not expired
     */
    ACTIVE((short) 1, "both expired and not expired"),

    /**
     * Suspended
     */
    SUSPENDED((short) 2, "Suspended"),

    /**
     * Issued
     */
    ISSUED((short) 3, "Issued"),

    /**
     * Delisted
     */
    DELISTED((short) 4, "Delisted"),

    /**
     * Suspended for trading and post-trade operations
     */
    LOCKED((short) 5, "Suspended for trading and post-trade operations");

    private final short wire;

    private final String description;

    SeriesStatus(short wire, String description) {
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
    public static Optional<SeriesStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_AVAILABLE);
            case 1 -> Optional.of(ACTIVE);
            case 2 -> Optional.of(SUSPENDED);
            case 3 -> Optional.of(ISSUED);
            case 4 -> Optional.of(DELISTED);
            case 5 -> Optional.of(LOCKED);
            default -> Optional.empty();
        };
    }
}
