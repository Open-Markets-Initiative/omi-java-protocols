package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Type of execution being reported. Uses subset of ExecType for trade capture reports
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecType {

    /**
     * Not applicable
     */
    NA((short) 1, "Not applicable"),

    /**
     * Rejected
     */
    REJECTED((short) 8, "Rejected"),

    /**
     * Expired
     */
    EXPIRED((short) 12, "Expired"),

    /**
     * Trade
     */
    TRADE((short) 15, "Trade"),

    /**
     * Trade Correct
     */
    TRADE_CORRECT((short) 16, "Trade Correct"),

    /**
     * Trade Cancel
     */
    TRADE_CANCEL((short) 17, "Trade Cancel");

    private final short wire;

    private final String description;

    ExecType(short wire, String description) {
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
    public static Optional<ExecType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NA);
            case 8 -> Optional.of(REJECTED);
            case 12 -> Optional.of(EXPIRED);
            case 15 -> Optional.of(TRADE);
            case 16 -> Optional.of(TRADE_CORRECT);
            case 17 -> Optional.of(TRADE_CANCEL);
            default -> Optional.empty();
        };
    }
}
