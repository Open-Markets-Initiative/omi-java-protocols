package omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_c.enums;

/**
 * Reason for this update
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Reason {

    /**
     * New Trade
     */
    NEW_TRADE((short) 0),

    /**
     * Trade Cancellation
     */
    TRADE_CANCELLATION((short) 1),

    /**
     * Trade Error
     */
    TRADE_ERROR((short) 2),

    /**
     * Trade Correction
     */
    TRADE_CORRECTION((short) 3),

    /**
     * Closing End Trade Summary
     */
    CLOSING_END_TRADE_SUMMARY((short) 4);

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Reason(short wire) {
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
    public static Reason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
