package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Opening Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OpeningType {

    /**
     * Auto
     */
    AUTO((short) 0, "Auto"),

    /**
     * Scheduled
     */
    SCHEDULED((short) 1, "Scheduled");

    private final short wire;

    private final String description;

    OpeningType(short wire, String description) {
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
    public static Optional<OpeningType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(AUTO);
            case 1 -> Optional.of(SCHEDULED);
            default -> Optional.empty();
        };
    }
}
