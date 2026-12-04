package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

import java.util.Optional;

/**
 * Trade status, referring to Trade Session Status.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeStatus {

    /**
     * Unknown
     */
    UNKNOWN((short) 0, "Unknown"),

    /**
     * Halted
     */
    HALTED((short) 1, "Halted"),

    /**
     * Open
     */
    OPEN((short) 2, "Open"),

    /**
     * Closed
     */
    CLOSED((short) 3, "Closed"),

    /**
     * Pre Open
     */
    PRE_OPEN((short) 4, "Pre Open"),

    /**
     * Non Cancel Period
     */
    NON_CANCEL_PERIOD((short) 5, "Non Cancel Period");

    private final short wire;

    private final String description;

    TradeStatus(short wire, String description) {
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
    public static Optional<TradeStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(UNKNOWN);
            case 1 -> Optional.of(HALTED);
            case 2 -> Optional.of(OPEN);
            case 3 -> Optional.of(CLOSED);
            case 4 -> Optional.of(PRE_OPEN);
            case 5 -> Optional.of(NON_CANCEL_PERIOD);
            default -> Optional.empty();
        };
    }
}
