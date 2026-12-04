package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_52.enums;

/**
 * tradingSide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSide {

    /**
     * Bid_Only
     */
    BID_ONLY((short) 1),

    /**
     * Offer_Only
     */
    OFFER_ONLY((short) 2),

    /**
     * PAKO
     */
    PAKO((short) 3),

    /**
     * Both_Sides
     */
    BOTH_SIDES((short) 4),

    /**
     * tradingSide
     */
    NO_VALUE((short) 255);

    private static final TradingSide[] BY_WIRE = new TradingSide[256];

    static {
        for (TradingSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSide(short wire) {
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
    public static TradingSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
