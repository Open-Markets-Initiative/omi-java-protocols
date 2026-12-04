package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * System Event message informs of a market or a session-level event.
     */
    SYSTEM_EVENT_MESSAGE('z'),

    /**
     * At the start of each trading day and during intra-day market state changes, the system disseminates directory messages for all symbols trading on the system.
     */
    SIMPLE_INSTRUMENT_DIRECTORY_MESSAGE('o'),

    /**
     * This message is sent whenever new complex strategy is created on the system. - InstrumentId of a complex strategy is unique for the trading day across both simple and complex instruments.
     */
    COMPLEX_INSTRUMENT_DIRECTORY_MESSAGE('s'),

    /**
     * This message notifies of changes to the trading status of an instrument.
     */
    INSTRUMENT_TRADING_ACTION_MESSAGE('i'),

    /**
     * Auction Notification message announces that a new Auction has started in the market for Nasdasq ISE (ISE), Nasdaq GEMX (GEMX), Nasdaq MRX (MRX) and Nasdaq BX (BX).
     */
    AUCTION_NOTIFICATION_MESSAGE('n'),

    /**
     * This message is used to acknowledge a valid order submitted via New Order (Long Form).
     */
    ORDER_ACCEPTED_LONG_FORM_MESSAGE('a'),

    /**
     * This message is used to acknowledge a valid order submitted via New Order (Short Form).
     */
    ORDER_ACCEPTED_SHORT_FORM_MESSAGE('b'),

    /**
     * This message acknowledges the receipt and acceptance of a valid Replace Order Message. Like Order Accepted Message, Order Replaced Message always comes before any Order Executed Messages or Order Cancelled Messages for the replacement.
     */
    ORDER_REPLACED_MESSAGE('r'),

    /**
     * An Order Cancelled Message informs you that an order has been fully cancelled. This could be acknowledging a Cancel Order Message, or it could be the result of the order being cancelled automatically by the system.
     */
    ORDER_CANCELLED_MESSAGE('c'),

    /**
     * Order Executed Message informs you that all or part of an order has been executed. This message is used for simple as well as complex instruments.
     */
    ORDER_EXECUTED_MESSAGE('e'),

    /**
     * A Trade Details message contains additional details, specifically clearing information. This message is sent out with a nominal delay after Order Executed message.
     */
    TRADE_DETAILS_MESSAGE('t'),

    /**
     * This message acknowledges the receipt and acceptance of a valid New Cross Order.
     */
    CROSS_ORDER_ACCEPTED_MESSAGE('x'),

    /**
     * The Member Kill Switch Notification informs of:
     */
    MEMBER_KILL_SWITCH_NOTIFICATION_MESSAGE('k'),

    /**
     * Mass Cancel Response is sent out upon completion of processing of a valid Mass Cancel Request.
     */
    MASS_CANCEL_RESPONSE_MESSAGE('u'),

    /**
     * Add Complex Instrument Response is sent out when new or existing complex strategy requested via Add Complex Instrument Request is successfully created.
     */
    ADD_COMPLEX_INSTRUMENT_RESPONSE_MESSAGE('d'),

    /**
     * Modify Trade Response is sent when a valid Modify Trade Request is accepted.
     */
    MODIFY_TRADE_RESPONSE_MESSAGE('m'),

    /**
     * Subscription Response is sent after a valid Subscription Request has been processed.
     */
    SUBSCRIPTION_RESPONSE_MESSAGE('f'),

    /**
     * Reject is sent in response to a Request that is deemed invalid. Reject message contains error code explaining the reason for rejection
     */
    REJECT_MESSAGE('j'),

    /**
     * A Pending Response is sent when a request cannot be immediately, fully processed or validated, and indicates that the final status of the request is not yet known.
     */
    PENDING_RESPONSE_MESSAGE('p');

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
