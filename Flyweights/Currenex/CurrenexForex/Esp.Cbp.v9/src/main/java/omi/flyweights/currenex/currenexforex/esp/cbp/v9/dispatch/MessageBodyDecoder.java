package omi.flyweights.currenex.currenexforex.esp.cbp.v9.dispatch;

import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.Heartbeat;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.InstrumentInfo;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.InstrumentInfoAck;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.Logon;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.Logout;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.PriceCancelMessage;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.PriceMessage;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.RejectMessage;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.SubscriptionReply;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.SubscriptionRequest;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application.TradeTickerMessage;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Message Body selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class MessageBodyDecoder {

    private final Logon logon = new Logon();

    private final Logout logout = new Logout();

    private final Heartbeat heartbeat = new Heartbeat();

    private final InstrumentInfo instrumentInfo = new InstrumentInfo();

    private final InstrumentInfoAck instrumentInfoAck = new InstrumentInfoAck();

    private final SubscriptionRequest subscriptionRequest = new SubscriptionRequest();

    private final SubscriptionReply subscriptionReply = new SubscriptionReply();

    private final PriceMessage priceMessage = new PriceMessage();

    private final PriceCancelMessage priceCancelMessage = new PriceCancelMessage();

    private final TradeTickerMessage tradeTickerMessage = new TradeTickerMessage();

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
     * @throws omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'A':
                logon.wrap(buffer, offset, end);
                return logon;
            case 'B':
                logout.wrap(buffer, offset, end);
                return logout;
            case 'C':
                heartbeat.wrap(buffer, offset, end);
                return heartbeat;
            case 'D':
                instrumentInfo.wrap(buffer, offset, end);
                return instrumentInfo;
            case 'E':
                instrumentInfoAck.wrap(buffer, offset, end);
                return instrumentInfoAck;
            case 'F':
                subscriptionRequest.wrap(buffer, offset, end);
                return subscriptionRequest;
            case 'G':
                subscriptionReply.wrap(buffer, offset, end);
                return subscriptionReply;
            case 'H':
                priceMessage.wrap(buffer, offset, end);
                return priceMessage;
            case 'I':
                priceCancelMessage.wrap(buffer, offset, end);
                return priceCancelMessage;
            case 'J':
                tradeTickerMessage.wrap(buffer, offset, end);
                return tradeTickerMessage;
            case 'K':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            default:
                return null;
        }
    }
}
