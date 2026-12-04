package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Identifies a particular TradeType: ‘ ’ = Normal Trade A = As Of Trade B = Block Trade C = Contingent Trade D = Cross E = Exchange For Physical H = Hidden Trade I = Implied J = Delta Trade K = Committed Block L = Late Trade M = For future use N = For future use O = For future use P = For future use Q = For future use T = Committed U = Basis On Close V = Trade Correction Z = Price/Volume Adjustment Trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SpecialTradeIndicator {

    /**
     * Normal Trade
     */
    NORMAL_TRADE(' ', "Normal Trade"),

    /**
     * As Of Trade
     */
    AS_OF_TRADE('A', "As Of Trade"),

    /**
     * Block Trade
     */
    BLOCK_TRADE('B', "Block Trade"),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('C', "Contingent Trade"),

    /**
     * Cross
     */
    CROSS('D', "Cross"),

    /**
     * Exchange For Physical
     */
    EXCHANGE_FOR_PHYSICAL('E', "Exchange For Physical"),

    /**
     * Hidden Trade
     */
    HIDDEN_TRADE('H', "Hidden Trade"),

    /**
     * Implied
     */
    IMPLIED('I', "Implied"),

    /**
     * Delta Trade
     */
    DELTA_TRADE('J', "Delta Trade"),

    /**
     * Committed Block
     */
    COMMITTED_BLOCK('K', "Committed Block"),

    /**
     * Late Trade
     */
    LATE_TRADE('L', "Late Trade"),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_M('M', "For Future Use"),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_N('N', "For Future Use"),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_O('O', "For Future Use"),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_P('P', "For Future Use"),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_Q('Q', "For Future Use"),

    /**
     * Committed
     */
    COMMITTED('T', "Committed"),

    /**
     * Basis On Close
     */
    BASIS_ON_CLOSE('U', "Basis On Close"),

    /**
     * Trade Correction
     */
    TRADE_CORRECTION('V', "Trade Correction"),

    /**
     * Price Volume Adjustment Trade
     */
    PRICE_VOLUME_ADJUSTMENT_TRADE('Z', "Price Volume Adjustment Trade");

    private final char wire;

    private final String description;

    SpecialTradeIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<SpecialTradeIndicator> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NORMAL_TRADE);
            case 'A' -> Optional.of(AS_OF_TRADE);
            case 'B' -> Optional.of(BLOCK_TRADE);
            case 'C' -> Optional.of(CONTINGENT_TRADE);
            case 'D' -> Optional.of(CROSS);
            case 'E' -> Optional.of(EXCHANGE_FOR_PHYSICAL);
            case 'H' -> Optional.of(HIDDEN_TRADE);
            case 'I' -> Optional.of(IMPLIED);
            case 'J' -> Optional.of(DELTA_TRADE);
            case 'K' -> Optional.of(COMMITTED_BLOCK);
            case 'L' -> Optional.of(LATE_TRADE);
            case 'M' -> Optional.of(FOR_FUTURE_USE_M);
            case 'N' -> Optional.of(FOR_FUTURE_USE_N);
            case 'O' -> Optional.of(FOR_FUTURE_USE_O);
            case 'P' -> Optional.of(FOR_FUTURE_USE_P);
            case 'Q' -> Optional.of(FOR_FUTURE_USE_Q);
            case 'T' -> Optional.of(COMMITTED);
            case 'U' -> Optional.of(BASIS_ON_CLOSE);
            case 'V' -> Optional.of(TRADE_CORRECTION);
            case 'Z' -> Optional.of(PRICE_VOLUME_ADJUSTMENT_TRADE);
            default -> Optional.empty();
        };
    }
}
