package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * EncryptionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EncryptionType {

    /**
     * None
     */
    NONE((short) 0, "None"),

    /**
     * AES128
     */
    AES_128((short) 1, "AES128");

    private final short wire;

    private final String description;

    EncryptionType(short wire, String description) {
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
    public static Optional<EncryptionType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 1 -> Optional.of(AES_128);
            default -> Optional.empty();
        };
    }
}
