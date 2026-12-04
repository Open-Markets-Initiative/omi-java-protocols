package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

import java.util.Optional;

/**
 * Quoting Width Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuotingWidthType {

    /**
     * Standard Quoting Obligations
     */
    STANDARD_QUOTING_OBLIGATIONS((short) 0, "Standard Quoting Obligations"),

    /**
     * Special Quoting Relief Applied
     */
    SPECIAL_QUOTING_RELIEF_APPLIED((short) 1, "Special Quoting Relief Applied");

    private final short wire;

    private final String description;

    QuotingWidthType(short wire, String description) {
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
    public static Optional<QuotingWidthType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(STANDARD_QUOTING_OBLIGATIONS);
            case 1 -> Optional.of(SPECIAL_QUOTING_RELIEF_APPLIED);
            default -> Optional.empty();
        };
    }
}
