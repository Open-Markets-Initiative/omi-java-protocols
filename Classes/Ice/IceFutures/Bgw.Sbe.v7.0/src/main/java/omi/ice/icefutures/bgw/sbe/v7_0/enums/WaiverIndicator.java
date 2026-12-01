package omi.ice.icefutures.bgw.sbe.v7_0.enums;

import java.util.Optional;

/**
 * waiverIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WaiverIndicator {

    /**
     * Large In Scale (LIS): Off-exchange trade (except EFP) greater than or equal to LIS
     */
    LRGS((short) 1, "Large In Scale (LIS): Off-exchange trade (except EFP) greater than or equal to LIS"),

    /**
     * Above specified size: Off-exchange trade (except EFP) less than LIS
     */
    SIZE((short) 2, "Above specified size: Off-exchange trade (except EFP) less than LIS"),

    /**
     * = Illiquid instrument
     */
    ILQD((short) 3, "= Illiquid instrument"),

    /**
     * waiverIndicator
     */
    NO_VALUE((short) 255, "waiverIndicator");

    private final short wire;

    private final String description;

    WaiverIndicator(short wire, String description) {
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
    public static Optional<WaiverIndicator> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LRGS);
            case 2 -> Optional.of(SIZE);
            case 3 -> Optional.of(ILQD);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
