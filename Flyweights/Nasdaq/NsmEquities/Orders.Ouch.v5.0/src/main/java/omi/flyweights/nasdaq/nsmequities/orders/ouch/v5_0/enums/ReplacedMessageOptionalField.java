package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReplacedMessageOptionalField {

    /**
     * Replaced Message Optional Firm Enum
     */
    FIRM((short) 2),

    /**
     * Replaced Message Optional MinQty Enum
     */
    MINQTY((short) 3),

    /**
     * Replaced Message Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Replaced Message Optional PriceType Enum
     */
    PRICETYPE((short) 6),

    /**
     * Replaced Message Optional PostOnly Enum
     */
    POSTONLY((short) 12),

    /**
     * Replaced Message Optional ExpireTime Enum
     */
    EXPIRETIME((short) 15),

    /**
     * Replaced Message Optional TradeNow Enum
     */
    TRADENOW((short) 16),

    /**
     * Replaced Message Optional HandleInst Enum
     */
    HANDLEINST((short) 17),

    /**
     * Replaced Message Optional BBO Weight Indicator Enum
     */
    BBO_WEIGHT_INDICATOR((short) 18),

    /**
     * Replaced Message Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28),

    /**
     * Replaced Message Optional AIQ Strategy Enum
     */
    AIQ_STRATEGY((short) 29),

    /**
     * Replaced Message Optional AIQ Group ID Enum
     */
    AIQ_GROUP_ID((short) 30);

    private static final ReplacedMessageOptionalField[] BY_WIRE = new ReplacedMessageOptionalField[256];

    static {
        for (ReplacedMessageOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReplacedMessageOptionalField(short wire) {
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
    public static ReplacedMessageOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
