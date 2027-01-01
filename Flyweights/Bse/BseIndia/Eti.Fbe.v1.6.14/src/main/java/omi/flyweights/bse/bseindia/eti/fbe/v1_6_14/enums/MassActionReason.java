package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the MassActionReason values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionReason {

    /**
     * No Special Reason
     */
    NO_SPECIAL_REASON((short) 0),

    /**
     * Stop Trading
     */
    STOP_TRADING((short) 1),

    /**
     * Emergency
     */
    EMERGENCY((short) 2),

    /**
     * Market Maker Parameters
     */
    MARKET_MAKER_PROTECTION((short) 3),

    /**
     * Stop Button Activated
     */
    STOP_BUTTON_ACTIVATED((short) 4),

    /**
     * Business Unit Suspended
     */
    BUSSINESS_UNIT_SUSPENDED((short) 5),

    /**
     * Session Loss
     */
    SESSION_LOSS((short) 6),

    /**
     * RRM: Collateral
     */
    COLLATERAL_RRM((short) 7),

    /**
     * Price Band Shrink
     */
    PRICE_BAND_SHRINK((short) 8),

    /**
     * Orders Worse Than Close Price
     */
    ORDERS_WORSE_THAN_CLOSE_PRICE((short) 9),

    /**
     * Product State Halt
     */
    PRODUCT_STATE_HALT((short) 105),

    /**
     * Product State Holiday
     */
    PRODUCT_STATE_HOLIDAY((short) 106),

    /**
     * Instrument Suspended
     */
    INSTRUMENT_SUSPENDED((short) 107),

    /**
     * Complex Instrument Deletion
     */
    COMPLEX_INSTRUMENT_DELETION((short) 109),

    /**
     * Volatility Interruption
     */
    VOLATILITY_INTERRUPTION((short) 110),

    /**
     * Product Temporarily Not Tradable
     */
    PRODUCT_TEMPORARILY_NOT_TRADABLE((short) 111),

    /**
     * Product State Closing
     */
    PRODUCT_STATE_CLOSING((short) 114),

    /**
     * Product State EOD
     */
    PRODUCT_STATE_EOD((short) 115),

    /**
     * RRM : Regulatory
     */
    COOLING_OFF((short) 116),

    /**
     * RRM : MWPL
     */
    MWPL_RRM((short) 117),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MassActionReason[] BY_WIRE = new MassActionReason[256];

    static {
        for (MassActionReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionReason(short wire) {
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
    public static MassActionReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
