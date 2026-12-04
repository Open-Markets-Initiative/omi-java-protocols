package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.dispatch;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.FinraProtectedQuoteMessageWithBboInfoMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.FinraProtectedQuoteMessageWithoutBboInfoMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.ProtectedExchangeQuoteMessageLongFormMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.ProtectedExchangeQuoteMessageShortFormMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Inbound Quote Messages Message Payload selects by Inbound Quote Messages Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class InboundQuoteMessagesMessageInboundQuoteMessagesMessagePayloadDecoder {

    private final ProtectedExchangeQuoteMessageShortFormMessage protectedExchangeQuoteMessageShortFormMessage = new ProtectedExchangeQuoteMessageShortFormMessage();

    private final ProtectedExchangeQuoteMessageLongFormMessage protectedExchangeQuoteMessageLongFormMessage = new ProtectedExchangeQuoteMessageLongFormMessage();

    private final FinraProtectedQuoteMessageWithBboInfoMessage finraProtectedQuoteMessageWithBboInfoMessage = new FinraProtectedQuoteMessageWithBboInfoMessage();

    private final FinraProtectedQuoteMessageWithoutBboInfoMessage finraProtectedQuoteMessageWithoutBboInfoMessage = new FinraProtectedQuoteMessageWithoutBboInfoMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public InboundQuoteMessagesMessageInboundQuoteMessagesMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param inboundQuoteMessagesMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char inboundQuoteMessagesMessageType, DirectBuffer buffer, int offset, int end) {
        switch (inboundQuoteMessagesMessageType) {
            case 'Q':
                protectedExchangeQuoteMessageShortFormMessage.wrap(buffer, offset, end);
                return protectedExchangeQuoteMessageShortFormMessage;
            case 'L':
                protectedExchangeQuoteMessageLongFormMessage.wrap(buffer, offset, end);
                return protectedExchangeQuoteMessageLongFormMessage;
            case 'G':
                finraProtectedQuoteMessageWithBboInfoMessage.wrap(buffer, offset, end);
                return finraProtectedQuoteMessageWithBboInfoMessage;
            case 'F':
                finraProtectedQuoteMessageWithoutBboInfoMessage.wrap(buffer, offset, end);
                return finraProtectedQuoteMessageWithoutBboInfoMessage;
            default:
                return null;
        }
    }
}
