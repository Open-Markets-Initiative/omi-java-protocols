package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * execType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecType {

    /**
     * New
     */
    NEW('0'),

    /**
     * PartialFill
     */
    PARTIAL_FILL('1'),

    /**
     * Fill
     */
    FILL('2'),

    /**
     * Cancelled
     */
    CANCELLED('4'),

    /**
     * Replaced
     */
    REPLACED('5'),

    /**
     * Rejected
     */
    REJECTED('8'),

    /**
     * Restated
     */
    RESTATED('D'),

    /**
     * TradeCorrect
     */
    TRADE_CORRECT('G'),

    /**
     * TradeCancel
     */
    TRADE_CANCEL('H');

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
