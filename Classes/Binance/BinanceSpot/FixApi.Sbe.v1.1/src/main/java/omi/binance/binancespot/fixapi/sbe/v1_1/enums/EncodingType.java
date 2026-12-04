package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * Sbe little endian encoding type: only 0xEB50 is supported
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum EncodingType {

    /**
     * Sbe 1.0 little endian (0xEB50)
     */
    SBE_LITTLE_ENDIAN(60240, "Sbe 1.0 little endian (0xEB50)");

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
        return wire == 60240 ? Optional.of(SBE_LITTLE_ENDIAN) : Optional.empty();
    }
}
