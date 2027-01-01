package omi.flyweights.currenex.currenexforex.now.cbp.v10.dispatch;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.HeartBeatMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.InstrumentInfo;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.InstrumentInfoAckMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.LogonMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.LogoutMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.MassSubscriptionReplyMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.MassSubscriptionRequestMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.MidActivityIndicatorMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.PaidGivenMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.RejectMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.SubscriptionReplyMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.SubscriptionRequestMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application.WamrWithConfidenceFactorMessage;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Body selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageBodyDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final HeartBeatMessage heartBeatMessage = new HeartBeatMessage();

    private final InstrumentInfo instrumentInfo = new InstrumentInfo();

    private final InstrumentInfoAckMessage instrumentInfoAckMessage = new InstrumentInfoAckMessage();

    private final SubscriptionRequestMessage subscriptionRequestMessage = new SubscriptionRequestMessage();

    private final MassSubscriptionRequestMessage massSubscriptionRequestMessage = new MassSubscriptionRequestMessage();

    private final SubscriptionReplyMessage subscriptionReplyMessage = new SubscriptionReplyMessage();

    private final MassSubscriptionReplyMessage massSubscriptionReplyMessage = new MassSubscriptionReplyMessage();

    private final PaidGivenMessage paidGivenMessage = new PaidGivenMessage();

    private final WamrWithConfidenceFactorMessage wamrWithConfidenceFactorMessage = new WamrWithConfidenceFactorMessage();

    private final MidActivityIndicatorMessage midActivityIndicatorMessage = new MidActivityIndicatorMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public MessageBodyDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.currenex.currenexforex.now.cbp.v10.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                logonMessage.wrap(buffer, offset, end);
                return logonMessage;
            case 'B':
                logoutMessage.wrap(buffer, offset, end);
                return logoutMessage;
            case 'C':
                heartBeatMessage.wrap(buffer, offset, end);
                return heartBeatMessage;
            case 'D':
                instrumentInfo.wrap(buffer, offset, end);
                return instrumentInfo;
            case 'E':
                instrumentInfoAckMessage.wrap(buffer, offset, end);
                return instrumentInfoAckMessage;
            case 'X':
                subscriptionRequestMessage.wrap(buffer, offset, end);
                return subscriptionRequestMessage;
            case 'Y':
                massSubscriptionRequestMessage.wrap(buffer, offset, end);
                return massSubscriptionRequestMessage;
            case 'G':
                subscriptionReplyMessage.wrap(buffer, offset, end);
                return subscriptionReplyMessage;
            case 'Z':
                massSubscriptionReplyMessage.wrap(buffer, offset, end);
                return massSubscriptionReplyMessage;
            case 'k':
                paidGivenMessage.wrap(buffer, offset, end);
                return paidGivenMessage;
            case 'r':
                wamrWithConfidenceFactorMessage.wrap(buffer, offset, end);
                return wamrWithConfidenceFactorMessage;
            case 'x':
                midActivityIndicatorMessage.wrap(buffer, offset, end);
                return midActivityIndicatorMessage;
            case 'K':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            default:
                return null;
        }
    }
}
