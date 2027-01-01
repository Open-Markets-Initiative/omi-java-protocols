package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * R: Price Ratio Y: Yield Ratio T: Tick.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BidAskSpreadUnitCode {

    /**
     * Price Ratio
     */
    PRICE_RATIO('R'),

    /**
     * Yield Ratio
     */
    YIELD_RATIO('Y'),

    /**
     * Tick
     */
    TICK('T'),

    /**
     * Absolute Value (Bond)
     */
    ABSOLUTE_VALUE('A');

    private static final BidAskSpreadUnitCode[] BY_WIRE = new BidAskSpreadUnitCode[256];

    static {
        for (BidAskSpreadUnitCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BidAskSpreadUnitCode(char wire) {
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
    public static BidAskSpreadUnitCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
