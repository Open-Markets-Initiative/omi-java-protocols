package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * Execution type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New
     */
    NEW('0'),

    /**
     * Cancel
     */
    CANCEL('4'),

    /**
     * Decrease
     */
    DECREASE('5'),

    /**
     * New And Execution Report
     */
    NEW_AND_EXECUTION_REPORT('6'),

    /**
     * Execution Report
     */
    EXECUTION_REPORT('F'),

    /**
     * Query
     */
    QUERY('I'),

    /**
     * Modify Price Replying To The Modifying Line
     */
    MODIFY_PRICE_REPLYING_TO_THE_MODIFYING_LINE('M'),

    /**
     * Modify Price Replying To The Original Line
     */
    MODIFY_PRICE_REPLYING_TO_THE_ORIGINAL_LINE('m');

    private static final ExecType[] BY_WIRE = new ExecType[256];

    static {
        for (ExecType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecType(char wire) {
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
    public static ExecType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
