package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Bulletin request No, of which only the file request, value 0, is currently allowed.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum BulletinReqId {

    /**
     * File Request
     */
    FILE_REQUEST(0x0L, "File Request");

    private final long wire;

    private final String description;

    BulletinReqId(long wire, String description) {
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
    public static Optional<BulletinReqId> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(FILE_REQUEST);
        }
        return Optional.empty();
    }
}
