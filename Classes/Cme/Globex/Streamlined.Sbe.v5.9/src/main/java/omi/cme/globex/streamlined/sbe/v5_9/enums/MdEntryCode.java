package omi.cme.globex.streamlined.sbe.v5_9.enums;

import java.util.Optional;

/**
 * List of conditions describing a index value
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdEntryCode {

    /**
     * List of conditions describing a index value
     */
    NO_VALUE((short) 255, "List of conditions describing a index value"),

    /**
     * Indicative
     */
    INDICATIVE((short) 1, "Indicative"),

    /**
     * PreMarket
     */
    PRE_MARKET((short) 2, "PreMarket"),

    /**
     * PreliminaryClose
     */
    PRELIMINARY_CLOSE((short) 3, "PreliminaryClose"),

    /**
     * SessionClose
     */
    SESSION_CLOSE((short) 4, "SessionClose"),

    /**
     * Close
     */
    CLOSE((short) 5, "Close");

    private final short wire;

    private final String description;

    MdEntryCode(short wire, String description) {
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
    public static Optional<MdEntryCode> fromWire(short wire) {
        return switch (wire) {
            case 255 -> Optional.of(NO_VALUE);
            case 1 -> Optional.of(INDICATIVE);
            case 2 -> Optional.of(PRE_MARKET);
            case 3 -> Optional.of(PRELIMINARY_CLOSE);
            case 4 -> Optional.of(SESSION_CLOSE);
            case 5 -> Optional.of(CLOSE);
            default -> Optional.empty();
        };
    }
}
