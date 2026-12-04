package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Indicates the order's time in force (e.g. GTC)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * A day order is valid until the end of the trading day
     */
    DAY((short) 1, "A day order is valid until the end of the trading day"),

    /**
     * A GTC order is good till canceled
     */
    GTC((short) 2, "A GTC order is good till canceled"),

    /**
     * An Immediate or Cancel order must be filled immediately or canceled
     */
    IOC((short) 3, "An Immediate or Cancel order must be filled immediately or canceled"),

    /**
     * A Fill or Kill order must be immediately fully filled or canceled
     */
    FOK((short) 4, "A Fill or Kill order must be immediately fully filled or canceled"),

    /**
     * Valid For Auction
     */
    VFA((short) 5, "Valid For Auction"),

    /**
     * A Good Till Date order must be filled before timestamp provided in `Expire` field or canceled
     */
    GTD((short) 6, "A Good Till Date order must be filled before timestamp provided in `Expire` field or canceled"),

    /**
     * Valid For Closing
     */
    VFC((short) 7, "Valid For Closing"),

    /**
     * A Good Till Time order must be filled before timestamp provided in `Expire` field or canceled within the day of submission
     */
    GTT((short) 8, "A Good Till Time order must be filled before timestamp provided in `Expire` field or canceled within the day of submission");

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
            case 2 -> Optional.of(GTC);
            case 3 -> Optional.of(IOC);
            case 4 -> Optional.of(FOK);
            case 5 -> Optional.of(VFA);
            case 6 -> Optional.of(GTD);
            case 7 -> Optional.of(VFC);
            case 8 -> Optional.of(GTT);
            default -> Optional.empty();
        };
    }
}
