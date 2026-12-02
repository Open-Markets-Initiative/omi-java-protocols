package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderReplacedOptionalField {

    /**
     * Order Replaced Optional UserRefIdx Enum
     */
    USERREFIDX((short) 37),

    /**
     * Order Replaced Optional MinQtyType Enum
     */
    MINQTYTYPE((short) 3),

    /**
     * Order Replaced Optional PegType Enum
     */
    PEGTYPE((short) 2),

    /**
     * Order Replaced Optional MinQty Enum
     */
    MINQTY((short) 4),

    /**
     * Order Replaced Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Order Replaced Optional ExpireTime Enum
     */
    EXPIRETIME((short) 6),

    /**
     * Order Replaced Optional PegOffset Enum
     */
    PEGOFFSET((short) 7),

    /**
     * Order Replaced Optional TargetStrategy Enum
     */
    TARGETSTRATEGY((short) 8),

    /**
     * Order Replaced Optional OrderOrigination Enum
     */
    ORDERORIGINATION((short) 9),

    /**
     * Order Replaced Optional RoutingArrangementIndicator Enum
     */
    ROUTINGARRANGEMENTINDICATOR((short) 10),

    /**
     * Order Replaced Optional UMIRRegulationID Enum
     */
    UMIRREGULATIONID((short) 17),

    /**
     * Order Replaced Optional Anonymous Enum
     */
    ANONYMOUS((short) 16),

    /**
     * Order Replaced Optional DisplayRange Enum
     */
    DISPLAYRANGE((short) 24),

    /**
     * Order Replaced Optional CustomerAccount Enum
     */
    CUSTOMERACCOUNT((short) 25),

    /**
     * Order Replaced Optional AlgorithmID Enum
     */
    ALGORITHMID((short) 26),

    /**
     * Order Replaced Optional CustomerLEI Enum
     */
    CUSTOMERLEI((short) 27),

    /**
     * Order Replaced Optional BrokerLEI Enum
     */
    BROKERLEI((short) 28),

    /**
     * Order Replaced Optional AllowConditional Enum
     */
    ALLOWCONDITIONAL((short) 30),

    /**
     * Order Replaced Optional CXDConnect Enum
     */
    CXDCONNECT((short) 32),

    /**
     * Order Replaced Optional PureStreamConnect Enum
     */
    PURESTREAMCONNECT((short) 33),

    /**
     * Order Replaced Optional MinRate Enum
     */
    MINRATE((short) 34),

    /**
     * Order Replaced Optional MaxRate Enum
     */
    MAXRATE((short) 35),

    /**
     * Order Replaced Optional HandlInst Enum
     */
    HANDLINST((short) 43),

    /**
     * Order Replaced Optional RepriceReason Enum
     */
    REPRICEREASON((short) 44),

    /**
     * Order Replaced Optional NBBOSetter Enum
     */
    NBBOSETTER((short) 45);

    private static final OrderReplacedOptionalField[] BY_WIRE = new OrderReplacedOptionalField[256];

    static {
        for (OrderReplacedOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderReplacedOptionalField(short wire) {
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
    public static OrderReplacedOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
