package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_23.enums;

/**
 * operationType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OperationType {

    /**
     * Declaration_of_a_trade_outside_the_book
     */
    DECLARATION_OF_A_TRADE_OUTSIDE_THE_BOOK((short) 1),

    /**
     * Fund_order__quantity_
     */
    FUND_ORDER_QUANTITY((short) 4),

    /**
     * Declaration_of_a_VWAP_transaction
     */
    DECLARATION_OF_A_VWAP_TRANSACTION((short) 5),

    /**
     * Fund_order__cash_amount_
     */
    FUND_ORDER_CASH_AMOUNT((short) 6),

    /**
     * Declaration_of_a_trade_on_a_Secondary_listing_place
     */
    DECLARATION_OF_A_TRADE_ON_A_SECONDARY_LISTING_PLACE((short) 7);

    private static final OperationType[] BY_WIRE = new OperationType[256];

    static {
        for (OperationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OperationType(short wire) {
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
    public static OperationType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
