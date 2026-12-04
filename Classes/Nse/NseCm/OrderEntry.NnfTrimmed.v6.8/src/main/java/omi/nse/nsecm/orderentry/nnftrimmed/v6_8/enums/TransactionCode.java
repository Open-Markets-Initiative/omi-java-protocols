package omi.nse.nsecm.orderentry.nnftrimmed.v6_8.enums;

import java.util.Optional;

/**
 * The transaction code is ORDER_MOD_IN_TR (20040), TRIMMED_ORDER_MOD_ACK_IN (20402), ORDER_CANCEL_IN_TR (20070) or TRIMMED_ORDER_CANCEL_ACK_IN (20404)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400
     */
    ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20000((short) 20000, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400"),

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400
     */
    ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20400((short) 20400, "Trimmed order entry request, and the same structure sent as an immediate acknowledgement request. Chapter 4 directs an order of book type 1, 11 or 12 to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000 or 20400"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20040((short) 20040, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20070((short) 20070, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20402((short) 20402, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20404((short) 20404, "Trimmed order modification and cancellation request, and the same structure sent as an immediate acknowledgement request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20012((short) 20012, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20042((short) 20042, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20072((short) 20072, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20073((short) 20073, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20074((short) 20074, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20075((short) 20075, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20231((short) 20231, "Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error"),

    /**
     * Trimmed trade confirmation, sent when an order of a trimmed book type trades
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222, "Trimmed trade confirmation, sent when an order of a trimmed book type trades"),

    /**
     * Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20401((short) 20401, "Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server"),

    /**
     * Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20403((short) 20403, "Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server"),

    /**
     * Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20405((short) 20405, "Immediate acknowledgement of a trimmed order entry, modification or cancellation request, answered on the separate port of the gateway router server");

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
            case 20000 -> Optional.of(ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20000);
            case 20400 -> Optional.of(ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE_20400);
            case 20040 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20040);
            case 20070 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20070);
            case 20402 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20402);
            case 20404 -> Optional.of(ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20404);
            case 20012 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20012);
            case 20042 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20042);
            case 20072 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20072);
            case 20073 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20073);
            case 20074 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20074);
            case 20075 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20075);
            case 20231 -> Optional.of(ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20231);
            case 20222 -> Optional.of(TRADE_CONFIRMATION_TRIMMED_MESSAGE);
            case 20401 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20401);
            case 20403 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20403);
            case 20405 -> Optional.of(QUICK_ACKNOWLEDGEMENT_MESSAGE_20405);
            default -> Optional.empty();
        };
    }
}
