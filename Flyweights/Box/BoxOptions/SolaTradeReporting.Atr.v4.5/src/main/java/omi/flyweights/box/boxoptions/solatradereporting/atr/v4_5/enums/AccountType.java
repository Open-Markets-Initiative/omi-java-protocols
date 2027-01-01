package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.enums;

/**
 * Account type of the Executing Broker of the trade 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer V: Floor Broker Customer W: Broker Dealer cleared as Customer X: Away Market Maker Y: Floor Broker Dealer Z: Floor Market Maker FLEX Symbology: Symbol is prefixed by one of the following: ‘1’ (American FLEX Option, Physical-Settled) ‘2’ (European FLEX Option, Physical-Settled) ‘3’ (American FLEX Option, Cash-Settled) ‘4’ (European FLEX Option, Cash-Settled)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AccountType {

    /**
     * Public Customer
     */
    PUBLIC_CUSTOMER('6'),

    /**
     * Broker Dealer
     */
    BROKER_DEALER('7'),

    /**
     * Market Maker
     */
    MARKET_MAKER('8'),

    /**
     * Professional Customer
     */
    PROFESSIONAL_CUSTOMER('T'),

    /**
     * Floor Broker Customer
     */
    FLOOR_BROKER_CUSTOMER('V'),

    /**
     * Broker Dealer Cleared As Customer
     */
    BROKER_DEALER_CLEARED_AS_CUSTOMER('W'),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER('X'),

    /**
     * Floor Broker Dealer
     */
    FLOOR_BROKER_DEALER('Y'),

    /**
     * Floor Market Maker
     */
    FLOOR_MARKET_MAKER('Z');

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
