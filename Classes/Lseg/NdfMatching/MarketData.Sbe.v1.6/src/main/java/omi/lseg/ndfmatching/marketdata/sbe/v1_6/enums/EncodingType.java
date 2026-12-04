package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * Always Big Endian, represented by unicode char 0x5BE0
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum EncodingType {

    /**
     * Sbe big endian (0x5BE0)
     */
    SBE_BIG_ENDIAN(23520, "Sbe big endian (0x5BE0)");

    private final int wire;

    private final String description;

    EncodingType(int wire, String description) {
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
    public static Optional<EncodingType> fromWire(int wire) {
        return wire == 23520 ? Optional.of(SBE_BIG_ENDIAN) : Optional.empty();
    }
}
