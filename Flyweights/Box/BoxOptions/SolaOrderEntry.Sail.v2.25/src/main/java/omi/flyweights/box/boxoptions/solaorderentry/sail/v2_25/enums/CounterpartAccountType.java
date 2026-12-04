package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * 6: Public Customer 7: Broker Dealer 8: Market Maker T: Professional Customer W: Broker Dealer cleared as Customer X: Away Market Maker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CounterpartAccountType {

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
     * Broker Dealer Cleared As Customer
     */
    BROKER_DEALER_CLEARED_AS_CUSTOMER('W'),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER('X');

    private static final CounterpartAccountType[] BY_WIRE = new CounterpartAccountType[256];

    static {
        for (CounterpartAccountType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CounterpartAccountType(char wire) {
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
    public static CounterpartAccountType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
