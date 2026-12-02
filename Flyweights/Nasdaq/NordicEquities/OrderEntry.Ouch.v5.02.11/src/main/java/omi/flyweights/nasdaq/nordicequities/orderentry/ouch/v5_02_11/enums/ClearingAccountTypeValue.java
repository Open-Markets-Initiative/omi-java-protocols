package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Account type used for the order when submitted to clearing
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClearingAccountTypeValue {

    /**
     * Customer Client
     */
    CUSTOMER_CLIENT('1'),

    /**
     * Firm House
     */
    FIRM_HOUSE('2');

    private static final ClearingAccountTypeValue[] BY_WIRE = new ClearingAccountTypeValue[256];

    static {
        for (ClearingAccountTypeValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClearingAccountTypeValue(char wire) {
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
    public static ClearingAccountTypeValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
