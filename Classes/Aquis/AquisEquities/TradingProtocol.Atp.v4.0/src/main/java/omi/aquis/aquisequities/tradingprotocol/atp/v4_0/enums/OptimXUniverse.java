package omi.aquis.aquisequities.tradingprotocol.atp.v4_0.enums;

import java.util.Optional;

/**
 * OptimX universe visibility
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptimXUniverse {

    /**
     * Off
     */
    OFF((short) 0, "Off"),

    /**
     * Show to all OptimX Clients
     */
    SHOW_TO_ALL_OPTIM_X_CLIENTS((short) 1, "Show to all OptimX Clients"),

    /**
     * Show to current broker clients only
     */
    SHOW_TO_CURRENT_BROKER_CLIENTS_ONLY((short) 2, "Show to current broker clients only");

    private final short wire;

    private final String description;

    OptimXUniverse(short wire, String description) {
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
    public static Optional<OptimXUniverse> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(OFF);
            case 1 -> Optional.of(SHOW_TO_ALL_OPTIM_X_CLIENTS);
            case 2 -> Optional.of(SHOW_TO_CURRENT_BROKER_CLIENTS_ONLY);
            default -> Optional.empty();
        };
    }
}
