package omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

import java.util.Optional;

/**
 * N=Do not persist, P=Persist (Reinstate on System Failure)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PersistInst {

    /**
     * Do not persist
     */
    DO_NOT_PERSIST('N', "Do not persist"),

    /**
     * Persist (Reinstate on System Failure)
     */
    PERSIST_REINSTATE_ON_SYSTEM_FAILURE('P', "Persist (Reinstate on System Failure)");

    private final char wire;

    private final String description;

    PersistInst(char wire, String description) {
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
    public static Optional<PersistInst> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(DO_NOT_PERSIST);
            case 'P' -> Optional.of(PERSIST_REINSTATE_ON_SYSTEM_FAILURE);
            default -> Optional.empty();
        };
    }
}
