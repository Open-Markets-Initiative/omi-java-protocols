package omi.flyweights.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums;

/**
 * Msg Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgType {

    /**
     * The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive.
     */
    HEARTBEAT('0'),

    /**
     * Login Request is used to establish a connection-oriented session for exchanging messages.
     */
    LOGIN_REQUEST('1'),

    /**
     * A successful login results in a Login Response to send back to the originator of the request.
     */
    LOGIN_RESPONSE('2'),

    /**
     * A Logout message is sent to notify the other side that the sending side is leaving the session.
     */
    LOGOUT('3'),

    /**
     * Ack message is typically used when the implementation of the protocol requires acknowledgements or responses of requests/messages; for example, Replay Request or a synchronous transaction.
     */
    ACK('4'),

    /**
     * A request to replay the transmission of previously sent messages.
     */
    REPLAY_REQUEST('5'),

    /**
     * Sequence Jump is used to advance the sequence number from the current to the new sequence to indicate that certain messages are to be resent, are no longer available, or are not deterministic in a failure or disaster situation.
     */
    SEQUENCE_JUMP('6'),

    /**
     * Reject is used in response to the request message, when it fails validation or is not allowed in certain states.
     */
    REJECT('9'),

    /**
     * Symbol Status messages contain information regarding equity, debenture, mutual fund, or trading Instruments for the current trading day for both TSX and TSXV markets. One message is disseminated for each valid symbol at the beginning of each trading day.
     */
    SYMBOL_STATUS_MESSAGE('J'),

    /**
     * A trade message is produced each time a trade occurs
     */
    TRADE_REPORT_MESSAGE('s'),

    /**
     * A Trade Cancelled message is produced each time a trade is cancelled.
     */
    TRADE_CANCELLED_MESSAGE('t'),

    /**
     * A MOC Imbalance message is disseminated for every MOC-eligible stock every 10 seconds starting from the beginning of the MOC Imbalance session at 3:50 p.m., or as notified by TSX Equities Trading. The message will also be disseminated at 4:00 p.m. for closing delayed stocks.
     */
    MOC_IMBALANCE_MESSAGE('u'),

    /**
     * A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock, MOC Price movement delays, and so on.
     */
    STOCK_STATUS_MESSAGE('v'),

    /**
     * A Quote message contains the latest Bid and Ask information for a symbol.
     */
    QUOTE_MESSAGE('w');

    private static final MsgType[] BY_WIRE = new MsgType[256];

    static {
        for (MsgType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MsgType(char wire) {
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
    public static MsgType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
