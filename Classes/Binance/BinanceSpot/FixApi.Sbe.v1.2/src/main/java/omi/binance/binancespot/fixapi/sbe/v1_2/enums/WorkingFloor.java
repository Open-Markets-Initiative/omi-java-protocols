package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * WorkingFloor
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WorkingFloor {

    /**
     * Exchange
     */
    EXCHANGE((short) 1, "Exchange"),

    /**
     * Broker
     */
    BROKER((short) 2, "Broker"),

    /**
     * Sor
     */
    SOR((short) 3, "Sor"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable"),

    /**
     * WorkingFloor
     */
    NO_VALUE((short) 255, "WorkingFloor");

    private final short wire;

    private final String description;

    WorkingFloor(short wire, String description) {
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
    public static Optional<WorkingFloor> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(EXCHANGE);
            case 2 -> Optional.of(BROKER);
            case 3 -> Optional.of(SOR);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
