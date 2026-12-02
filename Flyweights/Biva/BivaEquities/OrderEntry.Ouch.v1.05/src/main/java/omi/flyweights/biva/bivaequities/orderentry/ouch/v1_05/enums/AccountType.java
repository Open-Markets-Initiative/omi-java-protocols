package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums;

/**
 * Account type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AccountType {

    /**
     * Client
     */
    CLIENT('C'),

    /**
     * House
     */
    HOUSE('H'),

    /**
     * Other
     */
    OTHER('O'),

    /**
     * Strategy
     */
    STRATEGY('Y'),

    /**
     * Market Maker
     */
    MARKET_MAKER('M'),

    /**
     * Stabilisation
     */
    STABILISATION('S');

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
