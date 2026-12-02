package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * System Event Messages signal events that affect the entire Nasdaq Canada system.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * This message acknowledges the receipt and acceptance of a valid Enter Order Message. The data fields from the Enter Order Message are echoed back in this message. When the Order State is Order Dead (D) the order was accepted and automatically canceled and no additional messages will be received for it.
     */
    ORDER_ACCEPTED_MESSAGE('A'),

    /**
     * This message acknowledges the receipt and acceptance of a valid Replace Order Message. The data fields from the Replace Order Message are echoed back in this message. The OrderQty indicates how many shares were left exposed when the replacement completed.
     */
    ORDER_REPLACED_MESSAGE('U'),

    /**
     * A Canceled Message informs you that an order has been reduced or canceled. This could be acknowledging a Cancel Order Message, or it could be the result of the order timing out or being canceled automatically.
     */
    ORDER_CANCELED_MESSAGE('C'),

    /**
     * STP Canceled Message
     */
    STP_CANCELED_MESSAGE('D'),

    /**
     * An Executed Order Message informs you that all or part of an order has been executed.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * A Corrected Trade Message informs you that an execution has been corrected. The corrected trade details are provided in the message. You will always get an Executed Order Message prior to getting a Corrected Trade Message for a given execution. If no Optional Appendage fields are present, the Appendage Length will be set to 0.
     */
    CORRECTED_TRADE_MESSAGE('B'),

    /**
     * Rejected Order Message
     */
    REJECTED_ORDER_MESSAGE('J'),

    /**
     * Cancel Reject Message
     */
    CANCEL_REJECT_MESSAGE('I'),

    /**
     * The Order Restated Message is sent to indicate that the system has modified an order as part of its order management.
     */
    ORDER_RESTATED_MESSAGE('R'),

    /**
     * The Account Query Response message is sent in response to an Account Query Request to indicate the next available UserRefNum that can be used to identify new transactions. It only carries the Appendage Length and Optional Appendage fields if the Appendage Length was specified on the inbound message.
     */
    ACCOUNT_QUERY_RESPONSE_MESSAGE('Q');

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
