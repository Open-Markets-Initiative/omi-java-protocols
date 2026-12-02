package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Execution Type of the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecutionType {

    /**
     * New
     */
    NEW('0'),

    /**
     * Cancelled
     */
    CANCELLED('4'),

    /**
     * Amended Modified
     */
    AMENDED_MODIFIED('5'),

    /**
     * Rejected
     */
    REJECTED('8'),

    /**
     * Suspended
     */
    SUSPENDED('9'),

    /**
     * Expired
     */
    EXPIRED('C'),

    /**
     * Trade
     */
    TRADE('F'),

    /**
     * Trade Correct
     */
    TRADE_CORRECT('G'),

    /**
     * Trade Cancel
     */
    TRADE_CANCEL('H'),

    /**
     * Restated
     */
    RESTATED('D'),

    /**
     * Triggered
     */
    TRIGGERED('L');

    private static final ExecutionType[] BY_WIRE = new ExecutionType[256];

    static {
        for (ExecutionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecutionType(char wire) {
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
    public static ExecutionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
