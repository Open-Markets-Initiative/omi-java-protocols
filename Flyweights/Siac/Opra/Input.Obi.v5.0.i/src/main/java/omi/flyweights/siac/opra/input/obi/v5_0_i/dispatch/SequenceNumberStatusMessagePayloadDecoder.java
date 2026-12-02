package omi.flyweights.siac.opra.input.obi.v5_0_i.dispatch;

import omi.flyweights.siac.opra.input.obi.v5_0_i.messages.application.BlockSequenceNumberStatusInquiryRequestMessage;
import omi.flyweights.siac.opra.input.obi.v5_0_i.messages.application.BlockSequenceNumberStatusResponseMessage;
import omi.flyweights.siac.opra.input.obi.v5_0_i.messages.application.MessageCountStatusInquiryRequestMessage;
import omi.flyweights.siac.opra.input.obi.v5_0_i.messages.application.MessageCountStatusResponseMessage;
import omi.flyweights.siac.opra.input.obi.v5_0_i.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequence Number Status Message Payload selects by Sequence Number Status Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequenceNumberStatusMessagePayloadDecoder {

    private final BlockSequenceNumberStatusInquiryRequestMessage blockSequenceNumberStatusInquiryRequestMessage = new BlockSequenceNumberStatusInquiryRequestMessage();

    private final BlockSequenceNumberStatusResponseMessage blockSequenceNumberStatusResponseMessage = new BlockSequenceNumberStatusResponseMessage();

    private final MessageCountStatusInquiryRequestMessage messageCountStatusInquiryRequestMessage = new MessageCountStatusInquiryRequestMessage();

    private final MessageCountStatusResponseMessage messageCountStatusResponseMessage = new MessageCountStatusResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequenceNumberStatusMessagePayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequenceNumberStatusMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.siac.opra.input.obi.v5_0_i.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequenceNumberStatusMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequenceNumberStatusMessageType) {
            case 'L':
                blockSequenceNumberStatusInquiryRequestMessage.wrap(buffer, offset, end);
                return blockSequenceNumberStatusInquiryRequestMessage;
            case 'M':
                blockSequenceNumberStatusResponseMessage.wrap(buffer, offset, end);
                return blockSequenceNumberStatusResponseMessage;
            case 'R':
                messageCountStatusInquiryRequestMessage.wrap(buffer, offset, end);
                return messageCountStatusInquiryRequestMessage;
            case 'S':
                messageCountStatusResponseMessage.wrap(buffer, offset, end);
                return messageCountStatusResponseMessage;
            default:
                return null;
        }
    }
}
