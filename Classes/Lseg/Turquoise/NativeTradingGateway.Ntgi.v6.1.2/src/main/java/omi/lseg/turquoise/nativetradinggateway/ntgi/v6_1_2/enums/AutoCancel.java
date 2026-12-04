package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Checks Participant preferences on logout/disconnection of session.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AutoCancel {

    /**
     * Do Not Cancel On Disconnect
     */
    DO_NOT_CANCEL_ON_DISCONNECT((byte) 0, "Do Not Cancel On Disconnect"),

    /**
     * Check System Preference
     */
    CHECK_SYSTEM_PREFERENCE((byte) 1, "Check System Preference");

    private final byte wire;

    private final String description;

    AutoCancel(byte wire, String description) {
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
    public static Optional<AutoCancel> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(DO_NOT_CANCEL_ON_DISCONNECT);
            case 1 -> Optional.of(CHECK_SYSTEM_PREFERENCE);
            default -> Optional.empty();
        };
    }
}
