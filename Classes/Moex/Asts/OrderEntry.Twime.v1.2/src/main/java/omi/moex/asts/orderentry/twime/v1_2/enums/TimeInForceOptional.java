package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * TimeInForce
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForceOptional {

    /**
     * Put in the queue
     */
    DAY((byte) 0, "Put in the queue"),

    /**
     * Fill or kill
     */
    FO_K((byte) 4, "Fill or kill"),

    /**
     * Withdraw the balance
     */
    IO_C((byte) 3, "Withdraw the balance"),

    /**
     * Passive Only
     */
    PO((byte) 8, "Passive Only");

    private final byte wire;

    private final String description;

    TimeInForceOptional(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<TimeInForceOptional> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(DAY);
            case 4 -> Optional.of(FO_K);
            case 3 -> Optional.of(IO_C);
            case 8 -> Optional.of(PO);
            default -> Optional.empty();
        };
    }
}
