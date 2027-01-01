package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.enums;

/**
 * contractTradingType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContractTradingType {

    /**
     * Not_Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Traded_as_an_outright
     */
    TRADED_AS_AN_OUTRIGHT((short) 1),

    /**
     * Not_traded_but_listed_in_contract_data_Traders_may_subscribe_to
     */
    NOT_TRADED_BUT_LISTED_IN_CONTRACT_DATA_TRADERS_MAY_SUBSCRIBE_TO((short) 2),

    /**
     * Traded_as_a_simple_intercommodity_spread
     */
    TRADED_AS_A_SIMPLE_INTERCOMMODITY_SPREAD((short) 3),

    /**
     * Traded_as_an_intercommodity_spread
     */
    TRADED_AS_AN_INTERCOMMODITY_SPREAD((short) 4);

    private static final ContractTradingType[] BY_WIRE = new ContractTradingType[256];

    static {
        for (ContractTradingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContractTradingType(short wire) {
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
    public static ContractTradingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
