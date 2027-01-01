package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_35.enums;

/**
 * counterpartyReasonType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CounterpartyReasonType {

    /**
     * Internal_Matching_Service
     */
    INTERNAL_MATCHING_SERVICE((short) 1),

    /**
     * Internal_Clearing_Service
     */
    INTERNAL_CLEARING_SERVICE((short) 2),

    /**
     * Primary_Market_Model_and_not_broadcast_to_the_Clearing_House
     */
    PRIMARY_MARKET_MODEL_AND_NOT_BROADCAST_TO_THE_CLEARING_HOUSE((short) 3),

    /**
     * Public_Auctions_Market_VPU
     */
    PUBLIC_AUCTIONS_MARKET_VPU((short) 4),

    /**
     * Non_clearable_instrument
     */
    NON_CLEARABLE_INSTRUMENT((short) 5),

    /**
     * Firm_ID_Publication_RFQ
     */
    FIRM_ID_PUBLICATION_RFQ((short) 6),

    /**
     * Bilateral_Settlement_
     */
    BILATERAL_SETTLEMENT((short) 7),

    /**
     * counterpartyReasonType
     */
    NO_VALUE((short) 255);

    private static final CounterpartyReasonType[] BY_WIRE = new CounterpartyReasonType[256];

    static {
        for (CounterpartyReasonType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CounterpartyReasonType(short wire) {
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
    public static CounterpartyReasonType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
