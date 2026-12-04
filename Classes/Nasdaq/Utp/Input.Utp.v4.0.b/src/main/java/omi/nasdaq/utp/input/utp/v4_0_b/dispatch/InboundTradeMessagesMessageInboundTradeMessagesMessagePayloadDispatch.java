package omi.nasdaq.utp.input.utp.v4_0_b.dispatch;

import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.AsOfTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalAsOfTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalRegularTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalTradeCancelErrorMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FractionalTradeCorrectionMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.RegularTradeReportMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.TradeCancelErrorMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.TradeCorrectionMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;

/**
 * Selects the message a Inbound Trade Messages Message Payload branch holds by its Inbound Trade Messages Message Type.
 */
public final class InboundTradeMessagesMessageInboundTradeMessagesMessagePayloadDispatch {

    private InboundTradeMessagesMessageInboundTradeMessagesMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Inbound Trade Messages Message Type selects.
     *
     * @param inboundTradeMessagesMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char inboundTradeMessagesMessageType, byte[] data, int offset, int end) {
        Message message;
        if (inboundTradeMessagesMessageType == 'E') {
            message = new RegularTradeReportMessage();
        } else if (inboundTradeMessagesMessageType == 'I') {
            message = new TradeCancelErrorMessage();
        } else if (inboundTradeMessagesMessageType == 'J') {
            message = new TradeCorrectionMessage();
        } else if (inboundTradeMessagesMessageType == 'H') {
            message = new AsOfTradeReportMessage();
        } else if (inboundTradeMessagesMessageType == 'K') {
            message = new FractionalRegularTradeReportMessage();
        } else if (inboundTradeMessagesMessageType == 'O') {
            message = new FractionalTradeCancelErrorMessage();
        } else if (inboundTradeMessagesMessageType == 'P') {
            message = new FractionalTradeCorrectionMessage();
        } else if (inboundTradeMessagesMessageType == 'Q') {
            message = new FractionalAsOfTradeReportMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
