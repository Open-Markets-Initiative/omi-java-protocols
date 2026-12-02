package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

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
     * This message is sent whenever new complex strategy is created on the system. InstrumentId of a complex strategy is unique for the trading day across both simple and complex instruments.
     */
    COMPLEX_INSTRUMENT_DIRECTORY_MESSAGE('s'),

    /**
     * This message notifies of changes to the trading status of an instrument.
     */
    INSTRUMENT_TRADING_ACTION_MESSAGE('i'),

    /**
     * Auction Notification message announces that a new Auction has started in the market for Nasdaq PHLX, ISE, GEMX and MRX. Auction orders include Block, Complex Exposure, Simple Exposed order, Facilitation, Solicitation, and PIM.
     */
    AUCTION_NOTIFICATION_MESSAGE('n'),

    /**
     * Acknowledges the receipt and acceptance of a valid New Order (Long Form). The data fields from the New Order Message are echoed back. Order Accepted messages always come before any Order Executed or Order Canceled Messages for an order. Does not include Leg Prices or Auction Duration.
     */
    ORDER_ACCEPTED_LONG_FORM_MESSAGE('a'),

    /**
     * This message is used to acknowledge a valid order submitted via New Order (Short Form).
     */
    ORDER_ACCEPTED_SHORT_FORM_MESSAGE('b'),

    /**
     * Acknowledges a Replace Order request.
     */
    ORDER_REPLACED_MESSAGE('r'),

    /**
     * An Order Canceled Message informs you that an order has been fully canceled. This could be acknowledging a Cancel Order Message, or it could be the result of the order being canceled automatically by the system.
     */
    ORDER_CANCELED_MESSAGE('c'),

    /**
     * Order Executed message reports an execution of an order for a simple instrument, a complex instrument, or an option or stock leg of a complex order.
     */
    ORDER_EXECUTED_MESSAGE('e'),

    /**
     * A Trade Details message contains additional details, specifically clearing information. This message is sent out with a nominal delay after Order Executed message. Trade Busts and Adjustments are made against individual MatchIds; Modify Trade results are reported with TransType B for the original trade and C for the new trades.
     */
    TRADE_DETAILS_MESSAGE('t'),

    /**
     * Acknowledges a valid New Cross Order. The Primary Side and Contra Side blocks of the document are carried as Primary and Contra prefixed fields.
     */
    CROSS_ORDER_ACCEPTED_MESSAGE('x'),

    /**
     * The Member Kill Switch Notification informs of a Member Kill Switch Request issued by this OTTO account, or a Kill Switch Action (User or System initiated) targeting Firm ID(s) associated with this OTTO account.
     */
    MEMBER_KILL_SWITCH_NOTIFICATION_MESSAGE('k'),

    /**
     * Mass Cancel Response is sent out upon completion of processing of a valid Mass Cancel Request.
     */
    MASS_CANCEL_RESPONSE_MESSAGE('u'),

    /**
     * Add Complex Instrument Response indicates successful creation of new Complex Instrument using Add Complex Instrument Request.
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
     * Reject is sent in response to a Request that is deemed invalid. Reject message contains error code explaining the reason for rejection.
     */
    REJECT_MESSAGE('j'),

    /**
     * A Pending Response is sent by OTTO when a Request cannot be immediately, fully processed or validated, and indicates that the final status of the Request is not yet known (typically, any Request for a pending instrument). It is eventually followed by the Notification associated with the Request or a Reject.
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
