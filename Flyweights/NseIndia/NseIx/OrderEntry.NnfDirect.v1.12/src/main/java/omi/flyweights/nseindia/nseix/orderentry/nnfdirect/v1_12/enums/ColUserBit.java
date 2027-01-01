package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Cancel on logout status to be set
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ColUserBit {

    /**
     * Disable Col Status
     */
    DISABLE_COL_STATUS('0'),

    /**
     * Enable Col Status
     */
    ENABLE_COL_STATUS('1');

    private static final ColUserBit[] BY_WIRE = new ColUserBit[256];

    static {
        for (ColUserBit value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ColUserBit(char wire) {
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
    public static ColUserBit get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
