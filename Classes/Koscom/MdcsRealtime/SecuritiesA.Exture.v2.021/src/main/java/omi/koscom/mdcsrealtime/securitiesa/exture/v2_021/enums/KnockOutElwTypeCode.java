package omi.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

import java.util.Optional;

/**
 * The status of warrants "Y": Knock-out.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KnockOutElwTypeCode {

    /**
     * Knock Out
     */
    KNOCK_OUT('Y', "Knock Out");

    private final char wire;

    private final String description;

    KnockOutElwTypeCode(char wire, String description) {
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
    public static Optional<KnockOutElwTypeCode> fromWire(char wire) {
        return wire == 'Y' ? Optional.of(KNOCK_OUT) : Optional.empty();
    }
}
