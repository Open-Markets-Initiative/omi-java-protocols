package omi.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

import java.util.Optional;

/**
 * Update Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UpdateReason {

    /**
     * New Strategy Created
     */
    NEW_STRATEGY_CREATED('N', "New Strategy Created"),

    /**
     * Strategy Definition Updated
     */
    STRATEGY_DEFINITION_UPDATED('U', "Strategy Definition Updated"),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "Downgraded For Older Version");

    private final char wire;

    private final String description;

    UpdateReason(char wire, String description) {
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
    public static Optional<UpdateReason> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NEW_STRATEGY_CREATED);
            case 'U' -> Optional.of(STRATEGY_DEFINITION_UPDATED);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
