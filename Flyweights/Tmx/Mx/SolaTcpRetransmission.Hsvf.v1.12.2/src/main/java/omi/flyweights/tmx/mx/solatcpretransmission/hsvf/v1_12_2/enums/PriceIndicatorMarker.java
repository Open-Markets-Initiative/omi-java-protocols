package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums;

/**
 * Defines the PriceIndicatorMarker values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceIndicatorMarker {

    /**
     * Asof Trade
     */
    ASOF_TRADE('A'),

    /**
     * Block Trade
     */
    BLOCK_TRADE('B'),

    /**
     * Actual Transaction Took Place
     */
    ACTUAL_TRANSACTION_TOOK_PLACE(' '),

    /**
     * Crossed
     */
    CROSSED('D'),

    /**
     * Efp Reporting
     */
    EFP_REPORTING('E'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('G'),

    /**
     * Riskless Basis Cross
     */
    RISKLESS_BASIS_CROSS('H'),

    /**
     * Implied Trade
     */
    IMPLIED_TRADE('I'),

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
     * Strategy Reporting
     */
    STRATEGY_REPORTING('P'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_Q('Q'),

    /**
     * Efr Reporting
     */
    EFR_REPORTING('R'),

    /**
     * Reference Price (volume field zero filled)
     */
    REFERENCE_PRICE('S'),

    /**
     * Trade Correction
     */
    TRADE_CORRECTION('t'),

    /**
     * Committed
     */
    COMMITTED('T'),

    /**
     * Basis On Close
     */
    BASIS_ON_CLOSE('U'),

    /**
     * Price Volume Adjustment
     */
    PRICE_VOLUME_ADJUSTMENT('V'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_Y('Y'),

    /**
     * For Future Use
     */
    FOR_FUTURE_USE_Z('Z');

    private static final PriceIndicatorMarker[] BY_WIRE = new PriceIndicatorMarker[256];

    static {
        for (PriceIndicatorMarker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceIndicatorMarker(char wire) {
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
    public static PriceIndicatorMarker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
