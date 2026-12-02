package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReplaceOrderOptionalField {

    /**
     * Replace Order Optional MinQty Enum
     */
    MINQTY((short) 3),

    /**
     * Replace Order Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Replace Order Optional PriceType Enum
     */
    PRICETYPE((short) 6),

    /**
     * Replace Order Optional PostOnly Enum
     */
    POSTONLY((short) 12),

    /**
     * Replace Order Optional ExpireTime Enum
     */
    EXPIRETIME((short) 15),

    /**
     * Replace Order Optional TradeNow Enum
     */
    TRADENOW((short) 16),

    /**
     * Replace Order Optional HandleInst Enum
     */
    HANDLEINST((short) 17),

    /**
     * Replace Order Optional RandomReserves Enum
     */
    RANDOMRESERVES((short) 13),

    /**
     * Replace Order Optional PegOffset Enum
     */
    PEGOFFSET((short) 7),

    /**
     * Replace Order Optional DiscretionPrice Enum
     */
    DISCRETIONPRICE((short) 9),

    /**
     * Replace Order Optional DiscretionPriceType Enum
     */
    DISCRETIONPRICETYPE((short) 10),

    /**
     * Replace Order Optional DiscretionPegOffset Enum
     */
    DISCRETIONPEGOFFSET((short) 11),

    /**
     * Replace Order Optional Shares Located Enum
     */
    SHARES_LOCATED((short) 25),

    /**
     * Replace Order Optional Locate Broker Enum
     */
    LOCATE_BROKER((short) 26),

    /**
     * Replace Order Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28),

    /**
     * Replace Order Optional Side Enum
     */
    SIDE((short) 27),

    /**
     * Replace Order Optional AIQ Strategy Enum
     */
    AIQ_STRATEGY((short) 29),

    /**
     * Replace Order Optional AIQ Group ID Enum
     */
    AIQ_GROUP_ID((short) 30);

    private static final ReplaceOrderOptionalField[] BY_WIRE = new ReplaceOrderOptionalField[256];

    static {
        for (ReplaceOrderOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReplaceOrderOptionalField(short wire) {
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
    public static ReplaceOrderOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
