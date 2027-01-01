package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums;

import java.util.Optional;

/**
 * Whether the outage is starting or ending
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OutageStatus {

    /**
     * End Of Outage
     */
    END_OF_OUTAGE((short) 0, "End Of Outage"),

    /**
     * Start Of Outage
     */
    START_OF_OUTAGE((short) 1, "Start Of Outage");

    private final short wire;

    private final String description;

    OutageStatus(short wire, String description) {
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
    public static Optional<OutageStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(END_OF_OUTAGE);
            case 1 -> Optional.of(START_OF_OUTAGE);
            default -> Optional.empty();
        };
    }
}
