package omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.enums;

import java.util.Optional;

/**
 * Indicates if the series is suspended
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SuspensionIndicator {

    /**
     * Suspended For Trading
     */
    SUSPENDED_FOR_TRADING((short) 1, "Suspended For Trading"),

    /**
     * Not Suspended
     */
    NOT_SUSPENDED((short) 2, "Not Suspended"),

    /**
     * Suspended for trading and post-trade operations
     */
    LOCKED((short) 3, "Suspended for trading and post-trade operations");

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
            case 1 -> Optional.of(SUSPENDED_FOR_TRADING);
            case 2 -> Optional.of(NOT_SUSPENDED);
            case 3 -> Optional.of(LOCKED);
            default -> Optional.empty();
        };
    }
}
