package omi.flyweights.eurex.t7.eti.fbe.v13_1.enums;

/**
 * Defines the BasketTradeReportType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BasketTradeReportType {

    /**
     * Submit
     */
    SUBMIT((short) 0),

    /**
     * Addendum
     */
    ADDENDUM((short) 4),

    /**
     * No/Was (Substitute)
     */
    NO_WAS_SUBSTITUE((short) 5),

    /**
     * Terminate
     */
    TERMINATE((short) 19),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final BasketTradeReportType[] BY_WIRE = new BasketTradeReportType[256];

    static {
        for (BasketTradeReportType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BasketTradeReportType(short wire) {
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
    public static BasketTradeReportType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
