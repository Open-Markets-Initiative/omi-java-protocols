package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * UMIRAccountType for Buy side
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BuyUmirAccountType {

    /**
     * Inventory
     */
    INVENTORY('I'),

    /**
     * Non Client
     */
    NON_CLIENT('N'),

    /**
     * Client
     */
    CLIENT('C'),

    /**
     * Specialist
     */
    SPECIALIST('S'),

    /**
     * Options Firm Account
     */
    OPTIONS_FIRM_ACCOUNT('F'),

    /**
     * Options Market Maker
     */
    OPTIONS_MARKET_MAKER('M'),

    /**
     * Bundled
     */
    BUNDLED('B'),

    /**
     * Multi Client
     */
    MULTI_CLIENT('X');

    private static final BuyUmirAccountType[] BY_WIRE = new BuyUmirAccountType[256];

    static {
        for (BuyUmirAccountType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BuyUmirAccountType(char wire) {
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
    public static BuyUmirAccountType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
