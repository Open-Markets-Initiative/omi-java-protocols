package omi.eurex.t7.xti.fbe.v15_0.enums;

import java.util.Optional;

/**
 * Defines the ClearingInstruction values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingInstruction {

    /**
     * Bilateral netting only
     */
    BILATERAL_NETTING_ONLY((short) 2, "Bilateral netting only"),

    /**
     * Self clearing
     */
    SELF_CLEARING((short) 13, "Self clearing"),

    /**
     * Broker Internalized Auction Volume Discovery
     */
    AVD_BROKER_INTERNALIZATION((short) 100, "Broker Internalized Auction Volume Discovery"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    ClearingInstruction(short wire, String description) {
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
    public static Optional<ClearingInstruction> fromWire(short wire) {
        return switch (wire) {
            case 2 -> Optional.of(BILATERAL_NETTING_ONLY);
            case 13 -> Optional.of(SELF_CLEARING);
            case 100 -> Optional.of(AVD_BROKER_INTERNALIZATION);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
