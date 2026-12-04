package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * MessageEventSource
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageEventSource {

    /**
     * Normal
     */
    NORMAL((short) 0, "Normal"),

    /**
     * MDReplenishment
     */
    MD_REPLENISHMENT((short) 1, "MDReplenishment"),

    /**
     * BufferedConnection
     */
    BUFFERED_CONNECTION((short) 2, "BufferedConnection"),

    /**
     * PeriodicMDUpdate
     */
    PERIODIC_MD_UPDATE((short) 3, "PeriodicMDUpdate"),

    /**
     * MessageEventSource
     */
    NO_VALUE((short) 255, "MessageEventSource");

    private final short wire;

    private final String description;

    MessageEventSource(short wire, String description) {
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
    public static Optional<MessageEventSource> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NORMAL);
            case 1 -> Optional.of(MD_REPLENISHMENT);
            case 2 -> Optional.of(BUFFERED_CONNECTION);
            case 3 -> Optional.of(PERIODIC_MD_UPDATE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
