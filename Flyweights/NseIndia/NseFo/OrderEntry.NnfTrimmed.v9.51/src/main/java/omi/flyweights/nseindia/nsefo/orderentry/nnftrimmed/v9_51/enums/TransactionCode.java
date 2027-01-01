package omi.flyweights.nseindia.nsefo.orderentry.nnftrimmed.v9_51.enums;

/**
 * Type of message, which also fixes its length
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20000((short) 20000),

    /**
     * Trimmed order entry request, and the same structure sent as an immediate acknowledgement request
     */
    BOARD_LOT_IN_TRIMMED_MESSAGE_20400((short) 20400),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20040((short) 20040),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20060((short) 20060),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20070((short) 20070),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20402((short) 20402),

    /**
     * Trimmed order modification and cancellation requests and their immediate acknowledgement requests
     */
    ORDER_MODIFY_CANCEL_TRIMMED_MESSAGE_20404((short) 20404),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20073((short) 20073),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20074((short) 20074),

    /**
     * Trimmed order, modification and cancellation confirmations
     */
    ORDER_CONFIRMATION_TRIMMED_MESSAGE_20075((short) 20075),

    /**
     * Trimmed trade confirmation
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20401((short) 20401),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20403((short) 20403),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20405((short) 20405),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20407((short) 20407),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20409((short) 20409),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20411((short) 20411),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20413((short) 20413),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20415((short) 20415),

    /**
     * Immediate acknowledgement that an order related request reached the exchange
     */
    QUICK_ACKNOWLEDGEMENT_MESSAGE_20417((short) 20417);

    private static final TransactionCode[] VALUES = values();

    private final short wire;

    TransactionCode(short wire) {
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
    public static TransactionCode get(short wire) {
        for (TransactionCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
