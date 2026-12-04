package omi.nasdaq.utdf.output.utp.v4_1_a.dispatch;

import java.util.Optional;
import omi.nasdaq.utdf.output.utp.v4_1_a.messages.application.PriorDayAsOfTradeMessage;
import omi.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeCancelErrorMessage;
import omi.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeCorrectionMessage;
import omi.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeReportMessageLongFormMessage;
import omi.nasdaq.utdf.output.utp.v4_1_a.messages.application.TradeReportMessageShortFormMessage;
import omi.nasdaq.utdf.output.utp.v4_1_a.types.Message;

/**
 * Selects the message a Trade Message Payload branch holds by its Trade Message Type.
 */
public final class TradeMessagePayloadDispatch {

    private TradeMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Trade Message Type selects.
     *
     * @param tradeMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char tradeMessageType, byte[] data, int offset, int end) {
        Message message;
        if (tradeMessageType == 'M') {
            message = new TradeReportMessageShortFormMessage();
        } else if (tradeMessageType == 'N') {
            message = new TradeReportMessageLongFormMessage();
        } else if (tradeMessageType == 'O') {
            message = new TradeCancelErrorMessage();
        } else if (tradeMessageType == 'P') {
            message = new TradeCorrectionMessage();
        } else if (tradeMessageType == 'Q') {
            message = new PriorDayAsOfTradeMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
