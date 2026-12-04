package omi.tmx.tsx.quantumfeedlevel1recovery.xmt.v2_8.enums;

import java.util.Optional;

/**
 * Msg Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgType {

    /**
     * The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive.
     */
    HEARTBEAT('0', "The Heartbeat message is sent by either side during idle periods for the opposite side to detect whether the session is still alive."),

    /**
     * Login Request is used to establish a connection-oriented session for exchanging messages.
     */
    LOGIN_REQUEST('1', "Login Request is used to establish a connection-oriented session for exchanging messages."),

    /**
     * A successful login results in a Login Response to send back to the originator of the request.
     */
    LOGIN_RESPONSE('2', "A successful login results in a Login Response to send back to the originator of the request."),

    /**
     * A Logout message is sent to notify the other side that the sending side is leaving the session.
     */
    LOGOUT('3', "A Logout message is sent to notify the other side that the sending side is leaving the session."),

    /**
     * Ack message is typically used when the implementation of the protocol requires acknowledgements or responses of requests/messages; for example, Replay Request or a synchronous transaction.
     */
    ACK('4', "Ack message is typically used when the implementation of the protocol requires acknowledgements or responses of requests/messages; for example, Replay Request or a synchronous transaction."),

    /**
     * A request to replay the transmission of previously sent messages.
     */
    REPLAY_REQUEST('5', "A request to replay the transmission of previously sent messages."),

    /**
     * Sequence Jump is used to advance the sequence number from the current to the new sequence to indicate that certain messages are to be resent, are no longer available, or are not deterministic in a failure or disaster situation.
     */
    SEQUENCE_JUMP('6', "Sequence Jump is used to advance the sequence number from the current to the new sequence to indicate that certain messages are to be resent, are no longer available, or are not deterministic in a failure or disaster situation."),

    /**
     * Reject is used in response to the request message, when it fails validation or is not allowed in certain states.
     */
    REJECT('9', "Reject is used in response to the request message, when it fails validation or is not allowed in certain states."),

    /**
     * Symbol Status messages contain information regarding equity, debenture, mutual fund, or trading Instruments for the current trading day for both TSX and TSXV markets. One message is disseminated for each valid symbol at the beginning of each trading day.
     */
    SYMBOL_STATUS_MESSAGE('J', "Symbol Status messages contain information regarding equity, debenture, mutual fund, or trading Instruments for the current trading day for both TSX and TSXV markets. One message is disseminated for each valid symbol at the beginning of each trading day."),

    /**
     * A trade message is produced each time a trade occurs
     */
    TRADE_REPORT_MESSAGE('s', "A trade message is produced each time a trade occurs"),

    /**
     * A Trade Cancelled message is produced each time a trade is cancelled.
     */
    TRADE_CANCELLED_MESSAGE('t', "A Trade Cancelled message is produced each time a trade is cancelled."),

    /**
     * A MOC Imbalance message is disseminated for every MOC-eligible stock every 10 seconds starting from the beginning of the MOC Imbalance session at 3:50 p.m., or as notified by TSX Equities Trading. The message will also be disseminated at 4:00 p.m. for closing delayed stocks.
     */
    MOC_IMBALANCE_MESSAGE('u', "A MOC Imbalance message is disseminated for every MOC-eligible stock every 10 seconds starting from the beginning of the MOC Imbalance session at 3:50 p.m., or as notified by TSX Equities Trading. The message will also be disseminated at 4:00 p.m. for closing delayed stocks."),

    /**
     * A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock, MOC Price movement delays, and so on.
     */
    STOCK_STATUS_MESSAGE('v', "A Stock Status message is disseminated in response to a change in stock status from the Trading Engine. It contains information regarding the current state of the stock, MOC Price movement delays, and so on."),

    /**
     * A Quote message contains the latest Bid and Ask information for a symbol.
     */
    QUOTE_MESSAGE('w', "A Quote message contains the latest Bid and Ask information for a symbol.");

    private final char wire;

    private final String description;

    MsgType(char wire, String description) {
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
    public static Optional<MsgType> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(HEARTBEAT);
            case '1' -> Optional.of(LOGIN_REQUEST);
            case '2' -> Optional.of(LOGIN_RESPONSE);
            case '3' -> Optional.of(LOGOUT);
            case '4' -> Optional.of(ACK);
            case '5' -> Optional.of(REPLAY_REQUEST);
            case '6' -> Optional.of(SEQUENCE_JUMP);
            case '9' -> Optional.of(REJECT);
            case 'J' -> Optional.of(SYMBOL_STATUS_MESSAGE);
            case 's' -> Optional.of(TRADE_REPORT_MESSAGE);
            case 't' -> Optional.of(TRADE_CANCELLED_MESSAGE);
            case 'u' -> Optional.of(MOC_IMBALANCE_MESSAGE);
            case 'v' -> Optional.of(STOCK_STATUS_MESSAGE);
            case 'w' -> Optional.of(QUOTE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
