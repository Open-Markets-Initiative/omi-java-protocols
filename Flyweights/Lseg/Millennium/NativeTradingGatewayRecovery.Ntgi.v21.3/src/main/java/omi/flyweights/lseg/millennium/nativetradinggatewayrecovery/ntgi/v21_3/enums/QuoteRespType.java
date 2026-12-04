package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums;

/**
 * Defines the QuoteRespType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRespType {

    /**
     * Hit Lift
     */
    HIT_LIFT((short) 1),

    /**
     * Expired
     */
    EXPIRED((short) 3),

    /**
     * End Trade
     */
    END_TRADE((short) 7),

    /**
     * Timed Out
     */
    TIMED_OUT((short) 8),

    /**
     * Cancelled
     */
    CANCELLED((short) 11),

    /**
     * Replace
     */
    REPLACE((short) 100),

    /**
     * Executable
     */
    EXECUTABLE((short) 101),

    /**
     * Make Rfq Quotes Public
     */
    MAKE_RFQ_QUOTES_PUBLIC((short) 102);

    private static final QuoteRespType[] BY_WIRE = new QuoteRespType[256];

    static {
        for (QuoteRespType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteRespType(short wire) {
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
    public static QuoteRespType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
