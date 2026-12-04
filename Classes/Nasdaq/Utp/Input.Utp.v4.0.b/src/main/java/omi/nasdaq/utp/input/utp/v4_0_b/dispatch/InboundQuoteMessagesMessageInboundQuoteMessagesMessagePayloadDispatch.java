package omi.nasdaq.utp.input.utp.v4_0_b.dispatch;

import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ExchangeCombinedQuoteMessageLongFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ExchangeCombinedQuoteMessageShortFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ExchangeOddLotQuoteMessageLongFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ExchangeOddLotQuoteMessageShortFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FinraAdfCombinedQuoteMessageWithBbo;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FinraAdfOddLotQuotationMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FinraProtectedQuoteMessageWithBboInfoMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.FinraProtectedQuoteMessageWithoutBboInfoMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ProtectedExchangeQuoteMessageLongFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.messages.application.ProtectedExchangeQuoteMessageShortFormMessage;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;

/**
 * Selects the message a Inbound Quote Messages Message Payload branch holds by its Inbound Quote Messages Message Type.
 */
public final class InboundQuoteMessagesMessageInboundQuoteMessagesMessagePayloadDispatch {

    private InboundQuoteMessagesMessageInboundQuoteMessagesMessagePayloadDispatch() {
    }

    /**
     * Decodes the message a Inbound Quote Messages Message Type selects.
     *
     * @param inboundQuoteMessagesMessageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char inboundQuoteMessagesMessageType, byte[] data, int offset, int end) {
        Message message;
        if (inboundQuoteMessagesMessageType == 'Q') {
            message = new ProtectedExchangeQuoteMessageShortFormMessage();
        } else if (inboundQuoteMessagesMessageType == 'L') {
            message = new ProtectedExchangeQuoteMessageLongFormMessage();
        } else if (inboundQuoteMessagesMessageType == 'O') {
            message = new ExchangeOddLotQuoteMessageShortFormMessage();
        } else if (inboundQuoteMessagesMessageType == 'J') {
            message = new ExchangeOddLotQuoteMessageLongFormMessage();
        } else if (inboundQuoteMessagesMessageType == 'P') {
            message = new ExchangeCombinedQuoteMessageShortFormMessage();
        } else if (inboundQuoteMessagesMessageType == 'K') {
            message = new ExchangeCombinedQuoteMessageLongFormMessage();
        } else if (inboundQuoteMessagesMessageType == 'G') {
            message = new FinraProtectedQuoteMessageWithBboInfoMessage();
        } else if (inboundQuoteMessagesMessageType == 'F') {
            message = new FinraProtectedQuoteMessageWithoutBboInfoMessage();
        } else if (inboundQuoteMessagesMessageType == 'H') {
            message = new FinraAdfOddLotQuotationMessage();
        } else if (inboundQuoteMessagesMessageType == 'R') {
            message = new FinraAdfCombinedQuoteMessageWithBbo();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
