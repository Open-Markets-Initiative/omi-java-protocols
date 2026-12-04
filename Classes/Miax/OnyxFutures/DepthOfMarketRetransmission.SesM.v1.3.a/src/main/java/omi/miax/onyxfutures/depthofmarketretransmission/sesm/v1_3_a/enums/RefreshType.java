package omi.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

import java.util.Optional;

/**
 * Request or response type of this unsequenced packet
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshType {

    /**
     * Last value refresh request
     */
    REFRESH_REQUEST('R', "Last value refresh request"),

    /**
     * Last value refresh response
     */
    REFRESH_RESPONSE('r', "Last value refresh response"),

    /**
     * Refresh of the requested message type is complete
     */
    END_OF_REQUEST('E', "Refresh of the requested message type is complete");

    private final char wire;

    private final String description;

    RefreshType(char wire, String description) {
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
    public static Optional<RefreshType> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(REFRESH_REQUEST);
            case 'r' -> Optional.of(REFRESH_RESPONSE);
            case 'E' -> Optional.of(END_OF_REQUEST);
            default -> Optional.empty();
        };
    }
}
