package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_28.enums;

/**
 * operationType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OperationType {

    /**
     * Declaration_of_a_trade_outside_the_book
     */
    DECLARATIONOFATRADEOUTSIDETHEBOOK((short) 1),

    /**
     * Fund_order__quantity_
     */
    FUNDORDERQUANTITY((short) 4),

    /**
     * Declaration_of_a_VWAP_transaction
     */
    DECLARATIONOFA_VWA_PTRANSACTION((short) 5),

    /**
     * Fund_order__cash_amount_
     */
    FUNDORDERCASHAMOUNT((short) 6),

    /**
     * Declaration_of_a_trade_on_a_Secondary_listing_place
     */
    DECLARATIONOFATRADEONA_SECONDARYLISTINGPLACE((short) 7);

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
