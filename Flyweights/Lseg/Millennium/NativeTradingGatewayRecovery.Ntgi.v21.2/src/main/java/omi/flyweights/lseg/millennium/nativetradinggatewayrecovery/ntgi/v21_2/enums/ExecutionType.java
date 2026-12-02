package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Defines the ExecutionType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecutionType {

    /**
     * Cancelled
     */
    CANCELLED('4'),

    /**
     * Expired
     */
    EXPIRED('C'),

    /**
     * Restated
     */
    RESTATED('D'),

    /**
     * Trade
     */
    TRADE('F'),

    /**
     * Trade Cancel
     */
    TRADE_CANCEL('H');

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
