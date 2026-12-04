package omi.nasdaq.common.xmp.tcp.v1_0.enums;

import java.util.Optional;

/**
 * Encryption algorithm, in the key exchange request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum XmpEncryptionAlgorithm {

    /**
     * No encryption
     */
    NONE((short) 0, "No encryption"),

    /**
     * Encryption with RC4
     */
    RC_4((short) 1, "Encryption with RC4"),

    /**
     * Encryption with DES-CBC
     */
    DES((short) 2, "Encryption with DES-CBC");

    private final short wire;

    private final String description;

    XmpEncryptionAlgorithm(short wire, String description) {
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
    public static Optional<XmpEncryptionAlgorithm> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 1 -> Optional.of(RC_4);
            case 2 -> Optional.of(DES);
            default -> Optional.empty();
        };
    }
}
