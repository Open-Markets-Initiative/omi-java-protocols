package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * ExecType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New order
     */
    NEW('0'),

    /**
     * Order cancel
     */
    CANCEL('4'),

    /**
     * Order replace
     */
    REPLACE('5'),

    /**
     * Pending Cancel
     */
    P_CANCEL('6'),

    /**
     * Trade
     */
    TRADE('F'),

    /**
     * PreMatched Trade
     */
    PM_TRADE('L'),

    /**
     * PreMatched Trade Cancel
     */
    PM_TRADE_C('H');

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
