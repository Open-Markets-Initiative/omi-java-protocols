package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * TradingCapacity of the contra order. This field is provided for MEMX exchange executions. This field will not be provided for executions on remote exchanges. NoPartyIDs - - RepeatingGroupDimensions 453 Y The dimensions of the Repeating Group. Parties - - Parties Group N/A N The parties associated with the quotes. 5.2.1.6 ExecutionReport_PendingCancel The ExecutionReport_PendingCancel is a response to OrderCancelRequest request indicating the request has been received by the exchange and is in the process of being handled. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 16 MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 60 Field Offset Length Type Tag Ref Num Req'd Description
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraTradingCapacity {

    /**
     * Customer
     */
    CUSTOMER((short) 1),

    /**
     * ProfessionalCustomer
     */
    PROFESSIONAL_CUSTOMER((short) 2),

    /**
     * BrokerDealer
     */
    BROKER_DEALER((short) 3),

    /**
     * BrokerDealerCustomer
     */
    BROKER_DEALER_CUSTOMER((short) 4),

    /**
     * Firm
     */
    FIRM((short) 5),

    /**
     * MarketMaker
     */
    MARKET_MAKER((short) 6),

    /**
     * AwayMarketMaker
     */
    AWAY_MARKET_MAKER((short) 7),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255),

    /**
     * ContraTradingCapacity
     */
    NO_VALUE((short) 255);

    private static final ContraTradingCapacity[] BY_WIRE = new ContraTradingCapacity[256];

    static {
        for (ContraTradingCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContraTradingCapacity(short wire) {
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
    public static ContraTradingCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
