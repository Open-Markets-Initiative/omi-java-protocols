package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * The capacity for the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UmirAccountType {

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

    private static final UmirAccountType[] BY_WIRE = new UmirAccountType[256];

    static {
        for (UmirAccountType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UmirAccountType(char wire) {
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
    public static UmirAccountType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
