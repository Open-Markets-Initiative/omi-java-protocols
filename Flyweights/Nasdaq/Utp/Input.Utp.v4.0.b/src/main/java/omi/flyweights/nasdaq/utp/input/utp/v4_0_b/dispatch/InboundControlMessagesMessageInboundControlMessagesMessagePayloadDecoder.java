package omi.flyweights.nasdaq.utp.input.utp.v4_0_b.dispatch;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.EndOfParticipantReportingMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.SequenceInquiryMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application.SymbolStateInquiryMessage;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Inbound Control Messages Message Payload selects by Inbound Control Messages Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class InboundControlMessagesMessageInboundControlMessagesMessagePayloadDecoder {

    private final SequenceInquiryMessage sequenceInquiryMessage = new SequenceInquiryMessage();

    private final SymbolStateInquiryMessage symbolStateInquiryMessage = new SymbolStateInquiryMessage();

    private final EndOfParticipantReportingMessage endOfParticipantReportingMessage = new EndOfParticipantReportingMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public InboundControlMessagesMessageInboundControlMessagesMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param inboundControlMessagesMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char inboundControlMessagesMessageType, DirectBuffer buffer, int offset, int end) {
        switch (inboundControlMessagesMessageType) {
            case 'C':
                sequenceInquiryMessage.wrap(buffer, offset, end);
                return sequenceInquiryMessage;
            case 'S':
                symbolStateInquiryMessage.wrap(buffer, offset, end);
                return symbolStateInquiryMessage;
            case 'G':
                endOfParticipantReportingMessage.wrap(buffer, offset, end);
                return endOfParticipantReportingMessage;
            default:
                return null;
        }
    }
}
