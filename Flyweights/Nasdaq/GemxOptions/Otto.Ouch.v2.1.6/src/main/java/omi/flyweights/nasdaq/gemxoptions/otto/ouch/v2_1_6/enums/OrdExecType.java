package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

/**
 * Instrument ID, as specified by Instrument Directory notifications.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdExecType {

    /**
     * Execution of an order for a simple instrument
     */
    EXECUTION_OF_AN_ORDER_FOR_A_SIMPLE_INSTRUMENT('A'),

    /**
     * Execution of an order for a complex instrument
     */
    EXECUTION_OF_AN_ORDER_FOR_A_COMPLEX_INSTRUMENT('B'),

    /**
     * Execution of an option leg of a complex order
     */
    EXECUTION_OF_AN_OPTION_LEG_OF_A_COMPLEX_ORDER('C'),

    /**
     * Execution of a stock leg of a complex order
     */
    EXECUTION_OF_A_STOCK_LEG_OF_A_COMPLEX_ORDER('D');

    private static final OrdExecType[] BY_WIRE = new OrdExecType[256];

    static {
        for (OrdExecType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrdExecType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrdExecType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
