package omi.flyweights.euronext.optiq.streampro.sbe.v6_71.enums;

/**
 * eMM
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EmmOptional {

    /**
     * Cash_and_Derivative_Central_Order_Book
     */
    CASH_AND_DERIVATIVE_CENTRAL_ORDER_BOOK((short) 1),

    /**
     * NAV_Trading_Facility
     */
    NAV_TRADING_FACILITY((short) 2),

    /**
     * Derivatives_Wholesales
     */
    DERIVATIVES_WHOLESALES((short) 4),

    /**
     * Cash_On_Exchange_Off_book
     */
    CASH_ON_EXCHANGE_OFF_BOOK((short) 5),

    /**
     * Euronext_off_exchange_trade_reports
     */
    EURONEXT_OFF_EXCHANGE_TRADE_REPORTS((short) 6),

    /**
     * Derivatives_On_Exchange_Off_book
     */
    DERIVATIVES_ON_EXCHANGE_OFF_BOOK((short) 7),

    /**
     * ETF_MTF_NAV_Central_Order_Book
     */
    ETF_MTF_NAV_CENTRAL_ORDER_BOOK((short) 8),

    /**
     * Listed_not_traded
     */
    LISTED_NOT_TRADED((short) 9),

    /**
     * Quote_Advertisement
     */
    QUOTE_ADVERTISEMENT((short) 14),

    /**
     * Delta_Neutral_Contingency_Leg
     */
    DELTA_NEUTRAL_CONTINGENCY_LEG((short) 15),

    /**
     * ERS
     */
    ERS((short) 17),

    /**
     * Not_Applicable
     */
    NOT_APPLICABLE((short) 99),

    /**
     * eMM
     */
    NO_VALUE((short) 255);

    private static final EmmOptional[] BY_WIRE = new EmmOptional[256];

    static {
        for (EmmOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EmmOptional(short wire) {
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
    public static EmmOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
