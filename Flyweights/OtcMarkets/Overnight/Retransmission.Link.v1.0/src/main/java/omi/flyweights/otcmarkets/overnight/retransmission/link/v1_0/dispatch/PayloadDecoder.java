package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.dispatch;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.EndOfSpinMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.EnhancedSpinRequestMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.EnhancedSpinResponseMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.HeartbeatMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.ImbalanceMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.LoginRequestMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.LoginResponseMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.OrderAddMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.OrderDeleteMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.OrderExecutionMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.OrderExecutionWithPriceMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.OrderUpdateMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.RetransmissionRequestMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.RetransmissionResponseMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.SecurityMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.SpinRequestMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.SpinResponseMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.StartOfSpinMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.SystemRecoveryEventMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.TopOfBookMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.TradeMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application.TradingSessionMessage;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final StartOfSpinMessage startOfSpinMessage = new StartOfSpinMessage();

    private final EndOfSpinMessage endOfSpinMessage = new EndOfSpinMessage();

    private final TradingSessionMessage tradingSessionMessage = new TradingSessionMessage();

    private final SecurityMessage securityMessage = new SecurityMessage();

    private final OrderAddMessage orderAddMessage = new OrderAddMessage();

    private final OrderUpdateMessage orderUpdateMessage = new OrderUpdateMessage();

    private final OrderDeleteMessage orderDeleteMessage = new OrderDeleteMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final OrderExecutionWithPriceMessage orderExecutionWithPriceMessage = new OrderExecutionWithPriceMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TopOfBookMessage topOfBookMessage = new TopOfBookMessage();

    private final ImbalanceMessage imbalanceMessage = new ImbalanceMessage();

    private final SystemRecoveryEventMessage systemRecoveryEventMessage = new SystemRecoveryEventMessage();

    private final LoginRequestMessage loginRequestMessage = new LoginRequestMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final RetransmissionRequestMessage retransmissionRequestMessage = new RetransmissionRequestMessage();

    private final RetransmissionResponseMessage retransmissionResponseMessage = new RetransmissionResponseMessage();

    private final SpinRequestMessage spinRequestMessage = new SpinRequestMessage();

    private final SpinResponseMessage spinResponseMessage = new SpinResponseMessage();

    private final EnhancedSpinRequestMessage enhancedSpinRequestMessage = new EnhancedSpinRequestMessage();

    private final EnhancedSpinResponseMessage enhancedSpinResponseMessage = new EnhancedSpinResponseMessage();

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
     * @throws omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 11L) {
            startOfSpinMessage.wrap(buffer, offset, end);
            return startOfSpinMessage;
        }
        if (messageType == 12L) {
            endOfSpinMessage.wrap(buffer, offset, end);
            return endOfSpinMessage;
        }
        if (messageType == 20L) {
            tradingSessionMessage.wrap(buffer, offset, end);
            return tradingSessionMessage;
        }
        if (messageType == 9L) {
            securityMessage.wrap(buffer, offset, end);
            return securityMessage;
        }
        if (messageType == 21L) {
            orderAddMessage.wrap(buffer, offset, end);
            return orderAddMessage;
        }
        if (messageType == 22L) {
            orderUpdateMessage.wrap(buffer, offset, end);
            return orderUpdateMessage;
        }
        if (messageType == 23L) {
            orderDeleteMessage.wrap(buffer, offset, end);
            return orderDeleteMessage;
        }
        if (messageType == 24L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        if (messageType == 25L) {
            orderExecutionWithPriceMessage.wrap(buffer, offset, end);
            return orderExecutionWithPriceMessage;
        }
        if (messageType == 26L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 27L) {
            topOfBookMessage.wrap(buffer, offset, end);
            return topOfBookMessage;
        }
        if (messageType == 28L) {
            imbalanceMessage.wrap(buffer, offset, end);
            return imbalanceMessage;
        }
        if (messageType == 74L) {
            systemRecoveryEventMessage.wrap(buffer, offset, end);
            return systemRecoveryEventMessage;
        }
        if (messageType == 108L) {
            loginRequestMessage.wrap(buffer, offset, end);
            return loginRequestMessage;
        }
        if (messageType == 97L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (messageType == 114L) {
            retransmissionRequestMessage.wrap(buffer, offset, end);
            return retransmissionRequestMessage;
        }
        if (messageType == 98L) {
            retransmissionResponseMessage.wrap(buffer, offset, end);
            return retransmissionResponseMessage;
        }
        if (messageType == 115L) {
            spinRequestMessage.wrap(buffer, offset, end);
            return spinRequestMessage;
        }
        if (messageType == 99L) {
            spinResponseMessage.wrap(buffer, offset, end);
            return spinResponseMessage;
        }
        if (messageType == 116L) {
            enhancedSpinRequestMessage.wrap(buffer, offset, end);
            return enhancedSpinRequestMessage;
        }
        if (messageType == 100L) {
            enhancedSpinResponseMessage.wrap(buffer, offset, end);
            return enhancedSpinResponseMessage;
        }
        if (messageType == 104L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        return null;
    }
}
