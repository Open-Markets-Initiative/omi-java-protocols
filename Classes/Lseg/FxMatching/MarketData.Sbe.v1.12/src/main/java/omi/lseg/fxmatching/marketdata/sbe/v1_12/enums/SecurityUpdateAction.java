package omi.lseg.fxmatching.marketdata.sbe.v1_12.enums;

import java.util.Optional;

/**
 * Security update action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityUpdateAction {

    /**
     * New
     */
    ADD('A', "New"),

    /**
     * Delete
     */
    DELETE('D', "Delete"),

    /**
     * Change
     */
    MODIFY('M', "Change"),

    /**
     * None
     */
    NOCHANGE('N', "None");

    private final char wire;

    private final String description;

    SecurityUpdateAction(char wire, String description) {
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
    public static Optional<SecurityUpdateAction> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ADD);
            case 'D' -> Optional.of(DELETE);
            case 'M' -> Optional.of(MODIFY);
            case 'N' -> Optional.of(NOCHANGE);
            default -> Optional.empty();
        };
    }
}
