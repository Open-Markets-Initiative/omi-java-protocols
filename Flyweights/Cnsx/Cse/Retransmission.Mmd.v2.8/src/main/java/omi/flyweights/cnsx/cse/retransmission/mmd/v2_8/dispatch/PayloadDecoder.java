package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.dispatch;

import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.AddOrderMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.BestBidOfferMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.BrokenTradeMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.ClosingPriceMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.EopMocImbalanceMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.GeneralMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.HeartbeatMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.IndicativePriceQuantityMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.LoginRequestMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.LoginResponseMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.MocImbalanceNotificationMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderDeleteMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderExecutedMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderExecutedWithPriceMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderReplaceMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.RetransmissionRequestMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.RetransmissionResponseMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.SpinRequestMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.SpinResponseMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.SymbolDirectoryMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.SymbolDynamicsMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.SystemEventMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.TimeMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.TradeMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application.TradingActionMessage;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final TimeMessage timeMessage = new TimeMessage();

    private final SystemEventMessage systemEventMessage = new SystemEventMessage();

    private final SymbolDirectoryMessage symbolDirectoryMessage = new SymbolDirectoryMessage();

    private final SymbolDynamicsMessage symbolDynamicsMessage = new SymbolDynamicsMessage();

    private final TradingActionMessage tradingActionMessage = new TradingActionMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderExecutedWithPriceMessage orderExecutedWithPriceMessage = new OrderExecutedWithPriceMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final BrokenTradeMessage brokenTradeMessage = new BrokenTradeMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderReplaceMessage orderReplaceMessage = new OrderReplaceMessage();

    private final IndicativePriceQuantityMessage indicativePriceQuantityMessage = new IndicativePriceQuantityMessage();

    private final BestBidOfferMessage bestBidOfferMessage = new BestBidOfferMessage();

    private final ClosingPriceMessage closingPriceMessage = new ClosingPriceMessage();

    private final GeneralMessage generalMessage = new GeneralMessage();

    private final MocImbalanceNotificationMessage mocImbalanceNotificationMessage = new MocImbalanceNotificationMessage();

    private final EopMocImbalanceMessage eopMocImbalanceMessage = new EopMocImbalanceMessage();

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionResponseMessage retransmissionResponseMessage = new RetransmissionResponseMessage();

    private final SpinRequestMessage spinRequestMessage = new SpinRequestMessage();

    private final SpinResponseMessage spinResponseMessage = new SpinResponseMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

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
     * @throws omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(char messageType, DirectBuffer buffer, int offset, int end) {
        switch (messageType) {
            case 'T':
                timeMessage.wrap(buffer, offset, end);
                return timeMessage;
            case 'S':
                systemEventMessage.wrap(buffer, offset, end);
                return systemEventMessage;
            case 'R':
                symbolDirectoryMessage.wrap(buffer, offset, end);
                return symbolDirectoryMessage;
            case 'O':
                symbolDynamicsMessage.wrap(buffer, offset, end);
                return symbolDynamicsMessage;
            case 'H':
                tradingActionMessage.wrap(buffer, offset, end);
                return tradingActionMessage;
            case 'A':
                addOrderMessage.wrap(buffer, offset, end);
                return addOrderMessage;
            case 'E':
                orderExecutedMessage.wrap(buffer, offset, end);
                return orderExecutedMessage;
            case 'C':
                orderExecutedWithPriceMessage.wrap(buffer, offset, end);
                return orderExecutedWithPriceMessage;
            case 'P':
                tradeMessage.wrap(buffer, offset, end);
                return tradeMessage;
            case 'B':
                brokenTradeMessage.wrap(buffer, offset, end);
                return brokenTradeMessage;
            case 'D':
                orderDeleteMessage.wrap(buffer, offset, end);
                return orderDeleteMessage;
            case 'U':
                orderReplaceMessage.wrap(buffer, offset, end);
                return orderReplaceMessage;
            case 'I':
                indicativePriceQuantityMessage.wrap(buffer, offset, end);
                return indicativePriceQuantityMessage;
            case 'Q':
                bestBidOfferMessage.wrap(buffer, offset, end);
                return bestBidOfferMessage;
            case 'F':
                closingPriceMessage.wrap(buffer, offset, end);
                return closingPriceMessage;
            case 'G':
                generalMessage.wrap(buffer, offset, end);
                return generalMessage;
            case 'M':
                mocImbalanceNotificationMessage.wrap(buffer, offset, end);
                return mocImbalanceNotificationMessage;
            case 'L':
                eopMocImbalanceMessage.wrap(buffer, offset, end);
                return eopMocImbalanceMessage;
            case 'l':
                loginRequestMessage.wrap(buffer, offset, end);
                return loginRequestMessage;
            case 'a':
                loginResponseMessage.wrap(buffer, offset, end);
                return loginResponseMessage;
            case 'r':
                retransmissionRequestMessage.wrap(buffer, offset, end);
                return retransmissionRequestMessage;
            case 'b':
                retransmissionResponseMessage.wrap(buffer, offset, end);
                return retransmissionResponseMessage;
            case 's':
                spinRequestMessage.wrap(buffer, offset, end);
                return spinRequestMessage;
            case 'c':
                spinResponseMessage.wrap(buffer, offset, end);
                return spinResponseMessage;
            case 'h':
                heartbeatMessage.wrap(buffer, offset, end);
                return heartbeatMessage;
            default:
                return null;
        }
    }
}
