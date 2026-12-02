package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.dispatch;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.LoginRequestMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.SequencedMessageHeaderMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.SubsessionJoinMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.SubsessionLeaveMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Client Session Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ClientSessionPayloadDecoder {

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final SequencedMessageHeaderMessage sequencedMessageHeaderMessage = new SequencedMessageHeaderMessage();

    private final SubsessionJoinMessage subsessionJoinMessage = new SubsessionJoinMessage();

    private final SubsessionLeaveMessage subsessionLeaveMessage = new SubsessionLeaveMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ClientSessionPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (templateId == 7L) {
            sequencedMessageHeaderMessage.wrap(buffer, offset, end);
            return sequencedMessageHeaderMessage;
        }
        if (templateId == 8L) {
            subsessionJoinMessage.wrap(buffer, offset, end);
            return subsessionJoinMessage;
        }
        if (templateId == 10L) {
            subsessionLeaveMessage.wrap(buffer, offset, end);
            return subsessionLeaveMessage;
        }
        return null;
    }
}
