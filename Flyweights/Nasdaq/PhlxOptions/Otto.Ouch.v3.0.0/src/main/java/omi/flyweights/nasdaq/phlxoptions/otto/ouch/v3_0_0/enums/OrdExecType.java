package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * Type of the execution being reported: A=Execution of an order for a simple instrument (option), B=Execution of an order for a complex instrument, C=Execution of an option leg of a complex order, D=Execution of a stock leg of a complex order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrdExecType {

    /**
     * Execution of an order for a simple instrument (option)
     */
    SIMPLE_INSTRUMENT('A'),

    /**
     * Execution of an order for a complex instrument
     */
    COMPLEX_INSTRUMENT('B'),

    /**
     * Execution of an option leg of a complex order
     */
    COMPLEX_OPTION_LEG('C'),

    /**
     * Execution of a stock leg of a complex order
     */
    COMPLEX_STOCK_LEG('D');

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
