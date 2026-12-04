package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Encryption method, 0 if unencrypted.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EncryptMethod {

    /**
     * Unencrypted
     */
    UNENCRYPTED((short) 0, "Unencrypted");

    private final short wire;

    private final String description;

    EncryptMethod(short wire, String description) {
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
    public static Optional<EncryptMethod> fromWire(short wire) {
        return wire == 0 ? Optional.of(UNENCRYPTED) : Optional.empty();
    }
}
