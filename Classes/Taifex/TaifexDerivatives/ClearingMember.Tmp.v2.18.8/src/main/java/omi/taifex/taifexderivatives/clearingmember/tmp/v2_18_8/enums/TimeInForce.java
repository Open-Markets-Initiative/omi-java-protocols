package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_8.enums;

import java.util.Optional;

/**
 * Order condition.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Rod
     */
    ROD((short) 0, "Rod"),

    /**
     * Ioc
     */
    IOC((short) 3, "Ioc"),

    /**
     * Fok
     */
    FOK((short) 4, "Fok"),

    /**
     * Automatically Cancelled After A Period Of Time
     */
    AUTOMATICALLY_CANCELLED_AFTER_A_PERIOD_OF_TIME((short) 8, "Automatically Cancelled After A Period Of Time");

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
            case 0 -> Optional.of(ROD);
            case 3 -> Optional.of(IOC);
            case 4 -> Optional.of(FOK);
            case 8 -> Optional.of(AUTOMATICALLY_CANCELLED_AFTER_A_PERIOD_OF_TIME);
            default -> Optional.empty();
        };
    }
}
