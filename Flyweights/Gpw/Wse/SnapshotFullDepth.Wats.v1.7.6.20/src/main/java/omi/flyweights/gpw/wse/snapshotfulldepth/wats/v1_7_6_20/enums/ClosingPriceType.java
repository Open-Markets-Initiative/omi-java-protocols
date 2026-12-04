package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Closing Price Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClosingPriceType {

    /**
     * Initial price of the instrument
     */
    INITIAL_PRICE((short) 1),

    /**
     * Last traded price
     */
    LTP((short) 2),

    /**
     * Last adjusted closing price
     */
    LAST_ACP((short) 3),

    /**
     * Fair value
     */
    FAIR_VALUE((short) 4),

    /**
     * Daily Settlement Price
     */
    DAILY_SETTLEMENT_PRICE((short) 5),

    /**
     * Final Settlement Price
     */
    FINAL_SETTLEMENT_PRICE((short) 6);

    private static final ClosingPriceType[] BY_WIRE = new ClosingPriceType[256];

    static {
        for (ClosingPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClosingPriceType(short wire) {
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
    public static ClosingPriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
