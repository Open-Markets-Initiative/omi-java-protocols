package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Status of the trading member, blank on the request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BrokerStatus {

    /**
     * Suspended
     */
    SUSPENDED('S'),

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Deactivated
     */
    DEACTIVATED('D'),

    /**
     * Closeout
     */
    CLOSEOUT('C'),

    /**
     * Voluntary Close Out
     */
    VOLUNTARY_CLOSE_OUT('V');

    private static final BrokerStatus[] BY_WIRE = new BrokerStatus[256];

    static {
        for (BrokerStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BrokerStatus(char wire) {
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
    public static BrokerStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
