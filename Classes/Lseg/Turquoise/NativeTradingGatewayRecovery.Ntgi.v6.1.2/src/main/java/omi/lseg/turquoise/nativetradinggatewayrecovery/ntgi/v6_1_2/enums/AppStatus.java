package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Availability of the recovery service for the partition.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AppStatus {

    /**
     * Recovery Service Resumed
     */
    RECOVERY_SERVICE_RESUMED((byte) 1, "Recovery Service Resumed"),

    /**
     * Recovery Service Not Available
     */
    RECOVERY_SERVICE_NOT_AVAILABLE((byte) 2, "Recovery Service Not Available");

    private final byte wire;

    private final String description;

    AppStatus(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<AppStatus> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(RECOVERY_SERVICE_RESUMED);
            case 2 -> Optional.of(RECOVERY_SERVICE_NOT_AVAILABLE);
            default -> Optional.empty();
        };
    }
}
