package omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.enums;

import java.util.Optional;

/**
 * Type of message, which also fixes its length
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20000((short) 20000, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request"),

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20400((short) 20400, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040((short) 20040, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060((short) 20060, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070((short) 20070, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20402((short) 20402, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20404((short) 20404, "Trimmed order modification and cancellation requests and their immediate acknowledgement requests"),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20073((short) 20073, "Trimmed order, modification and cancellation confirmations"),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20074((short) 20074, "Trimmed order, modification and cancellation confirmations"),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20075((short) 20075, "Trimmed order, modification and cancellation confirmations"),

    /**
     * Trimmed trade confirmation
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222, "Trimmed trade confirmation"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20401((short) 20401, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20403((short) 20403, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20405((short) 20405, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20407((short) 20407, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20409((short) 20409, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20411((short) 20411, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20413((short) 20413, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20415((short) 20415, "Immediate acknowledgement that an order related request reached the exchange"),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20417((short) 20417, "Immediate acknowledgement that an order related request reached the exchange");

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
            case 20000 -> Optional.of(BOARD_LOT_IN_TRIMMED_MESSAGE_20000);
            case 20400 -> Optional.of(BOARD_LOT_IN_TRIMMED_MESSAGE_20400);
            case 20040 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040);
            case 20060 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060);
            case 20070 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070);
            case 20402 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20402);
            case 20404 -> Optional.of(ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20404);
            case 20073 -> Optional.of(ORDER_CONFIRMATION_TRIMMED_MESSAGE_20073);
            case 20074 -> Optional.of(ORDER_CONFIRMATION_TRIMMED_MESSAGE_20074);
            case 20075 -> Optional.of(ORDER_CONFIRMATION_TRIMMED_MESSAGE_20075);
            case 20222 -> Optional.of(TRADE_CONFIRMATION_TRIMMED_MESSAGE);
            case 20401 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20401);
            case 20403 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20403);
            case 20405 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20405);
            case 20407 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20407);
            case 20409 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20409);
            case 20411 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20411);
            case 20413 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20413);
            case 20415 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20415);
            case 20417 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20417);
            default -> Optional.empty();
        };
    }
}
