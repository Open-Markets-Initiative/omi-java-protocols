package omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

import java.util.Optional;

/**
 * Identifies the status of the mass quote acknowledgement
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteStatus {

    /**
     * Accept
     */
    ACCEPT(0x0L, "Accept"),

    /**
     * Updated
     */
    UPDATED(0x1L, "Updated"),

    /**
     * Canceled
     */
    CANCELED(0x2L, "Canceled"),

    /**
     * Unsolicited Update
     */
    UNSOLICITED_UPDATE(0x3L, "Unsolicited Update"),

    /**
     * Unsolicited Cancel
     */
    UNSOLICITED_CANCEL(0x4L, "Unsolicited Cancel"),

    /**
     * Traded
     */
    TRADED(0x5L, "Traded");

    private final long wire;

    private final String description;

    QuoteStatus(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<QuoteStatus> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(ACCEPT);
        }
        if (wire == 1L) {
            return Optional.of(UPDATED);
        }
        if (wire == 2L) {
            return Optional.of(CANCELED);
        }
        if (wire == 3L) {
            return Optional.of(UNSOLICITED_UPDATE);
        }
        if (wire == 4L) {
            return Optional.of(UNSOLICITED_CANCEL);
        }
        if (wire == 5L) {
            return Optional.of(TRADED);
        }
        return Optional.empty();
    }
}
