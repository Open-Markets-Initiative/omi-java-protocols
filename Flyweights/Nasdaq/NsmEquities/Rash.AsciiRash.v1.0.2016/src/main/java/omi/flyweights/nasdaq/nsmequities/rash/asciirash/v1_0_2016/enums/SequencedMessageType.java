package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_0_2016.enums;

/**
 * Code identifying the RASH outbound message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * System Event Messages signal events that affect the entire system.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * An Accepted Order Message acknowledges the receipt of a valid Enter Order Message. The data fields from the Enter Order Message are echoed back; the accepted values may differ from the entered values for some fields.
     */
    ACCEPTED_ORDER_MESSAGE('A'),

    /**
     * Similar to the regular Accepted Order Message, with the additional information provided upon order entry using the Enter Order Message with Cross Functionality.
     */
    ACCEPTED_ORDER_MESSAGE_WITH_CROSS_FUNCTIONALITY('R'),

    /**
     * A Canceled Order Message informs you that an order has been reduced or canceled. Canceled shares reflect the number of shares that are out.
     */
    CANCELED_ORDER_MESSAGE('C'),

    /**
     * A Rejected Order Message may be sent in response to an Enter Order Message if the order cannot be accepted at this time. The Token of a rejected order cannot be re-used.
     */
    REJECTED_ORDER_MESSAGE('J'),

    /**
     * An Executed Order Message informs you that all or part of an order has been executed.
     */
    EXECUTED_ORDER_MESSAGE('E'),

    /**
     * A Broken Trade Message informs you that an execution has been broken. The trade is no longer good and will not clear.
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * Informs you that all or part of an order has been executed, with the reference price associated with the execution.
     */
    EXECUTED_WITH_REFERENCE_PRICE_MESSAGE('G'),

    /**
     * A Trade Correction Message informs you that there has been a change to an execution.
     */
    TRADE_CORRECTION_MESSAGE('F');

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
