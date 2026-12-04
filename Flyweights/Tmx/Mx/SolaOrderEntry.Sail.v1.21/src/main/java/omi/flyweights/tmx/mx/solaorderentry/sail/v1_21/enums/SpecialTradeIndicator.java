package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Identifies a particular TradeType: ‘ ’ = Normal Trade A = As Of Trade B = Block Trade C = Contingent Trade D = Cross E = Exchange For Physical H = Hidden Trade I = Implied J = Delta Trade K = Committed Block L = Late Trade M = For future use N = For future use O = For future use P = For future use Q = For future use T = Committed U = Basis On Close V = Trade Correction Z = Price/Volume Adjustment Trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialTradeIndicator {

    /**
     * Normal Trade
     */
    NORMAL_TRADE(' '),

    /**
     * As Of Trade
     */
    AS_OF_TRADE('A'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('B'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('C'),

    /**
     * Cross
     */
    CROSS('D'),

    /**
     * Exchange For Physical
     */
    EXCHANGE_FOR_PHYSICAL('E'),

    /**
     * Hidden Trade
     */
    HIDDEN_TRADE('H'),

    /**
     * Implied
     */
    IMPLIED('I'),

    /**
     * Delta Trade
     */
    DELTA_TRADE('J'),

    /**
     * Committed Block
     */
    COMMITTED_BLOCK('K'),

    /**
     * Late Trade
     */
    LATE_TRADE('L'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_M('M'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_N('N'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_O('O'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_P('P'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_Q('Q'),

    /**
     * Committed
     */
    COMMITTED('T'),

    /**
     * Basis On Close
     */
    BASIS_ON_CLOSE('U'),

    /**
     * Trade Correction
     */
    TRADE_CORRECTION('V'),

    /**
     * Price Volume Adjustment Trade
     */
    PRICE_VOLUME_ADJUSTMENT_TRADE('Z');

    private static final SpecialTradeIndicator[] BY_WIRE = new SpecialTradeIndicator[256];

    static {
        for (SpecialTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SpecialTradeIndicator(char wire) {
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
    public static SpecialTradeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
