package omi.finra.trace.spds.dfi.v2_1.dispatch;

import java.util.Optional;
import omi.finra.trace.spds.dfi.v2_1.messages.application.MbsTradeCancelMessage;
import omi.finra.trace.spds.dfi.v2_1.messages.application.MbsTradeCorrectionMessage;
import omi.finra.trace.spds.dfi.v2_1.messages.application.MbsTradeReportMessage;
import omi.finra.trace.spds.dfi.v2_1.messages.application.TradeCancelMessage;
import omi.finra.trace.spds.dfi.v2_1.messages.application.TradeCorrectionMessage;
import omi.finra.trace.spds.dfi.v2_1.messages.application.TradeReportMessage;
import omi.finra.trace.spds.dfi.v2_1.types.Message;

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
            message = new TradeReportMessage();
        } else if (tradeMessageType == 'P') {
            message = new MbsTradeReportMessage();
        } else if (tradeMessageType == 'N') {
            message = new TradeCancelMessage();
        } else if (tradeMessageType == 'Q') {
            message = new MbsTradeCancelMessage();
        } else if (tradeMessageType == 'O') {
            message = new TradeCorrectionMessage();
        } else if (tradeMessageType == 'R') {
            message = new MbsTradeCorrectionMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
