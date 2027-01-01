package omi.flyweights.siac.cts.output.cta.v1_91.enums;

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
     * Long Trade Message
     */
    LONG_TRADE_MESSAGE('L'),

    /**
     * Trading Status Message
     */
    TRADING_STATUS_MESSAGE('S'),

    /**
     * Short Trade Message
     */
    SHORT_TRADE_MESSAGE('T'),

    /**
     * Trade Cancel Error Message
     */
    TRADE_CANCEL_ERROR_MESSAGE('X');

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
