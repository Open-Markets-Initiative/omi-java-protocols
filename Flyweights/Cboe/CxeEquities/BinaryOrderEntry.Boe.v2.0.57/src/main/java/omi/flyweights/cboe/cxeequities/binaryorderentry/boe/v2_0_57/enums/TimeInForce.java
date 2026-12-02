package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_57.enums;

/**
 * Defines the TimeInForce values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY('0'),

    /**
     * GTC (allowed, but treated as Day)
     */
    GTC('1'),

    /**
     * At The Open
     */
    AT_THE_OPEN('2'),

    /**
     * IOC (Portion not filled immediately is cancelled. Mar- ket orders are implicitly IOC. Treated as Accept-Or-Cancel for RoutingInst = BP or BH )
     */
    IOC('3'),

    /**
     * GTD (expires at earlier of specified ExpireTime or end of day)
     */
    GTD('6'),

    /**
     * At The Close
     */
    AT_THE_CLOSE('7'),

    /**
     * Good For Auction (only valid if RoutingInst=BP or BU)
     */
    GOOD_FOR_AUCTION('8');

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForce(char wire) {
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
    public static TimeInForce get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
