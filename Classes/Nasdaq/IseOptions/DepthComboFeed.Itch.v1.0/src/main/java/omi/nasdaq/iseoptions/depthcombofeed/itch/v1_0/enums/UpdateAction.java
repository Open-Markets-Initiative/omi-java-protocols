package omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.enums;

import java.util.Optional;

/**
 * What the update does to the price level
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UpdateAction {

    /**
     * New price level, to be inserted at the specified price level
     */
    NEW('N', "New price level, to be inserted at the specified price level"),

    /**
     * Change at the given price level
     */
    CHANGE('C', "Change at the given price level"),

    /**
     * The indicated price level is to be deleted
     */
    DELETE('D', "The indicated price level is to be deleted"),

    /**
     * All price levels starting at the indicated price level are to be deleted
     */
    DELETE_FROM('F', "All price levels starting at the indicated price level are to be deleted");

    private final char wire;

    private final String description;

    UpdateAction(char wire, String description) {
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
    public static Optional<UpdateAction> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NEW);
            case 'C' -> Optional.of(CHANGE);
            case 'D' -> Optional.of(DELETE);
            case 'F' -> Optional.of(DELETE_FROM);
            default -> Optional.empty();
        };
    }
}
