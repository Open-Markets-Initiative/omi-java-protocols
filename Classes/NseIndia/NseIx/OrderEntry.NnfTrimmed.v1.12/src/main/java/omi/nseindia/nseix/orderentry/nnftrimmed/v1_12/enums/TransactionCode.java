package omi.nseindia.nseix.orderentry.nnftrimmed.v1_12.enums;

import java.util.Optional;

/**
 * Type of message, which also fixes its length
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE((short) 20000, "Trimmed order entry request"),

    /**
     * Trimmed order modification, quick cancellation and cancellation requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040((short) 20040, "Trimmed order modification, quick cancellation and cancellation requests"),

    /**
     * Trimmed order modification, quick cancellation and cancellation requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060((short) 20060, "Trimmed order modification, quick cancellation and cancellation requests"),

    /**
     * Trimmed order modification, quick cancellation and cancellation requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070((short) 20070, "Trimmed order modification, quick cancellation and cancellation requests"),

    /**
     * Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response
     */
    ORDER_RESPONSE_TRIMMED_MESSAGE_20012((short) 20012, "Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response"),

    /**
     * Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response
     */
    ORDER_RESPONSE_TRIMMED_MESSAGE_20042((short) 20042, "Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response"),

    /**
     * Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response
     */
    ORDER_RESPONSE_TRIMMED_MESSAGE_20072((short) 20072, "Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response"),

    /**
     * Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response
     */
    ORDER_RESPONSE_TRIMMED_MESSAGE_20073((short) 20073, "Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response"),

    /**
     * Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response
     */
    ORDER_RESPONSE_TRIMMED_MESSAGE_20074((short) 20074, "Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response"),

    /**
     * Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response
     */
    ORDER_RESPONSE_TRIMMED_MESSAGE_20075((short) 20075, "Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response"),

    /**
     * Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response
     */
    ORDER_RESPONSE_TRIMMED_MESSAGE_20231((short) 20231, "Trimmed price confirmation, order, modification and cancellation confirmations, modification and cancellation rejections and order error. Transaction Code names the response"),

    /**
     * Trimmed trade confirmation
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222, "Trimmed trade confirmation");

    private final short wire;

    private final String description;

    TransactionCode(short wire, String description) {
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
    public static Optional<TransactionCode> fromWire(short wire) {
        return switch (wire) {
            case 20000 -> Optional.of(BOARD_LOT_IN_TRIMMED_MESSAGE);
            case 20040 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040);
            case 20060 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060);
            case 20070 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070);
            case 20012 -> Optional.of(ORDER_RESPONSE_TRIMMED_MESSAGE_20012);
            case 20042 -> Optional.of(ORDER_RESPONSE_TRIMMED_MESSAGE_20042);
            case 20072 -> Optional.of(ORDER_RESPONSE_TRIMMED_MESSAGE_20072);
            case 20073 -> Optional.of(ORDER_RESPONSE_TRIMMED_MESSAGE_20073);
            case 20074 -> Optional.of(ORDER_RESPONSE_TRIMMED_MESSAGE_20074);
            case 20075 -> Optional.of(ORDER_RESPONSE_TRIMMED_MESSAGE_20075);
            case 20231 -> Optional.of(ORDER_RESPONSE_TRIMMED_MESSAGE_20231);
            case 20222 -> Optional.of(TRADE_CONFIRMATION_TRIMMED_MESSAGE);
            default -> Optional.empty();
        };
    }
}
