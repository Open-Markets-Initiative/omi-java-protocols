package omi.moex.asts.orderentry.twime.v1_2.enums;

import java.util.Optional;

/**
 * ExecType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New order
     */
    NEW('0', "New order"),

    /**
     * Order cancel
     */
    CANCEL('4', "Order cancel"),

    /**
     * Order replace
     */
    REPLACE('5', "Order replace"),

    /**
     * Pending Cancel
     */
    P_CANCEL('6', "Pending Cancel"),

    /**
     * Trade
     */
    TRADE('F', "Trade"),

    /**
     * PreMatched Trade
     */
    PM_TRADE('L', "PreMatched Trade"),

    /**
     * PreMatched Trade Cancel
     */
    PM_TRADE_C('H', "PreMatched Trade Cancel");

    private final char wire;

    private final String description;

    ExecType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<ExecType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NEW);
            case '4' -> Optional.of(CANCEL);
            case '5' -> Optional.of(REPLACE);
            case '6' -> Optional.of(P_CANCEL);
            case 'F' -> Optional.of(TRADE);
            case 'L' -> Optional.of(PM_TRADE);
            case 'H' -> Optional.of(PM_TRADE_C);
            default -> Optional.empty();
        };
    }
}
