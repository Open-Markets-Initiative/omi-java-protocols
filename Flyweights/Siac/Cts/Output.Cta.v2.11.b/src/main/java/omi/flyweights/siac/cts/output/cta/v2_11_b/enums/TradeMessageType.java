package omi.flyweights.siac.cts.output.cta.v2_11_b.enums;

/**
 * Identifies the type of Trade message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeMessageType {

    /**
     * Auction Status
     */
    AUCTION_STATUS('A'),

    /**
     * Trade Correction
     */
    TRADE_CORRECTION('C'),

    /**
     * Fractional Trade Correction
     */
    FRACTIONAL_TRADE_CORRECTION('O'),

    /**
     * Long Trade
     */
    LONG_TRADE('L'),

    /**
     * Fractional Long Trade
     */
    FRACTIONAL_LONG_TRADE('R'),

    /**
     * Trading Status
     */
    TRADING_STATUS('S'),

    /**
     * Short Trade
     */
    SHORT_TRADE('T'),

    /**
     * Fractional Short Trade
     */
    FRACTIONAL_SHORT_TRADE('H'),

    /**
     * Trade Cancel Error
     */
    TRADE_CANCEL_ERROR('X'),

    /**
     * Fractional Trade Cancel Error
     */
    FRACTIONAL_TRADE_CANCEL_ERROR('E');

    private static final TradeMessageType[] BY_WIRE = new TradeMessageType[256];

    static {
        for (TradeMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeMessageType(char wire) {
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
    public static TradeMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
