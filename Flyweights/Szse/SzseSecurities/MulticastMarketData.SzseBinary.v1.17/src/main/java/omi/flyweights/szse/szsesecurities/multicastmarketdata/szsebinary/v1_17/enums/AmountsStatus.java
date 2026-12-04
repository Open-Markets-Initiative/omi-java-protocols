package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

/**
 * Status of the amount
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AmountsStatus {

    /**
     * PosAmt is fixed at 0.0000
     */
    QUOTA_UNAVAILABLE('1'),

    /**
     * The Quota Balance is less than 30% of the initial limit for the day and PosAmt carries the actual remaining credit limit
     */
    QUOTA_AVAILABLE('2'),

    /**
     * The Quota Balance is at or above 30% of the initial limit for the day and PosAmt is fixed at 0.0000
     */
    QUOTA_ADEQUATE('3');

    private static final AmountsStatus[] BY_WIRE = new AmountsStatus[256];

    static {
        for (AmountsStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AmountsStatus(char wire) {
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
    public static AmountsStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
