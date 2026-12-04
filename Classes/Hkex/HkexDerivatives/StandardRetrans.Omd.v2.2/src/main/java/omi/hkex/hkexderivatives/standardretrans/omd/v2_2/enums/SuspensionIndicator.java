package omi.hkex.hkexderivatives.standardretrans.omd.v2_2.enums;

import java.util.Optional;

/**
 * Indicates if the instrument is suspended or not
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SuspensionIndicator {

    /**
     * Not Suspended
     */
    NOT_SUSPENDED((short) 1, "Not Suspended"),

    /**
     * Suspended For Trading
     */
    SUSPENDED_FOR_TRADING((short) 2, "Suspended For Trading");

    private final short wire;

    private final String description;

    SuspensionIndicator(short wire, String description) {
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
    public static Optional<SuspensionIndicator> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NOT_SUSPENDED);
            case 2 -> Optional.of(SUSPENDED_FOR_TRADING);
            default -> Optional.empty();
        };
    }
}
