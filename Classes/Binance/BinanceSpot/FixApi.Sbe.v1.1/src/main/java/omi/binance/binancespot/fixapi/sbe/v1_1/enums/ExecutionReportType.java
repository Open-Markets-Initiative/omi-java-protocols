package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * ExecutionReportType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutionReportType {

    /**
     * Full
     */
    FULL((short) 1, "Full"),

    /**
     * Mini
     */
    MINI((short) 2, "Mini"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable"),

    /**
     * ExecutionReportType
     */
    NO_VALUE((short) 255, "ExecutionReportType");

    private final short wire;

    private final String description;

    ExecutionReportType(short wire, String description) {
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
    public static Optional<ExecutionReportType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(FULL);
            case 2 -> Optional.of(MINI);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
