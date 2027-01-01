package omi.euronext.optiq.orderentrygateway.sbe.v5_35.enums;

import java.util.Optional;

/**
 * operationType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OperationType {

    /**
     * Declaration_of_a_trade_outside_the_book
     */
    DECLARATION_OF_A_TRADE_OUTSIDE_THE_BOOK((short) 1, "Declaration_of_a_trade_outside_the_book"),

    /**
     * Fund_order__quantity_
     */
    FUND_ORDER_QUANTITY((short) 4, "Fund_order__quantity_"),

    /**
     * Declaration_of_a_VWAP_transaction
     */
    DECLARATION_OF_A_VWAP_TRANSACTION((short) 5, "Declaration_of_a_VWAP_transaction"),

    /**
     * Fund_order__cash_amount_
     */
    FUND_ORDER_CASH_AMOUNT((short) 6, "Fund_order__cash_amount_"),

    /**
     * Declaration_of_a_trade_on_a_Secondary_listing_place
     */
    DECLARATION_OF_A_TRADE_ON_A_SECONDARY_LISTING_PLACE((short) 7, "Declaration_of_a_trade_on_a_Secondary_listing_place");

    private final short wire;

    private final String description;

    OperationType(short wire, String description) {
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
    public static Optional<OperationType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DECLARATION_OF_A_TRADE_OUTSIDE_THE_BOOK);
            case 4 -> Optional.of(FUND_ORDER_QUANTITY);
            case 5 -> Optional.of(DECLARATION_OF_A_VWAP_TRANSACTION);
            case 6 -> Optional.of(FUND_ORDER_CASH_AMOUNT);
            case 7 -> Optional.of(DECLARATION_OF_A_TRADE_ON_A_SECONDARY_LISTING_PLACE);
            default -> Optional.empty();
        };
    }
}
