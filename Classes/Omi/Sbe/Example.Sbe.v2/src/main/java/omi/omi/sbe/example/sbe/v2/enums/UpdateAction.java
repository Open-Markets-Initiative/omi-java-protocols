package omi.omi.sbe.example.sbe.v2.enums;

import java.util.Optional;

/**
 * UpdateAction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UpdateAction {

    /**
     * Insert a level at the price level; the levels at and below it move down.
     */
    NEW('0', "Insert a level at the price level; the levels at and below it move down."),

    /**
     * Change the level at the price level in place.
     */
    CHANGE('1', "Change the level at the price level in place."),

    /**
     * Remove the level at the price level; the levels below it move up.
     */
    DELETE('2', "Remove the level at the price level; the levels below it move up."),

    /**
     * Remove every level from the top through the price level.
     */
    DELETE_THRU('3', "Remove every level from the top through the price level."),

    /**
     * Remove every level from the price level to the bottom.
     */
    DELETE_FROM('4', "Remove every level from the price level to the bottom."),

    /**
     * Replace the level at the price level without moving the others.
     */
    OVERLAY('5', "Replace the level at the price level without moving the others."),

    /**
     * Not set: no source has given a value.
     */
    UNSET('U', "Not set: no source has given a value.");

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
            case '0' -> Optional.of(NEW);
            case '1' -> Optional.of(CHANGE);
            case '2' -> Optional.of(DELETE);
            case '3' -> Optional.of(DELETE_THRU);
            case '4' -> Optional.of(DELETE_FROM);
            case '5' -> Optional.of(OVERLAY);
            case 'U' -> Optional.of(UNSET);
            default -> Optional.empty();
        };
    }
}
