package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

import java.util.Optional;

/**
 * Acknowledgement event type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckType {

    /**
     * New Interest acknowledgement
     */
    NEW_INTEREST((short) 1, "New Interest acknowledgement"),

    /**
     * Order priority update with new OrderID
     */
    ORDER_PRIORITY_UPDATE_NEW_ORDER_ID((short) 2, "Order priority update with new OrderID"),

    /**
     * Order priority update with same OrderID
     */
    ORDER_PRIORITY_UPDATE_SAME_ORDER_ID((short) 3, "Order priority update with same OrderID"),

    /**
     * Bulk cancel acknowledgement
     */
    BULK_CANCEL_ACK((short) 4, "Bulk cancel acknowledgement"),

    /**
     * Cancel request is pending
     */
    PENDING_CANCEL((short) 5, "Cancel request is pending"),

    /**
     * Cancel/Replace request is pending
     */
    PENDING_REPLACE((short) 6, "Cancel/Replace request is pending"),

    /**
     * Modify request is pending
     */
    PENDING_MODIFY((short) 7, "Modify request is pending"),

    /**
     * Order successfully replaced
     */
    REPLACED((short) 8, "Order successfully replaced"),

    /**
     * Order successfully modified
     */
    MODIFIED((short) 9, "Order successfully modified"),

    /**
     * Order canceled
     */
    CANCELED((short) 11, "Order canceled"),

    /**
     * Order done for day
     */
    DONE_FOR_DAY((short) 12, "Order done for day"),

    /**
     * GTC renewal or restatement
     */
    GTC_RENEWAL_OR_RESTATEMENT((short) 17, "GTC renewal or restatement"),

    /**
     * individual Market Maker quote Reject
     */
    INDIVIDUAL_MARKET_MAKER_QUOTE_REJECT((short) 18, "individual Market Maker quote Reject");

    private final short wire;

    private final String description;

    AckType(short wire, String description) {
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
    public static Optional<AckType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NEW_INTEREST);
            case 2 -> Optional.of(ORDER_PRIORITY_UPDATE_NEW_ORDER_ID);
            case 3 -> Optional.of(ORDER_PRIORITY_UPDATE_SAME_ORDER_ID);
            case 4 -> Optional.of(BULK_CANCEL_ACK);
            case 5 -> Optional.of(PENDING_CANCEL);
            case 6 -> Optional.of(PENDING_REPLACE);
            case 7 -> Optional.of(PENDING_MODIFY);
            case 8 -> Optional.of(REPLACED);
            case 9 -> Optional.of(MODIFIED);
            case 11 -> Optional.of(CANCELED);
            case 12 -> Optional.of(DONE_FOR_DAY);
            case 17 -> Optional.of(GTC_RENEWAL_OR_RESTATEMENT);
            case 18 -> Optional.of(INDIVIDUAL_MARKET_MAKER_QUOTE_REJECT);
            default -> Optional.empty();
        };
    }
}
