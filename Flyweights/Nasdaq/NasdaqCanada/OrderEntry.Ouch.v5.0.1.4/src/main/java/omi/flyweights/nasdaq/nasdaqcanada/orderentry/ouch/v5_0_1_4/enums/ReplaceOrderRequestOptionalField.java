package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReplaceOrderRequestOptionalField {

    /**
     * Replace Order Request Optional UserRefIdx Enum
     */
    USERREFIDX((short) 37),

    /**
     * Replace Order Request Optional MinQtyType Enum
     */
    MINQTYTYPE((short) 3),

    /**
     * Replace Order Request Optional PegType Enum
     */
    PEGTYPE((short) 2),

    /**
     * Replace Order Request Optional MinQty Enum
     */
    MINQTY((short) 4),

    /**
     * Replace Order Request Optional MaxFloor Enum
     */
    MAXFLOOR((short) 5),

    /**
     * Replace Order Request Optional ExpireTime Enum
     */
    EXPIRETIME((short) 6),

    /**
     * Replace Order Request Optional PegOffset Enum
     */
    PEGOFFSET((short) 7),

    /**
     * Replace Order Request Optional TargetStrategy Enum
     */
    TARGETSTRATEGY((short) 8),

    /**
     * Replace Order Request Optional OrderOrigination Enum
     */
    ORDERORIGINATION((short) 9),

    /**
     * Replace Order Request Optional RoutingArrangementIndicator Enum
     */
    ROUTINGARRANGEMENTINDICATOR((short) 10),

    /**
     * Replace Order Request Optional UMIRRegulationID Enum
     */
    UMIRREGULATIONID((short) 17),

    /**
     * Replace Order Request Optional Anonymous Enum
     */
    ANONYMOUS((short) 16),

    /**
     * Replace Order Request Optional DisplayRange Enum
     */
    DISPLAYRANGE((short) 24),

    /**
     * Replace Order Request Optional CustomerAccount Enum
     */
    CUSTOMERACCOUNT((short) 25),

    /**
     * Replace Order Request Optional AlgorithmID Enum
     */
    ALGORITHMID((short) 26),

    /**
     * Replace Order Request Optional CustomerLEI Enum
     */
    CUSTOMERLEI((short) 27),

    /**
     * Replace Order Request Optional BrokerLEI Enum
     */
    BROKERLEI((short) 28),

    /**
     * Replace Order Request Optional AllowConditional Enum
     */
    ALLOWCONDITIONAL((short) 30),

    /**
     * Replace Order Request Optional CXDConnect Enum
     */
    CXDCONNECT((short) 32),

    /**
     * Replace Order Request Optional PureStreamConnect Enum
     */
    PURESTREAMCONNECT((short) 33),

    /**
     * Replace Order Request Optional MinRate Enum
     */
    MINRATE((short) 34),

    /**
     * Replace Order Request Optional MaxRate Enum
     */
    MAXRATE((short) 35),

    /**
     * Replace Order Request Optional HandlInst Enum
     */
    HANDLINST((short) 43);

    private static final ReplaceOrderRequestOptionalField[] BY_WIRE = new ReplaceOrderRequestOptionalField[256];

    static {
        for (ReplaceOrderRequestOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ReplaceOrderRequestOptionalField(short wire) {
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
    public static ReplaceOrderRequestOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
