package omi.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

import java.util.Optional;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * System Event message informs of a market or a session-level event.
     */
    SYSTEM_EVENT_MESSAGE('z', "System Event message informs of a market or a session-level event."),

    /**
     * At the start of each trading day and during intra-day market state changes, the system disseminates directory messages for all symbols trading on the system.
     */
    SIMPLE_INSTRUMENT_DIRECTORY_MESSAGE('o', "At the start of each trading day and during intra-day market state changes, the system disseminates directory messages for all symbols trading on the system."),

    /**
     * This message is sent whenever new complex strategy is created on the system. - InstrumentId of a complex strategy is unique for the trading day across both simple and complex instruments.
     */
    COMPLEX_INSTRUMENT_DIRECTORY_MESSAGE('s', "This message is sent whenever new complex strategy is created on the system. - InstrumentId of a complex strategy is unique for the trading day across both simple and complex instruments."),

    /**
     * This message notifies of changes to the trading status of an instrument.
     */
    INSTRUMENT_TRADING_ACTION_MESSAGE('i', "This message notifies of changes to the trading status of an instrument."),

    /**
     * Auction Notification message announces that a new Auction has started in the market for Nasdasq ISE (ISE), Nasdaq GEMX (GEMX), Nasdaq MRX (MRX) and Nasdaq BX (BX).
     */
    AUCTION_NOTIFICATION_MESSAGE('n', "Auction Notification message announces that a new Auction has started in the market for Nasdasq ISE (ISE), Nasdaq GEMX (GEMX), Nasdaq MRX (MRX) and Nasdaq BX (BX)."),

    /**
     * This message is used to acknowledge a valid order submitted via New Order (Long Form).
     */
    ORDER_ACCEPTED_LONG_FORM_MESSAGE('a', "This message is used to acknowledge a valid order submitted via New Order (Long Form)."),

    /**
     * This message is used to acknowledge a valid order submitted via New Order (Short Form).
     */
    ORDER_ACCEPTED_SHORT_FORM_MESSAGE('b', "This message is used to acknowledge a valid order submitted via New Order (Short Form)."),

    /**
     * This message acknowledges the receipt and acceptance of a valid Replace Order Message. Like Order Accepted Message, Order Replaced Message always comes before any Order Executed Messages or Order Cancelled Messages for the replacement.
     */
    ORDER_REPLACED_MESSAGE('r', "This message acknowledges the receipt and acceptance of a valid Replace Order Message. Like Order Accepted Message, Order Replaced Message always comes before any Order Executed Messages or Order Cancelled Messages for the replacement."),

    /**
     * An Order Cancelled Message informs you that an order has been fully cancelled. This could be acknowledging a Cancel Order Message, or it could be the result of the order being cancelled automatically by the system.
     */
    ORDER_CANCELLED_MESSAGE('c', "An Order Cancelled Message informs you that an order has been fully cancelled. This could be acknowledging a Cancel Order Message, or it could be the result of the order being cancelled automatically by the system."),

    /**
     * Order Executed Message informs you that all or part of an order has been executed. This message is used for simple as well as complex instruments.
     */
    ORDER_EXECUTED_MESSAGE('e', "Order Executed Message informs you that all or part of an order has been executed. This message is used for simple as well as complex instruments."),

    /**
     * A Trade Details message contains additional details, specifically clearing information. This message is sent out with a nominal delay after Order Executed message.
     */
    TRADE_DETAILS_MESSAGE('t', "A Trade Details message contains additional details, specifically clearing information. This message is sent out with a nominal delay after Order Executed message."),

    /**
     * This message acknowledges the receipt and acceptance of a valid New Cross Order.
     */
    CROSS_ORDER_ACCEPTED_MESSAGE('x', "This message acknowledges the receipt and acceptance of a valid New Cross Order."),

    /**
     * The Member Kill Switch Notification informs of:
     */
    MEMBER_KILL_SWITCH_NOTIFICATION_MESSAGE('k', "The Member Kill Switch Notification informs of:"),

    /**
     * Mass Cancel Response is sent out upon completion of processing of a valid Mass Cancel Request.
     */
    MASS_CANCEL_RESPONSE_MESSAGE('u', "Mass Cancel Response is sent out upon completion of processing of a valid Mass Cancel Request."),

    /**
     * Add Complex Instrument Response is sent out when new or existing complex strategy requested via Add Complex Instrument Request is successfully created.
     */
    ADD_COMPLEX_INSTRUMENT_RESPONSE_MESSAGE('d', "Add Complex Instrument Response is sent out when new or existing complex strategy requested via Add Complex Instrument Request is successfully created."),

    /**
     * Modify Trade Response is sent when a valid Modify Trade Request is accepted.
     */
    MODIFY_TRADE_RESPONSE_MESSAGE('m', "Modify Trade Response is sent when a valid Modify Trade Request is accepted."),

    /**
     * Subscription Response is sent after a valid Subscription Request has been processed.
     */
    SUBSCRIPTION_RESPONSE_MESSAGE('f', "Subscription Response is sent after a valid Subscription Request has been processed."),

    /**
     * Reject is sent in response to a Request that is deemed invalid. Reject message contains error code explaining the reason for rejection
     */
    REJECT_MESSAGE('j', "Reject is sent in response to a Request that is deemed invalid. Reject message contains error code explaining the reason for rejection"),

    /**
     * A Pending Response is sent when a request cannot be immediately, fully processed or validated, and indicates that the final status of the request is not yet known.
     */
    PENDING_RESPONSE_MESSAGE('p', "A Pending Response is sent when a request cannot be immediately, fully processed or validated, and indicates that the final status of the request is not yet known.");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'z' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'o' -> Optional.of(SIMPLE_INSTRUMENT_DIRECTORY_MESSAGE);
            case 's' -> Optional.of(COMPLEX_INSTRUMENT_DIRECTORY_MESSAGE);
            case 'i' -> Optional.of(INSTRUMENT_TRADING_ACTION_MESSAGE);
            case 'n' -> Optional.of(AUCTION_NOTIFICATION_MESSAGE);
            case 'a' -> Optional.of(ORDER_ACCEPTED_LONG_FORM_MESSAGE);
            case 'b' -> Optional.of(ORDER_ACCEPTED_SHORT_FORM_MESSAGE);
            case 'r' -> Optional.of(ORDER_REPLACED_MESSAGE);
            case 'c' -> Optional.of(ORDER_CANCELLED_MESSAGE);
            case 'e' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 't' -> Optional.of(TRADE_DETAILS_MESSAGE);
            case 'x' -> Optional.of(CROSS_ORDER_ACCEPTED_MESSAGE);
            case 'k' -> Optional.of(MEMBER_KILL_SWITCH_NOTIFICATION_MESSAGE);
            case 'u' -> Optional.of(MASS_CANCEL_RESPONSE_MESSAGE);
            case 'd' -> Optional.of(ADD_COMPLEX_INSTRUMENT_RESPONSE_MESSAGE);
            case 'm' -> Optional.of(MODIFY_TRADE_RESPONSE_MESSAGE);
            case 'f' -> Optional.of(SUBSCRIPTION_RESPONSE_MESSAGE);
            case 'j' -> Optional.of(REJECT_MESSAGE);
            case 'p' -> Optional.of(PENDING_RESPONSE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
