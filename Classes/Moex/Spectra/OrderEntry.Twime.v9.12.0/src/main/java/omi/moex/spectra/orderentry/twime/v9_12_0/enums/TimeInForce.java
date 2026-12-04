package omi.moex.spectra.orderentry.twime.v9_12_0.enums;

import java.util.Optional;

/**
 * TimeInForce
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY((short) 0, "Day"),

    /**
     * IOC
     */
    IOC((short) 3, "IOC"),

    /**
     * FOK
     */
    FOK((short) 4, "FOK"),

    /**
     * GTD
     */
    GTD((short) 6, "GTD"),

    /**
     * BOC
     */
    BOC((short) 122, "BOC");

    private final short wire;

    private final String description;

    TimeInForce(short wire, String description) {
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
    public static Optional<TimeInForce> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DAY);
            case 3 -> Optional.of(IOC);
            case 4 -> Optional.of(FOK);
            case 6 -> Optional.of(GTD);
            case 122 -> Optional.of(BOC);
            default -> Optional.empty();
        };
    }
}
