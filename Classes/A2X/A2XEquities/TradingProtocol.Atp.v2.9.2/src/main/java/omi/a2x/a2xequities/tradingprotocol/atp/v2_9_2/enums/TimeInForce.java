package omi.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums;

import java.util.Optional;

/**
 * Time in force for this order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day order
     */
    DAY((short) 1, "Day order"),

    /**
     * Fill or Kill (FOK)
     */
    FILL_OR_KILL((short) 2, "Fill or Kill (FOK)"),

    /**
     * Immediate or Cancel (IOC)
     */
    IMMEDIATE_OR_CANCEL((short) 3, "Immediate or Cancel (IOC)"),

    /**
     * Good for Auction (GFA)
     */
    GOOD_FOR_AUCTION((short) 9, "Good for Auction (GFA)");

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
            case 1 -> Optional.of(DAY);
            case 2 -> Optional.of(FILL_OR_KILL);
            case 3 -> Optional.of(IMMEDIATE_OR_CANCEL);
            case 9 -> Optional.of(GOOD_FOR_AUCTION);
            default -> Optional.empty();
        };
    }
}
