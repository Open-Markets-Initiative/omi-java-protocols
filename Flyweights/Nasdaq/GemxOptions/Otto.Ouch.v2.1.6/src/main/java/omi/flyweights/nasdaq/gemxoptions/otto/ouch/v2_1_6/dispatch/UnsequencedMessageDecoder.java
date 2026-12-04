package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.dispatch;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.AddComplexInstrumentMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.CancelOrderMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.MassCancelMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.MemberKillSwitchRequestMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.ModifyTradeMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.NewCrossOrderMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.NewOrderLongFormMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.NewOrderShortFormMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.ReplaceOrderMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.SubscriptionRequestMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Unsequenced Message selects by Unsequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class UnsequencedMessageDecoder {

    private final NewOrderLongFormMessage newOrderLongFormMessage = new NewOrderLongFormMessage();

    private final NewOrderShortFormMessage newOrderShortFormMessage = new NewOrderShortFormMessage();

    private final ReplaceOrderMessage replaceOrderMessage = new ReplaceOrderMessage();

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final MassCancelMessage massCancelMessage = new MassCancelMessage();

    private final NewCrossOrderMessage newCrossOrderMessage = new NewCrossOrderMessage();

    private final AddComplexInstrumentMessage addComplexInstrumentMessage = new AddComplexInstrumentMessage();

    private final ModifyTradeMessage modifyTradeMessage = new ModifyTradeMessage();

    private final MemberKillSwitchRequestMessage memberKillSwitchRequestMessage = new MemberKillSwitchRequestMessage();

    private final SubscriptionRequestMessage subscriptionRequestMessage = new SubscriptionRequestMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public UnsequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param unsequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char unsequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (unsequencedMessageType) {
            case 'A':
                newOrderLongFormMessage.wrap(buffer, offset, end);
                return newOrderLongFormMessage;
            case 'B':
                newOrderShortFormMessage.wrap(buffer, offset, end);
                return newOrderShortFormMessage;
            case 'R':
                replaceOrderMessage.wrap(buffer, offset, end);
                return replaceOrderMessage;
            case 'C':
                cancelOrderMessage.wrap(buffer, offset, end);
                return cancelOrderMessage;
            case 'U':
                massCancelMessage.wrap(buffer, offset, end);
                return massCancelMessage;
            case 'X':
                newCrossOrderMessage.wrap(buffer, offset, end);
                return newCrossOrderMessage;
            case 'S':
                addComplexInstrumentMessage.wrap(buffer, offset, end);
                return addComplexInstrumentMessage;
            case 'M':
                modifyTradeMessage.wrap(buffer, offset, end);
                return modifyTradeMessage;
            case 'K':
                memberKillSwitchRequestMessage.wrap(buffer, offset, end);
                return memberKillSwitchRequestMessage;
            case 'F':
                subscriptionRequestMessage.wrap(buffer, offset, end);
                return subscriptionRequestMessage;
            default:
                return null;
        }
    }
}
