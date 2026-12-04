package omi.cnsx.cse.retransmission.mmd.v2_8.dispatch;

import java.util.Optional;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.AddOrderMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.BestBidOfferMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.BrokenTradeMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.ClosingPriceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.EopMocImbalanceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.GeneralMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.HeartbeatMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.IndicativePriceQuantityMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.LoginRequestMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.LoginResponseMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.MocImbalanceNotificationMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderDeleteMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderExecutedMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderExecutedWithPriceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderReplaceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.RetransmissionRequestMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.RetransmissionResponseMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SpinRequestMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SpinResponseMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SymbolDirectoryMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SymbolDynamicsMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SystemEventMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.TimeMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.TradeMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.TradingActionMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Message;

/**
 * Selects the message a Payload branch holds by its Message Type.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(char messageType, byte[] data, int offset, int end) {
        Message message;
        if (messageType == 'T') {
            message = new TimeMessage();
        } else if (messageType == 'S') {
            message = new SystemEventMessage();
        } else if (messageType == 'R') {
            message = new SymbolDirectoryMessage();
        } else if (messageType == 'O') {
            message = new SymbolDynamicsMessage();
        } else if (messageType == 'H') {
            message = new TradingActionMessage();
        } else if (messageType == 'A') {
            message = new AddOrderMessage();
        } else if (messageType == 'E') {
            message = new OrderExecutedMessage();
        } else if (messageType == 'C') {
            message = new OrderExecutedWithPriceMessage();
        } else if (messageType == 'P') {
            message = new TradeMessage();
        } else if (messageType == 'B') {
            message = new BrokenTradeMessage();
        } else if (messageType == 'D') {
            message = new OrderDeleteMessage();
        } else if (messageType == 'U') {
            message = new OrderReplaceMessage();
        } else if (messageType == 'I') {
            message = new IndicativePriceQuantityMessage();
        } else if (messageType == 'Q') {
            message = new BestBidOfferMessage();
        } else if (messageType == 'F') {
            message = new ClosingPriceMessage();
        } else if (messageType == 'G') {
            message = new GeneralMessage();
        } else if (messageType == 'M') {
            message = new MocImbalanceNotificationMessage();
        } else if (messageType == 'L') {
            message = new EopMocImbalanceMessage();
        } else if (messageType == 'l') {
            message = new LoginRequestMessage();
        } else if (messageType == 'a') {
            message = new LoginResponseMessage();
        } else if (messageType == 'r') {
            message = new RetransmissionRequestMessage();
        } else if (messageType == 'b') {
            message = new RetransmissionResponseMessage();
        } else if (messageType == 's') {
            message = new SpinRequestMessage();
        } else if (messageType == 'c') {
            message = new SpinResponseMessage();
        } else if (messageType == 'h') {
            message = new HeartbeatMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
