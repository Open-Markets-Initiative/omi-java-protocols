package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderAcceptedOptionalField {

    /**
     * Order Accepted Optional Firm Enum
     */
    FIRM((short) 2),

    /**
     * Order Accepted Optional MinQty Enum
     */
    MINQTY((short) 3),

    /**
     * Order Accepted Optional CustomerType Enum
     */
    CUSTOMERTYPE((short) 4),

    /**
     * Order Accepted Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Order Accepted Optional PriceType Enum
     */
    PRICETYPE((short) 6),

    /**
     * Order Accepted Optional PegOffset Enum
     */
    PEGOFFSET((short) 7),

    /**
     * Order Accepted Optional DiscretionPrice Enum
     */
    DISCRETIONPRICE((short) 9),

    /**
     * Order Accepted Optional DiscretionPriceType Enum
     */
    DISCRETIONPRICETYPE((short) 10),

    /**
     * Order Accepted Optional DiscretionPegOffset Enum
     */
    DISCRETIONPEGOFFSET((short) 11),

    /**
     * Order Accepted Optional PostOnly Enum
     */
    POSTONLY((short) 12),

    /**
     * Order Accepted Optional RandomReserves Enum
     */
    RANDOMRESERVES((short) 13),

    /**
     * Order Accepted Optional Route Enum
     */
    ROUTE((short) 14),

    /**
     * Order Accepted Optional ExpireTime Enum
     */
    EXPIRETIME((short) 15),

    /**
     * Order Accepted Optional TradeNow Enum
     */
    TRADENOW((short) 16),

    /**
     * Order Accepted Optional HandleInst Enum
     */
    HANDLEINST((short) 17),

    /**
     * Order Accepted Optional BBO Weight Indicator Enum
     */
    BBO_WEIGHT_INDICATOR((short) 18),

    /**
     * Order Accepted Optional Group ID Enum
     */
    GROUP_ID((short) 24),

    /**
     * Order Accepted Optional Shares Located Enum
     */
    SHARES_LOCATED((short) 25),

    /**
     * Order Accepted Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28),

    /**
     * Order Accepted Optional AIQ Strategy Enum
     */
    AIQ_STRATEGY((short) 29),

    /**
     * Order Accepted Optional AIQ Group ID Enum
     */
    AIQ_GROUP_ID((short) 30);

    private static final OrderAcceptedOptionalField[] BY_WIRE = new OrderAcceptedOptionalField[256];

    static {
        for (OrderAcceptedOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderAcceptedOptionalField(short wire) {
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
    public static OrderAcceptedOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
