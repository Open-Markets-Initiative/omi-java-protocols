package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Trade message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeMessageType {

    /**
     * Auction Status Message
     */
    AUCTION_STATUS_MESSAGE('A'),

    /**
     * Trade Correction Message
     */
    TRADE_CORRECTION_MESSAGE('C'),

    /**
     * Fractional Trade Correction Message
     */
    FRACTIONAL_TRADE_CORRECTION_MESSAGE('O'),

    /**
     * Long Trade Message
     */
    LONG_TRADE_MESSAGE('L'),

    /**
     * Fractional Long Trade Message
     */
    FRACTIONAL_LONG_TRADE_MESSAGE('R'),

    /**
     * Trading Status Message
     */
    TRADING_STATUS_MESSAGE('S'),

    /**
     * Short Trade Message
     */
    SHORT_TRADE_MESSAGE('T'),

    /**
     * Fractional Short Trade Message
     */
    FRACTIONAL_SHORT_TRADE_MESSAGE('H'),

    /**
     * Trade Cancel Error Message
     */
    TRADE_CANCEL_ERROR_MESSAGE('X'),

    /**
     * Fractional Trade Cancel Error Message
     */
    FRACTIONAL_TRADE_CANCEL_ERROR_MESSAGE('E');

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
