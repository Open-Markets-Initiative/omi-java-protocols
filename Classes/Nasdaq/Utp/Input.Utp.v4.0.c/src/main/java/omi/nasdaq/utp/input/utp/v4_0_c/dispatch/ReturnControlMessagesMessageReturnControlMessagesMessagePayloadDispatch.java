package omi.nasdaq.utp.input.utp.v4_0_c.dispatch;

import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_c.messages.application.EndOfDayMessage;
import omi.nasdaq.utp.input.utp.v4_0_c.messages.application.SequenceInquiryResponseMessage;
import omi.nasdaq.utp.input.utp.v4_0_c.messages.application.StartOfDayMessage;
import omi.nasdaq.utp.input.utp.v4_0_c.messages.application.SymbolStateInquiryResponseMessage;
import omi.nasdaq.utp.input.utp.v4_0_c.types.Message;

/**
 * Selects the message a Return Control Messages Message Payload branch holds by its Return Control Messages Message Type.
 */
public final class ReturnControlMessagesMessageReturnControlMessagesMessagePayloadDispatch {

    private ReturnControlMessagesMessageReturnControlMessagesMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Return Control Messages Message Type selects.
     *
     * @param returnControlMessagesMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char returnControlMessagesMessageType, byte[] data, int offset, int end) {
        Message message;
        if (returnControlMessagesMessageType == 'E') {
            message = new StartOfDayMessage();
        } else if (returnControlMessagesMessageType == 'F') {
            message = new EndOfDayMessage();
        } else if (returnControlMessagesMessageType == 'C') {
            message = new SequenceInquiryResponseMessage();
        } else if (returnControlMessagesMessageType == 'S') {
            message = new SymbolStateInquiryResponseMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
