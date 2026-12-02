package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EnterOrderOptionalField {

    /**
     * Enter Order Optional UserRefIdx Enum
     */
    USERREFIDX((short) 37),

    /**
     * Enter Order Optional Account Enum
     */
    ACCOUNT((short) 1),

    /**
     * Enter Order Optional PegType Enum
     */
    PEGTYPE((short) 2),

    /**
     * Enter Order Optional MinQtyType Enum
     */
    MINQTYTYPE((short) 3),

    /**
     * Enter Order Optional MinQty Enum
     */
    MINQTY((short) 4),

    /**
     * Enter Order Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Enter Order Optional ExpireTime Enum
     */
    EXPIRETIME((short) 6),

    /**
     * Enter Order Optional PegOffset Enum
     */
    PEGOFFSET((short) 7),

    /**
     * Enter Order Optional TargetStrategy Enum
     */
    TARGETSTRATEGY((short) 8),

    /**
     * Enter Order Optional OrderOrigination Enum
     */
    ORDERORIGINATION((short) 9),

    /**
     * Enter Order Optional RoutingArrangementIndicator Enum
     */
    ROUTINGARRANGEMENTINDICATOR((short) 10),

    /**
     * Enter Order Optional BasketTrade Enum
     */
    BASKETTRADE((short) 11),

    /**
     * Enter Order Optional ProgramTrade Enum
     */
    PROGRAMTRADE((short) 12),

    /**
     * Enter Order Optional Jitney Enum
     */
    JITNEY((short) 14),

    /**
     * Enter Order Optional GEFEligible Enum
     */
    GEFELIGIBLE((short) 15),

    /**
     * Enter Order Optional Anonymous Enum
     */
    ANONYMOUS((short) 16),

    /**
     * Enter Order Optional UMIRRegulationID Enum
     */
    UMIRREGULATIONID((short) 17),

    /**
     * Enter Order Optional Bypass Enum
     */
    BYPASS((short) 18),

    /**
     * Enter Order Optional TSXNCIB Enum
     */
    TSXNCIB((short) 19),

    /**
     * Enter Order Optional NoTradeFeat Enum
     */
    NOTRADEFEAT((short) 20),

    /**
     * Enter Order Optional NoTradeKey Enum
     */
    NOTRADEKEY((short) 21),

    /**
     * Enter Order Optional ShortMarkingExempt Enum
     */
    SHORTMARKINGEXEMPT((short) 22),

    /**
     * Enter Order Optional POComment Enum
     */
    POCOMMENT((short) 23),

    /**
     * Enter Order Optional DisplayRange Enum
     */
    DISPLAYRANGE((short) 24),

    /**
     * Enter Order Optional CustomerAccount Enum
     */
    CUSTOMERACCOUNT((short) 25),

    /**
     * Enter Order Optional AlgorithmID Enum
     */
    ALGORITHMID((short) 26),

    /**
     * Enter Order Optional CustomerLEI Enum
     */
    CUSTOMERLEI((short) 27),

    /**
     * Enter Order Optional BrokerLEI Enum
     */
    BROKERLEI((short) 28),

    /**
     * Enter Order Optional ConditionalOrder Enum
     */
    CONDITIONALORDER((short) 29),

    /**
     * Enter Order Optional AllowConditional Enum
     */
    ALLOWCONDITIONAL((short) 30),

    /**
     * Enter Order Optional FirmUpID Enum
     */
    FIRMUPID((short) 31),

    /**
     * Enter Order Optional CXDConnect Enum
     */
    CXDCONNECT((short) 32),

    /**
     * Enter Order Optional PureStreamConnect Enum
     */
    PURESTREAMCONNECT((short) 33),

    /**
     * Enter Order Optional MinRate Enum
     */
    MINRATE((short) 34),

    /**
     * Enter Order Optional MaxRate Enum
     */
    MAXRATE((short) 35),

    /**
     * Enter Order Optional RoutingStrategy Enum
     */
    ROUTINGSTRATEGY((short) 39),

    /**
     * Enter Order Optional HandlInst Enum
     */
    HANDLINST((short) 43);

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
