package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Identifies the origin of the Trade: F = Traded during continuous trading following FIFO algorithm M = Trade entered by MOD O = Traded during opening
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Traded During Continuous Trading Following Fifo Algorithm
     */
    TRADED_DURING_CONTINUOUS_TRADING_FOLLOWING_FIFO_ALGORITHM('F'),

    /**
     * Trade Entered By Mod
     */
    TRADE_ENTERED_BY_MOD('M'),

    /**
     * Traded During Opening
     */
    TRADED_DURING_OPENING('O');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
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
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
