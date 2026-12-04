package omi.okx.okxdigital.trade.sbe.v1_0.enums;

import java.util.Optional;

/**
 * ordType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrdType {

    /**
     * LIMIT
     */
    LIMIT((byte) 1, "LIMIT"),

    /**
     * IOC
     */
    IOC((byte) 4, "IOC"),

    /**
     * POST_ONLY
     */
    POST_ONLY((byte) 5, "POST_ONLY"),

    /**
     * MMP_AND_POST_ONLY
     */
    MMP_AND_POST_ONLY((byte) 14, "MMP_AND_POST_ONLY"),

    /**
     * RPI
     */
    RPI((byte) 17, "RPI");

    private final byte wire;

    private final String description;

    OrdType(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<OrdType> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(LIMIT);
            case 4 -> Optional.of(IOC);
            case 5 -> Optional.of(POST_ONLY);
            case 14 -> Optional.of(MMP_AND_POST_ONLY);
            case 17 -> Optional.of(RPI);
            default -> Optional.empty();
        };
    }
}
