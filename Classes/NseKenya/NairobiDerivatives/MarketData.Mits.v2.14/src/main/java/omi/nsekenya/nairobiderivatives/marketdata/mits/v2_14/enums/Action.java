package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Not used for request.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Action {

    /**
     * File Download
     */
    FILE_DOWNLOAD(0, "File Download"),

    /**
     * Delete
     */
    DELETE(1, "Delete"),

    /**
     * Insert
     */
    INSERT(2, "Insert"),

    /**
     * Update
     */
    UPDATE(3, "Update");

    private final int wire;

    private final String description;

    Action(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<Action> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(FILE_DOWNLOAD);
            case 1 -> Optional.of(DELETE);
            case 2 -> Optional.of(INSERT);
            case 3 -> Optional.of(UPDATE);
            default -> Optional.empty();
        };
    }
}
