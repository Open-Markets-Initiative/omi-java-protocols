package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Identifies the type of account: 1 = Customer 2 = House 4 = Pro 5 = Non Client D = Non Client Shareholder H = Customer Shareholder I = Customer Insider L = Pro Shareholder N = House Insider O = House Shareholder R = Non Client Insider S = Pro Insider A combination of the above values without a comma may be used, but only within the GZ: User Global Cancellation message (see AccountType List below).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AccountType {

    /**
     * Customer
     */
    CUSTOMER('1'),

    /**
     * House
     */
    HOUSE('2'),

    /**
     * Pro
     */
    PRO('4'),

    /**
     * Non Client
     */
    NON_CLIENT('5'),

    /**
     * Non Client Shareholder
     */
    NON_CLIENT_SHAREHOLDER('D'),

    /**
     * Customer Shareholder
     */
    CUSTOMER_SHAREHOLDER('H'),

    /**
     * Customer Insider
     */
    CUSTOMER_INSIDER('I'),

    /**
     * Pro Shareholder
     */
    PRO_SHAREHOLDER('L'),

    /**
     * House Insider
     */
    HOUSE_INSIDER('N'),

    /**
     * House Shareholder
     */
    HOUSE_SHAREHOLDER('O'),

    /**
     * Non Client Insider
     */
    NON_CLIENT_INSIDER('R'),

    /**
     * Pro Insider
     */
    PRO_INSIDER('S');

    private static final AccountType[] BY_WIRE = new AccountType[256];

    static {
        for (AccountType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AccountType(char wire) {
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
    public static AccountType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
