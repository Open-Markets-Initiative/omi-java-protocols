package omi.eurex.t7.xti.fbe.v14_0.enums;

import java.util.Optional;

/**
 * Defines the QuotingStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuotingStatus {

    /**
     * Open/Active
     */
    OPEN_ACTIVE((short) 1, "Open/Active"),

    /**
     * Open/Working
     */
    OPEN_IDLE((short) 2, "Open/Working"),

    /**
     * Closed/Inactive
     */
    CLOSED_INACTIVE((short) 3, "Closed/Inactive"),

    /**
     * Open/Not Responded
     */
    OPEN_NOT_RESPONDED((short) 4, "Open/Not Responded"),

    /**
     * Pre-funding amount not sufficient.
     */
    PRE_FUNDING_NOT_SUFFICIENT((short) 5, "Pre-funding amount not sufficient."),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    QuotingStatus(short wire, String description) {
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
    public static Optional<QuotingStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(OPEN_ACTIVE);
            case 2 -> Optional.of(OPEN_IDLE);
            case 3 -> Optional.of(CLOSED_INACTIVE);
            case 4 -> Optional.of(OPEN_NOT_RESPONDED);
            case 5 -> Optional.of(PRE_FUNDING_NOT_SUFFICIENT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
