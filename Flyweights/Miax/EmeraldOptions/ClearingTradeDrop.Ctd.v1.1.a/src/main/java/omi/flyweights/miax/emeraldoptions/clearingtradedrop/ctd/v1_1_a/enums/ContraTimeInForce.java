package omi.flyweights.miax.emeraldoptions.clearingtradedrop.ctd.v1_1_a.enums;

/**
 * ContraTimeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraTimeInForce {

    /**
     * Day
     */
    DAY('0'),

    /**
     * GTC (Good Till Canceled)
     */
    GTC('1'),

    /**
     * OPG (Opening transaction only or Cancel)
     */
    OPG('2'),

    /**
     * IOC (Immediate or Cancel)
     */
    IOC('3'),

    /**
     * FOK (Fill or Kill)
     */
    FOK('4'),

    /**
     * AtCrossing (Use only in the Liquidity gathering event specified in EventID; Auction or Cancel Order)
     */
    AT_CROSSING('9'),

    /**
     * SAO (Settlement Auction Only: Use only for Index Settlement Auctions on Settlement Day) – future use
     */
    SAO('A'),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final ContraTimeInForce[] BY_WIRE = new ContraTimeInForce[256];

    static {
        for (ContraTimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraTimeInForce(char wire) {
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
    public static ContraTimeInForce get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
