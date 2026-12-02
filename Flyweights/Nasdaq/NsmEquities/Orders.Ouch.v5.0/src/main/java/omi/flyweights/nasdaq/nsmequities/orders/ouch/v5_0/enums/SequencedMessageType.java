package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * System Event Messages signal events that affect the entire NASDAQ system.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * This message acknowledges the receipt and acceptance of a valid Enter Order Message. The data fields from the Enter Order Message are echoed back in this message. Note that the accepted values may differ from the entered values for some fields.
     */
    ORDER_ACCEPTED_MESSAGE('A'),

    /**
     * This message acknowledges the receipt and acceptance of a valid Replace Order Message. The data fields from the Replace Order Message are echoed back in this message. Note that the accepted values may differ from the entered values for some fields. You will receive one and only one of these two for each replacement.
     */
    REPLACED_MESSAGE('U'),

    /**
     * A Canceled Message informs you that an order has been reduced or canceled. This could be acknowledging a Cancel Order Message, or it could be the result of the order timing out or being canceled automatically.
     */
    CANCELED_MESSAGE('C'),

    /**
     * AIQ Canceled Message
     */
    AIQ_CANCELED_MESSAGE('D'),

    /**
     * An Executed Order Message informs you that all or part of an order has been executed.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * A Broken Trade Message informs you that an execution has been broken. The trade is no longer good and will not clear. The reason for the break is given.
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * A Rejected Message may be sent in response to an Enter Order Message or Replace Order Message if the order or replace cannot be accepted at this time. The reason for the rejection is given.
     */
    REJECTED_ORDER_MESSAGE('J'),

    /**
     * A Cancel Pending Message is sent in response to a cancel request for a cross order during a pre-cross late period signifying that it cannot be canceled at this time, but any unexecuted portion of this order will automatically be canceled immediately after the cross completes.
     */
    CANCEL_PENDING_MESSAGE('P'),

    /**
     * A Cancel Reject Message is sent in response to a partial cancel request (with non-zero “intended order size”) for a cross order during a pre-cross late period signifying that it cannot be partially canceled at this time. No automatic cancel will be scheduled for this order. Clients could repeat their request for any unexecuted portion of the order after the cross completes.
     */
    CANCEL_REJECT_MESSAGE('I'),

    /**
     * A Priority Update Message is sent whenever priority of the order has been changed by the system.
     */
    ORDER_PRIORITY_UPDATE_MESSAGE('T'),

    /**
     * An Order Modified Message is sent in response to an order modify request.
     */
    ORDER_MODIFIED_MESSAGE('M'),

    /**
     * The Order Restated Message is sent to indicate that the system has modified an order as part of its order management.
     */
    ORDER_RESTATED_MESSAGE('R'),

    /**
     * The Account Query Response message in sent in response to an Account Query Request to indicate the next available UserRefNum that can be used to identify new transactions.
     */
    ACCOUNT_QUERY_RESPONSE_MESSAGE('Q'),

    /**
     * This message acknowledges the receipt of a valid Mass Cancel Request message. The data fields from the Mass Cancel Request message are echoed back in this message.
     */
    MASS_CANCEL_RESPONSE_MESSAGE('X'),

    /**
     * This message acknowledges the receipt of the Disable Order Entry Request message. The data fields from the Disable Order Entry Request message are echoed back in this message.
     */
    DISABLE_ORDER_ENTRY_RESPONSE_MESSAGE('G'),

    /**
     * This message acknowledges the receipt of the Enable Order Entry Request message. The data fields from the Enable Order Entry Request message are echoed back in this message.
     */
    ENABLE_ORDER_ENTRY_RESPONSE_MESSAGE('K');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
