package omi.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

import java.util.Optional;

/**
 * Class Fee Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClassFeeType {

    /**
     * Taker Maker Fee Based
     */
    TAKER_MAKER_FEE_BASED('T', "Taker Maker Fee Based");

    private final char wire;

    private final String description;

    ClassFeeType(char wire, String description) {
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
    public static Optional<ClassFeeType> fromWire(char wire) {
        return wire == 'T' ? Optional.of(TAKER_MAKER_FEE_BASED) : Optional.empty();
    }
}
