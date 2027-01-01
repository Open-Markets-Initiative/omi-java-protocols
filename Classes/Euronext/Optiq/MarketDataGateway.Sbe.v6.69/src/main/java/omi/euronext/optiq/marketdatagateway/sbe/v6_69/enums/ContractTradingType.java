package omi.euronext.optiq.marketdatagateway.sbe.v6_69.enums;

import java.util.Optional;

/**
 * contractTradingType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContractTradingType {

    /**
     * Not_Applicable
     */
    NOT_APPLICABLE((short) 0, "Not_Applicable"),

    /**
     * Traded_as_an_outright
     */
    TRADED_AS_AN_OUTRIGHT((short) 1, "Traded_as_an_outright"),

    /**
     * Not_traded_but_listed_in_contract_data_Traders_may_subscribe_to
     */
    NOT_TRADED_BUT_LISTED_IN_CONTRACT_DATA_TRADERS_MAY_SUBSCRIBE_TO((short) 2, "Not_traded_but_listed_in_contract_data_Traders_may_subscribe_to"),

    /**
     * Traded_as_a_simple_intercommodity_spread
     */
    TRADED_AS_A_SIMPLE_INTERCOMMODITY_SPREAD((short) 3, "Traded_as_a_simple_intercommodity_spread"),

    /**
     * Traded_as_an_intercommodity_spread
     */
    TRADED_AS_AN_INTERCOMMODITY_SPREAD((short) 4, "Traded_as_an_intercommodity_spread");

    private final short wire;

    private final String description;

    ContractTradingType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<ContractTradingType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(TRADED_AS_AN_OUTRIGHT);
            case 2 -> Optional.of(NOT_TRADED_BUT_LISTED_IN_CONTRACT_DATA_TRADERS_MAY_SUBSCRIBE_TO);
            case 3 -> Optional.of(TRADED_AS_A_SIMPLE_INTERCOMMODITY_SPREAD);
            case 4 -> Optional.of(TRADED_AS_AN_INTERCOMMODITY_SPREAD);
            default -> Optional.empty();
        };
    }
}
