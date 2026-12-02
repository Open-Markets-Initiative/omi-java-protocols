package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Long form of the New Order request provides full flexibility of configuring order attributes: simple and multi-leg instruments (up to 10 legs), clearing overrides, preferenced, AON/FOK, reserve and attributable orders, one-sided auction initiation (Block, Exposure and Flex auctions), auction responses and Do Not Trade Through orders. Acknowledged by Order Accepted (Long Form).
     */
    NEW_ORDER_LONG_FORM_MESSAGE('A'),

    /**
     * Short format of the New Order request is a compact message (50 bytes) with limited flexibility: simple and multi-leg instruments, quantity up to 65535, auction responses, default clearing configuration for the Firm. Acknowledged by Order Accepted (Short Form).
     */
    NEW_ORDER_SHORT_FORM_MESSAGE('B'),

    /**
     * Replace Order message is used to modify an existing order for both simple and complex instruments. It can also be used to alter price of the contra side of Cross Orders. The order to be replaced is identified by OrigClOrdId.
     */
    REPLACE_ORDER_MESSAGE('R'),

    /**
     * Cancel Order by Client ID. Deletes a single simple order, a single complex order, or a Cross Order (terminating an ongoing auction). The order to be deleted is identified by the ClOrdId field.
     */
    CANCEL_ORDER_MESSAGE('C'),

    /**
     * This message is used to mass-delete multiple open orders based on the specified Scope. The sequence of Order Canceled messages is terminated with a single Mass Cancel Response.
     */
    MASS_CANCEL_MESSAGE('U'),

    /**
     * Cross Order message allows specifying two opposite sides to trade against each other. The primary side of the order is exposed in an auction if CrossType is set to A (Auction). Other cross types (QCC and CCC) trade the two sides without market exposure. The Primary Side and Contra Side blocks of the document are carried as Primary and Contra prefixed fields.
     */
    NEW_CROSS_ORDER_MESSAGE('X'),

    /**
     * This is a variable length message where length is controlled by the number of legs in the instrument. Results in Add Complex Instrument Response and Complex Instrument Directory messages, or a Reject.
     */
    ADD_COMPLEX_INSTRUMENT_MESSAGE('S'),

    /**
     * The Modify Trade request is used to change clearing information on an existing trade as well as split a trade into multiple components with different clearing assignments. The trade to be changed is identified by the MatchId field. Acknowledged by Modify Trade Response.
     */
    MODIFY_TRADE_MESSAGE('M'),

    /**
     * The Member Kill Switch Request is used to block ability to enter new orders, alter existing orders, delete orders, and create complex instruments. Scope of the Kill Switch Request is one firm per request. Answered by Member Kill Switch Notification or Reject.
     */
    MEMBER_KILL_SWITCH_REQUEST_MESSAGE('K'),

    /**
     * Subscription Request message allows client to modify the set of optional notification types it receives on the OTTO connection for the current session. Supported on PHLX, ISE, GEMX and MRX. Answered by Subscription Response or Reject.
     */
    SUBSCRIPTION_REQUEST_MESSAGE('F');

    private static final UnsequencedMessageType[] BY_WIRE = new UnsequencedMessageType[256];

    static {
        for (UnsequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsequencedMessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static UnsequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
