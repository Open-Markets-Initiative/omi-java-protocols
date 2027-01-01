package omi.coinbase.deribit.ordersapi.sbe.v1_5_23.enums;

import java.util.Optional;

/**
 * timeInForce
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Immediate-or-cancel
     */
    IMMEDIATE_OR_CANCEL((byte) -2, "Immediate-or-cancel"),

    /**
     * Fill-or-kill
     */
    FILL_OR_KILL((byte) -1, "Fill-or-kill"),

    /**
     * Good-til-cancel
     */
    GOOD_TIL_CANCEL((byte) 0, "Good-til-cancel"),

    /**
     * Good-til-day, cancelled at the next 08:00 UTC settlement
     */
    GOOD_TIL_DAY((byte) 1, "Good-til-day, cancelled at the next 08:00 UTC settlement");

    private final byte wire;

    private final String description;

    TimeInForce(byte wire, String description) {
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
    public static Optional<TimeInForce> fromWire(byte wire) {
        return switch (wire) {
            case -2 -> Optional.of(IMMEDIATE_OR_CANCEL);
            case -1 -> Optional.of(FILL_OR_KILL);
            case 0 -> Optional.of(GOOD_TIL_CANCEL);
            case 1 -> Optional.of(GOOD_TIL_DAY);
            default -> Optional.empty();
        };
    }
}
