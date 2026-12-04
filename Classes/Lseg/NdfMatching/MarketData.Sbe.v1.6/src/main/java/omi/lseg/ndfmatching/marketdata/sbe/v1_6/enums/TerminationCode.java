package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * TerminationCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TerminationCode {

    /**
     * Finished
     */
    FINISHED('F', "Finished"),

    /**
     * UnspecifiedError
     */
    UNSPECIFIED_ERROR('U', "UnspecifiedError"),

    /**
     * ReRequestOutOfBounds
     */
    RE_REQUEST_OUT_OF_BOUNDS('O', "ReRequestOutOfBounds"),

    /**
     * ReRequestInProgress
     */
    RE_REQUEST_IN_PROGRESS('R', "ReRequestInProgress");

    private final char wire;

    private final String description;

    TerminationCode(char wire, String description) {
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
    public static Optional<TerminationCode> fromWire(char wire) {
        return switch (wire) {
            case 'F' -> Optional.of(FINISHED);
            case 'U' -> Optional.of(UNSPECIFIED_ERROR);
            case 'O' -> Optional.of(RE_REQUEST_OUT_OF_BOUNDS);
            case 'R' -> Optional.of(RE_REQUEST_IN_PROGRESS);
            default -> Optional.empty();
        };
    }
}
