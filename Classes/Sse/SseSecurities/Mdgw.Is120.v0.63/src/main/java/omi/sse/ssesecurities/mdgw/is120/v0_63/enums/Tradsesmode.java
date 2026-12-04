package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Trading session mode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Tradsesmode {

    /**
     * System test
     */
    SYSTEM_TEST((short) 1, "System test"),

    /**
     * Simulated trading
     */
    SIMULATED_TRADING((short) 2, "Simulated trading"),

    /**
     * Production (normal trading)
     */
    PRODUCTION_NORMAL_TRADING((short) 3, "Production (normal trading)");

    private final short wire;

    private final String description;

    Tradsesmode(short wire, String description) {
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
    public static Optional<Tradsesmode> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(SYSTEM_TEST);
            case 2 -> Optional.of(SIMULATED_TRADING);
            case 3 -> Optional.of(PRODUCTION_NORMAL_TRADING);
            default -> Optional.empty();
        };
    }
}
