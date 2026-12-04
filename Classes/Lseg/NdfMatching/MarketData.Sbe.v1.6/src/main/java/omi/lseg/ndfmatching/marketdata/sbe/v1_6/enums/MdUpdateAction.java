package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MDUpdateAction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdUpdateAction {

    /**
     * New
     */
    NEW('0', "New"),

    /**
     * Change
     */
    CHANGE('1', "Change"),

    /**
     * Delete
     */
    DELETE('2', "Delete");

    private final char wire;

    private final String description;

    MdUpdateAction(char wire, String description) {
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
    public static Optional<MdUpdateAction> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NEW);
            case '1' -> Optional.of(CHANGE);
            case '2' -> Optional.of(DELETE);
            default -> Optional.empty();
        };
    }
}
