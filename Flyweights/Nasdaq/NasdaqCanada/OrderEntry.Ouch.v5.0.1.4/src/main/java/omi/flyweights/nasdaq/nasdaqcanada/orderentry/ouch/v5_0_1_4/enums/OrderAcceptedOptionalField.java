package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderAcceptedOptionalField {

    /**
     * Order Accepted Optional UserRefIdx Enum
     */
    USERREFIDX((short) 37),

    /**
     * Order Accepted Optional Account Enum
     */
    ACCOUNT((short) 1),

    /**
     * Order Accepted Optional PegType Enum
     */
    PEGTYPE((short) 2),

    /**
     * Order Accepted Optional MinQtyType Enum
     */
    MINQTYTYPE((short) 3),

    /**
     * Order Accepted Optional MinQty Enum
     */
    MINQTY((short) 4),

    /**
     * Order Accepted Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Order Accepted Optional ExpireTime Enum
     */
    EXPIRETIME((short) 6),

    /**
     * Order Accepted Optional PegOffset Enum
     */
    PEGOFFSET((short) 7),

    /**
     * Order Accepted Optional TargetStrategy Enum
     */
    TARGETSTRATEGY((short) 8),

    /**
     * Order Accepted Optional OrderOrigination Enum
     */
    ORDERORIGINATION((short) 9),

    /**
     * Order Accepted Optional RoutingArrangementIndicator Enum
     */
    ROUTINGARRANGEMENTINDICATOR((short) 10),

    /**
     * Order Accepted Optional BasketTrade Enum
     */
    BASKETTRADE((short) 11),

    /**
     * Order Accepted Optional ProgramTrade Enum
     */
    PROGRAMTRADE((short) 12),

    /**
     * Order Accepted Optional Jitney Enum
     */
    JITNEY((short) 14),

    /**
     * Order Accepted Optional GEFEligible Enum
     */
    GEFELIGIBLE((short) 15),

    /**
     * Order Accepted Optional Anonymous Enum
     */
    ANONYMOUS((short) 16),

    /**
     * Order Accepted Optional UMIRRegulationID Enum
     */
    UMIRREGULATIONID((short) 17),

    /**
     * Order Accepted Optional Bypass Enum
     */
    BYPASS((short) 18),

    /**
     * Order Accepted Optional TSXNCIB Enum
     */
    TSXNCIB((short) 19),

    /**
     * Order Accepted Optional NoTradeFeat Enum
     */
    NOTRADEFEAT((short) 20),

    /**
     * Order Accepted Optional NoTradeKey Enum
     */
    NOTRADEKEY((short) 21),

    /**
     * Order Accepted Optional ShortMarkingExempt Enum
     */
    SHORTMARKINGEXEMPT((short) 22),

    /**
     * Order Accepted Optional POComment Enum
     */
    POCOMMENT((short) 23),

    /**
     * Order Accepted Optional DisplayRange Enum
     */
    DISPLAYRANGE((short) 24),

    /**
     * Order Accepted Optional CustomerAccount Enum
     */
    CUSTOMERACCOUNT((short) 25),

    /**
     * Order Accepted Optional AlgorithmID Enum
     */
    ALGORITHMID((short) 26),

    /**
     * Order Accepted Optional CustomerLEI Enum
     */
    CUSTOMERLEI((short) 27),

    /**
     * Order Accepted Optional BrokerLEI Enum
     */
    BROKERLEI((short) 28),

    /**
     * Order Accepted Optional ConditionalOrder Enum
     */
    CONDITIONALORDER((short) 29),

    /**
     * Order Accepted Optional AllowConditional Enum
     */
    ALLOWCONDITIONAL((short) 30),

    /**
     * Order Accepted Optional FirmUpID Enum
     */
    FIRMUPID((short) 31),

    /**
     * Order Accepted Optional CXDConnect Enum
     */
    CXDCONNECT((short) 32),

    /**
     * Order Accepted Optional PureStreamConnect Enum
     */
    PURESTREAMCONNECT((short) 33),

    /**
     * Order Accepted Optional MinRate Enum
     */
    MINRATE((short) 34),

    /**
     * Order Accepted Optional MaxRate Enum
     */
    MAXRATE((short) 35),

    /**
     * Order Accepted Optional RoutingStrategy Enum
     */
    ROUTINGSTRATEGY((short) 39),

    /**
     * Order Accepted Optional HandlInst Enum
     */
    HANDLINST((short) 43),

    /**
     * Order Accepted Optional RepriceReason Enum
     */
    REPRICEREASON((short) 44),

    /**
     * Order Accepted Optional NBBOSetter Enum
     */
    NBBOSETTER((short) 45);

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
