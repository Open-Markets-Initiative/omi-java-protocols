package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.dispatch;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.EndOfDayMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.SequenceInquiryResponseMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.StartOfDayMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application.SymbolStateInquiryResponseMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Return Control Messages Message Payload selects by Return Control Messages Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ReturnControlMessagesMessageReturnControlMessagesMessagePayloadDecoder {

    private final StartOfDayMessage startOfDayMessage = new StartOfDayMessage();

    private final EndOfDayMessage endOfDayMessage = new EndOfDayMessage();

    private final SequenceInquiryResponseMessage sequenceInquiryResponseMessage = new SequenceInquiryResponseMessage();

    private final SymbolStateInquiryResponseMessage symbolStateInquiryResponseMessage = new SymbolStateInquiryResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ReturnControlMessagesMessageReturnControlMessagesMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param returnControlMessagesMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char returnControlMessagesMessageType, DirectBuffer buffer, int offset, int end) {
        switch (returnControlMessagesMessageType) {
            case 'E':
                startOfDayMessage.wrap(buffer, offset, end);
                return startOfDayMessage;
            case 'F':
                endOfDayMessage.wrap(buffer, offset, end);
                return endOfDayMessage;
            case 'C':
                sequenceInquiryResponseMessage.wrap(buffer, offset, end);
                return sequenceInquiryResponseMessage;
            case 'S':
                symbolStateInquiryResponseMessage.wrap(buffer, offset, end);
                return symbolStateInquiryResponseMessage;
            default:
                return null;
        }
    }
}
