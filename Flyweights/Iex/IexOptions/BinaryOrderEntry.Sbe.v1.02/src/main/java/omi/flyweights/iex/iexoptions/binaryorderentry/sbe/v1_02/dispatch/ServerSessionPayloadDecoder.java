package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.dispatch;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.GatewayHeartbeatMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.LoginResponseMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.SequencedMessageHeaderMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.SubsessionJoinResponseMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.SubsessionLeaveResponseMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application.TerminateMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Session Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerSessionPayloadDecoder {

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final GatewayHeartbeatMessage gatewayHeartbeatMessage = new GatewayHeartbeatMessage();

    private final TerminateMessage terminateMessage = new TerminateMessage();

    private final SequencedMessageHeaderMessage sequencedMessageHeaderMessage = new SequencedMessageHeaderMessage();

    private final SubsessionJoinResponseMessage subsessionJoinResponseMessage = new SubsessionJoinResponseMessage();

    private final SubsessionLeaveResponseMessage subsessionLeaveResponseMessage = new SubsessionLeaveResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerSessionPayloadDecoder() {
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
        if (templateId == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (templateId == 3L) {
            gatewayHeartbeatMessage.wrap(buffer, offset, end);
            return gatewayHeartbeatMessage;
        }
        if (templateId == 6L) {
            terminateMessage.wrap(buffer, offset, end);
            return terminateMessage;
        }
        if (templateId == 7L) {
            sequencedMessageHeaderMessage.wrap(buffer, offset, end);
            return sequencedMessageHeaderMessage;
        }
        if (templateId == 9L) {
            subsessionJoinResponseMessage.wrap(buffer, offset, end);
            return subsessionJoinResponseMessage;
        }
        if (templateId == 11L) {
            subsessionLeaveResponseMessage.wrap(buffer, offset, end);
            return subsessionLeaveResponseMessage;
        }
        return null;
    }
}
