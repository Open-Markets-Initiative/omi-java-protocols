package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Clearing status of the trading member
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearingStatus {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Suspended
     */
    SUSPENDED('S'),

    /**
     * Deactivated
     */
    DEACTIVATED('D'),

    /**
     * Voluntary Close Out
     */
    VOLUNTARY_CLOSE_OUT('V');

    private static final ClearingStatus[] BY_WIRE = new ClearingStatus[256];

    static {
        for (ClearingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClearingStatus(char wire) {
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
    public static ClearingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
