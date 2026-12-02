package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Indicates the type of Quote Request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRequestType {

    /**
     * Manual Named If Any Market Maker I Ds Are Specified Else Anonymous
     */
    MANUAL_NAMED_IF_ANY_MARKET_MAKER_I_DS_ARE_SPECIFIED_ELSE_ANONYMOUS((short) 0),

    /**
     * Automatic Named If Any Market Maker I Ds Are Specified Else Anonymous
     */
    AUTOMATIC_NAMED_IF_ANY_MARKET_MAKER_I_DS_ARE_SPECIFIED_ELSE_ANONYMOUS((short) 1),

    /**
     * Manual Named
     */
    MANUAL_NAMED((short) 2),

    /**
     * Manual Anonymous
     */
    MANUAL_ANONYMOUS((short) 3),

    /**
     * Automatic Named
     */
    AUTOMATIC_NAMED((short) 4),

    /**
     * Automatic Anonymous
     */
    AUTOMATIC_ANONYMOUS((short) 5);

    private static final QuoteRequestType[] BY_WIRE = new QuoteRequestType[256];

    static {
        for (QuoteRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteRequestType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteRequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
