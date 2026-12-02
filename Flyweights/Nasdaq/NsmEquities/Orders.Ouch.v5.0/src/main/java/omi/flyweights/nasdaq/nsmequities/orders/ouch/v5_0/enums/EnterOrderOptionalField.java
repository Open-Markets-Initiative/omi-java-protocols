package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EnterOrderOptionalField {

    /**
     * Enter Order Optional Firm Enum
     */
    FIRM((short) 2),

    /**
     * Enter Order Optional MinQty Enum
     */
    MINQTY((short) 3),

    /**
     * Enter Order Optional CustomerType Enum
     */
    CUSTOMERTYPE((short) 4),

    /**
     * Enter Order Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Enter Order Optional PriceType Enum
     */
    PRICETYPE((short) 6),

    /**
     * Enter Order Optional PegOffset Enum
     */
    PEGOFFSET((short) 7),

    /**
     * Enter Order Optional DiscretionPrice Enum
     */
    DISCRETIONPRICE((short) 9),

    /**
     * Enter Order Optional DiscretionPriceType Enum
     */
    DISCRETIONPRICETYPE((short) 10),

    /**
     * Enter Order Optional DiscretionPegOffset Enum
     */
    DISCRETIONPEGOFFSET((short) 11),

    /**
     * Enter Order Optional PostOnly Enum
     */
    POSTONLY((short) 12),

    /**
     * Enter Order Optional RandomReserves Enum
     */
    RANDOMRESERVES((short) 13),

    /**
     * Enter Order Optional ExpireTime Enum
     */
    EXPIRETIME((short) 15),

    /**
     * Enter Order Optional TradeNow Enum
     */
    TRADENOW((short) 16),

    /**
     * Enter Order Optional HandleInst Enum
     */
    HANDLEINST((short) 17),

    /**
     * Enter Order Optional Group ID Enum
     */
    GROUP_ID((short) 24),

    /**
     * Enter Order Optional Shares Located Enum
     */
    SHARES_LOCATED((short) 25),

    /**
     * Enter Order Optional Locate Broker Enum
     */
    LOCATE_BROKER((short) 26),

    /**
     * Enter Order Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28),

    /**
     * Enter Order Optional AIQ Strategy Enum
     */
    AIQ_STRATEGY((short) 29),

    /**
     * Enter Order Optional AIQ Group ID Enum
     */
    AIQ_GROUP_ID((short) 30);

    private static final EnterOrderOptionalField[] BY_WIRE = new EnterOrderOptionalField[256];

    static {
        for (EnterOrderOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EnterOrderOptionalField(short wire) {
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
    public static EnterOrderOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
