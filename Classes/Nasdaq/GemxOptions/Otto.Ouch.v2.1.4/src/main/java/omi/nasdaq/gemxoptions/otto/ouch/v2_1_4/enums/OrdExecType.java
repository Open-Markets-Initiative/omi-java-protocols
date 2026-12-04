package omi.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

import java.util.Optional;

/**
 * Type of the execution being reported: instrument (option) instrument order order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdExecType {

    /**
     * Execution of an order for a simple
     */
    EXECUTION_OF_AN_ORDER_FOR_A_SIMPLE('A', "Execution of an order for a simple"),

    /**
     * Execution of an order for a complex
     */
    EXECUTION_OF_AN_ORDER_FOR_A_COMPLEX('B', "Execution of an order for a complex"),

    /**
     * Execution of an option leg of a complex
     */
    EXECUTION_OF_AN_OPTION_LEG_OF_A_COMPLEX('C', "Execution of an option leg of a complex"),

    /**
     * Execution of a stock leg of a complex
     */
    EXECUTION_OF_A_STOCK_LEG_OF_A_COMPLEX('D', "Execution of a stock leg of a complex");

    private final char wire;

    private final String description;

    OrdExecType(char wire, String description) {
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
    public static Optional<OrdExecType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(EXECUTION_OF_AN_ORDER_FOR_A_SIMPLE);
            case 'B' -> Optional.of(EXECUTION_OF_AN_ORDER_FOR_A_COMPLEX);
            case 'C' -> Optional.of(EXECUTION_OF_AN_OPTION_LEG_OF_A_COMPLEX);
            case 'D' -> Optional.of(EXECUTION_OF_A_STOCK_LEG_OF_A_COMPLEX);
            default -> Optional.empty();
        };
    }
}
