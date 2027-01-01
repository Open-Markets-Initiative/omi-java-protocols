package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Trading status of the security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * Preopen
     */
    PREOPEN((short) 1, "Preopen"),

    /**
     * Open
     */
    OPEN((short) 2, "Open"),

    /**
     * Suspended
     */
    SUSPENDED((short) 3, "Suspended"),

    /**
     * Preopen extended
     */
    PREOPEN_EXTENDED((short) 4, "Preopen extended");

    private final short wire;

    private final String description;

    TradingStatus(short wire, String description) {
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
    public static Optional<TradingStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PREOPEN);
            case 2 -> Optional.of(OPEN);
            case 3 -> Optional.of(SUSPENDED);
            case 4 -> Optional.of(PREOPEN_EXTENDED);
            default -> Optional.empty();
        };
    }
}
