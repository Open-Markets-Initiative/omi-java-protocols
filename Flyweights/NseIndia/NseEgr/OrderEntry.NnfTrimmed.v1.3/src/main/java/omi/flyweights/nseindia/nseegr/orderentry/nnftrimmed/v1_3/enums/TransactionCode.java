package omi.flyweights.nseindia.nseegr.orderentry.nnftrimmed.v1_3.enums;

/**
 * Type of message, which also fixes its length
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Trimmed order entry request. Chapter 4 directs a Regular Lot order (book type 1) to this structure rather than to the interactive MS_OE_REQUEST, under transaction code 20000. Also the format for close out order entry
     */
    ORDER_ENTRY_REQUEST_TRIMMED_MESSAGE((short) 20000),

    /**
     * Trimmed order modification and cancellation request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20040((short) 20040),

    /**
     * Trimmed order modification and cancellation request. The body text names it MS_OM_REQUEST_TR where the appendix table names it ORDER_OM_REQUEST_TR
     */
    ORDER_MODIFY_CANCEL_REQUEST_TRIMMED_MESSAGE_20070((short) 20070),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20012((short) 20012),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20042((short) 20042),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20072((short) 20072),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20073((short) 20073),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20074((short) 20074),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20075((short) 20075),

    /**
     * Trimmed response to an order entry, modification or cancellation: a confirmation, a rejection, a price confirmation or an order error
     */
    ORDER_MODIFY_CANCEL_RESPONSE_TRIMMED_MESSAGE_20231((short) 20231),

    /**
     * Trimmed trade confirmation, sent when an order of a trimmed book type trades
     */
    TRADE_CONFIRMATION_TRIMMED_MESSAGE((short) 20222);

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
