package omi.eurex.t7.edci.fbe.v15_0.enums;

import java.util.Optional;

/**
 * Defines the TradSesEvent values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesEvent {

    /**
     * Start of Service
     */
    START_OF_SERVICE((short) 101, "Start of Service"),

    /**
     * End of Restatement
     */
    END_OF_RESTATEMENT((short) 103, "End of Restatement"),

    /**
     * End of Service
     */
    END_OF_DAY_SERVICE((short) 104, "End of Service"),

    /**
     * End of Order book synchronization
     */
    END_OF_ORDER_BOOK_SYNCH((short) 107, "End of Order book synchronization"),

    /**
     * Start of Order book synchronization
     */
    START_OF_ORDER_BOOK_SYNCH((short) 108, "Start of Order book synchronization"),

    /**
     * Order book reset
     */
    ORDER_BOOK_RESET((short) 109, "Order book reset"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    TradSesEvent(short wire, String description) {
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
    public static Optional<TradSesEvent> fromWire(short wire) {
        return switch (wire) {
            case 101 -> Optional.of(START_OF_SERVICE);
            case 103 -> Optional.of(END_OF_RESTATEMENT);
            case 104 -> Optional.of(END_OF_DAY_SERVICE);
            case 107 -> Optional.of(END_OF_ORDER_BOOK_SYNCH);
            case 108 -> Optional.of(START_OF_ORDER_BOOK_SYNCH);
            case 109 -> Optional.of(ORDER_BOOK_RESET);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
