package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.dispatch;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.AddOrderMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.DeleteOrderMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.ImbalanceMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.LoginAcceptedMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.LoginRejectedMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.ModifyOrderMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.SystemEventMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application.TestResponseMessage;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginAcceptedMessage loginAcceptedMessage = new LoginAcceptedMessage();

    private final LoginRejectedMessage loginRejectedMessage = new LoginRejectedMessage();

    private final TestResponseMessage testResponseMessage = new TestResponseMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final ImbalanceMessage imbalanceMessage = new ImbalanceMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'Q':
                loginAcceptedMessage.wrap(buffer, offset, end);
                return loginAcceptedMessage;
            case 'R':
                loginRejectedMessage.wrap(buffer, offset, end);
                return loginRejectedMessage;
            case 'S':
                testResponseMessage.wrap(buffer, offset, end);
                return testResponseMessage;
            case 'N':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'C':
                modifyOrderMessage.wrap(buffer, offset, end);
                return modifyOrderMessage;
            case 'K':
                deleteOrderMessage.wrap(buffer, offset, end);
                return deleteOrderMessage;
            case 'W':
                imbalanceMessage.wrap(buffer, offset, end);
                return imbalanceMessage;
            case 'Y':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            default:
                return null;
        }
    }
}
