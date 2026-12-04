package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.dispatch;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.AddComplexInstrumentResponseMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.AuctionNotificationMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.ComplexInstrumentDirectoryMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.CrossOrderAcceptedMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.InstrumentTradingActionMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.MassCancelResponseMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.MemberKillSwitchNotificationMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.ModifyTradeResponseMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.OrderAcceptedLongFormMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.OrderAcceptedShortFormMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.OrderCanceledMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.OrderExecutedMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.OrderReplacedMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.PendingResponseMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.RejectMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.SimpleInstrumentDirectoryMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.SubscriptionResponseMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.SystemEventMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.messages.application.TradeDetailsMessage;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Sequenced Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final SimpleInstrumentDirectoryMessage simpleInstrumentDirectoryMessage = new SimpleInstrumentDirectoryMessage();

    private final ComplexInstrumentDirectoryMessage complexInstrumentDirectoryMessage = new ComplexInstrumentDirectoryMessage();

    private final InstrumentTradingActionMessage instrumentTradingActionMessage = new InstrumentTradingActionMessage();

    private final AuctionNotificationMessage auctionNotificationMessage = new AuctionNotificationMessage();

    private final OrderAcceptedLongFormMessage orderAcceptedLongFormMessage = new OrderAcceptedLongFormMessage();

    private final OrderAcceptedShortFormMessage orderAcceptedShortFormMessage = new OrderAcceptedShortFormMessage();

    private final OrderReplacedMessage orderReplacedMessage = new OrderReplacedMessage();

    private final OrderCanceledMessage orderCanceledMessage = new OrderCanceledMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final TradeDetailsMessage tradeDetailsMessage = new TradeDetailsMessage();

    private final CrossOrderAcceptedMessage crossOrderAcceptedMessage = new CrossOrderAcceptedMessage();

    private final MemberKillSwitchNotificationMessage memberKillSwitchNotificationMessage = new MemberKillSwitchNotificationMessage();

    private final MassCancelResponseMessage massCancelResponseMessage = new MassCancelResponseMessage();

    private final AddComplexInstrumentResponseMessage addComplexInstrumentResponseMessage = new AddComplexInstrumentResponseMessage();

    private final ModifyTradeResponseMessage modifyTradeResponseMessage = new ModifyTradeResponseMessage();

    private final SubscriptionResponseMessage subscriptionResponseMessage = new SubscriptionResponseMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final PendingResponseMessage pendingResponseMessage = new PendingResponseMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param sequencedMessageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_6.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char sequencedMessageType, DirectBuffer buffer, int offset, int end) {
        switch (sequencedMessageType) {
            case 'z':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'o':
                simpleInstrumentDirectoryMessage.wrap(buffer, offset, end);
                return simpleInstrumentDirectoryMessage;
            case 's':
                complexInstrumentDirectoryMessage.wrap(buffer, offset, end);
                return complexInstrumentDirectoryMessage;
            case 'i':
                instrumentTradingActionMessage.wrap(buffer, offset, end);
                return instrumentTradingActionMessage;
            case 'n':
                auctionNotificationMessage.wrap(buffer, offset, end);
                return auctionNotificationMessage;
            case 'a':
                orderAcceptedLongFormMessage.wrap(buffer, offset, end);
                return orderAcceptedLongFormMessage;
            case 'b':
                orderAcceptedShortFormMessage.wrap(buffer, offset, end);
                return orderAcceptedShortFormMessage;
            case 'r':
                orderReplacedMessage.wrap(buffer, offset, end);
                return orderReplacedMessage;
            case 'c':
                orderCanceledMessage.wrap(buffer, offset, end);
                return orderCanceledMessage;
            case 'e':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 't':
                tradeDetailsMessage.wrap(buffer, offset, end);
                return tradeDetailsMessage;
            case 'x':
                crossOrderAcceptedMessage.wrap(buffer, offset, end);
                return crossOrderAcceptedMessage;
            case 'k':
                memberKillSwitchNotificationMessage.wrap(buffer, offset, end);
                return memberKillSwitchNotificationMessage;
            case 'u':
                massCancelResponseMessage.wrap(buffer, offset, end);
                return massCancelResponseMessage;
            case 'd':
                addComplexInstrumentResponseMessage.wrap(buffer, offset, end);
                return addComplexInstrumentResponseMessage;
            case 'm':
                modifyTradeResponseMessage.wrap(buffer, offset, end);
                return modifyTradeResponseMessage;
            case 'f':
                subscriptionResponseMessage.wrap(buffer, offset, end);
                return subscriptionResponseMessage;
            case 'j':
                rejectMessage.wrap(buffer, offset, end);
                return rejectMessage;
            case 'p':
                pendingResponseMessage.wrap(buffer, offset, end);
                return pendingResponseMessage;
            default:
                return null;
        }
    }
}
