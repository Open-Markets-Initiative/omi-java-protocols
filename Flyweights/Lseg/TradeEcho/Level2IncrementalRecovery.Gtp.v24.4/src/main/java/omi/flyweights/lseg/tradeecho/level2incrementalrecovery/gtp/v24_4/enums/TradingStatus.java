package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.enums;

/**
 * Current Trading status of the Instrument. Populated only when the message is sent at the end of individual order book snapshots during a trading session.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingStatus {

    /**
     * Inactive Or Underlying Suspended
     */
    INACTIVE_OR_UNDERLYING_SUSPENDED('1'),

    /**
     * Suspended
     */
    SUSPENDED('2'),

    /**
     * Active
     */
    ACTIVE('3'),

    /**
     * Regulatory Halt
     */
    REGULATORY_HALT('P');

    private static final TradingStatus[] BY_WIRE = new TradingStatus[256];

    static {
        for (TradingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingStatus(char wire) {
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
    public static TradingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
