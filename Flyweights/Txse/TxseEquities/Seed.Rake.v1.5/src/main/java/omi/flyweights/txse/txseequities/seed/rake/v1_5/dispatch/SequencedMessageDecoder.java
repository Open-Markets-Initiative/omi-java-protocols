package omi.flyweights.txse.txseequities.seed.rake.v1_5.dispatch;

import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.CancelRejectedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.DefineSymbolMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.LimitOrderAcceptedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.LimitOrderRejectedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.MarketOrderAcceptedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.MarketOrderRejectedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.MassCancelAcceptedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.MassCancelRejectedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.MassCancelResultMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.ModifyRejectedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.OrderCanceledMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.OrderExecutedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.OrderModifiedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.OrderReplacedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.OrderRestatedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.ReplaceRejectedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.SelfMatchPreventedMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.SymbolStatusMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.messages.application.TradingSessionStatusMessage;
import omi.flyweights.txse.txseequities.seed.rake.v1_5.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Sequenced Message selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedMessageDecoder {

    private final TradingSessionStatusMessage tradingSessionStatusMessage = new TradingSessionStatusMessage();

    private final DefineSymbolMessage defineSymbolMessage = new DefineSymbolMessage();

    private final SymbolStatusMessage symbolStatusMessage = new SymbolStatusMessage();

    private final LimitOrderAcceptedMessage limitOrderAcceptedMessage = new LimitOrderAcceptedMessage();

    private final LimitOrderRejectedMessage limitOrderRejectedMessage = new LimitOrderRejectedMessage();

    private final MarketOrderAcceptedMessage marketOrderAcceptedMessage = new MarketOrderAcceptedMessage();

    private final MarketOrderRejectedMessage marketOrderRejectedMessage = new MarketOrderRejectedMessage();

    private final OrderCanceledMessage orderCanceledMessage = new OrderCanceledMessage();

    private final CancelRejectedMessage cancelRejectedMessage = new CancelRejectedMessage();

    private final OrderModifiedMessage orderModifiedMessage = new OrderModifiedMessage();

    private final ModifyRejectedMessage modifyRejectedMessage = new ModifyRejectedMessage();

    private final OrderReplacedMessage orderReplacedMessage = new OrderReplacedMessage();

    private final ReplaceRejectedMessage replaceRejectedMessage = new ReplaceRejectedMessage();

    private final OrderExecutedMessage orderExecutedMessage = new OrderExecutedMessage();

    private final OrderRestatedMessage orderRestatedMessage = new OrderRestatedMessage();

    private final SelfMatchPreventedMessage selfMatchPreventedMessage = new SelfMatchPreventedMessage();

    private final MassCancelAcceptedMessage massCancelAcceptedMessage = new MassCancelAcceptedMessage();

    private final MassCancelRejectedMessage massCancelRejectedMessage = new MassCancelRejectedMessage();

    private final MassCancelResultMessage massCancelResultMessage = new MassCancelResultMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.txse.txseequities.seed.rake.v1_5.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 105L) {
            tradingSessionStatusMessage.wrap(buffer, offset, end);
            return tradingSessionStatusMessage;
        }
        if (messageType == 115L) {
            defineSymbolMessage.wrap(buffer, offset, end);
            return defineSymbolMessage;
        }
        if (messageType == 121L) {
            symbolStatusMessage.wrap(buffer, offset, end);
            return symbolStatusMessage;
        }
        if (messageType == 73L) {
            limitOrderAcceptedMessage.wrap(buffer, offset, end);
            return limitOrderAcceptedMessage;
        }
        if (messageType == 85L) {
            limitOrderRejectedMessage.wrap(buffer, offset, end);
            return limitOrderRejectedMessage;
        }
        if (messageType == 68L) {
            marketOrderAcceptedMessage.wrap(buffer, offset, end);
            return marketOrderAcceptedMessage;
        }
        if (messageType == 84L) {
            marketOrderRejectedMessage.wrap(buffer, offset, end);
            return marketOrderRejectedMessage;
        }
        if (messageType == 88L) {
            orderCanceledMessage.wrap(buffer, offset, end);
            return orderCanceledMessage;
        }
        if (messageType == 87L) {
            cancelRejectedMessage.wrap(buffer, offset, end);
            return cancelRejectedMessage;
        }
        if (messageType == 89L) {
            orderModifiedMessage.wrap(buffer, offset, end);
            return orderModifiedMessage;
        }
        if (messageType == 78L) {
            modifyRejectedMessage.wrap(buffer, offset, end);
            return modifyRejectedMessage;
        }
        if (messageType == 74L) {
            orderReplacedMessage.wrap(buffer, offset, end);
            return orderReplacedMessage;
        }
        if (messageType == 75L) {
            replaceRejectedMessage.wrap(buffer, offset, end);
            return replaceRejectedMessage;
        }
        if (messageType == 69L) {
            orderExecutedMessage.wrap(buffer, offset, end);
            return orderExecutedMessage;
        }
        if (messageType == 70L) {
            orderRestatedMessage.wrap(buffer, offset, end);
            return orderRestatedMessage;
        }
        if (messageType == 90L) {
            selfMatchPreventedMessage.wrap(buffer, offset, end);
            return selfMatchPreventedMessage;
        }
        if (messageType == 79L) {
            massCancelAcceptedMessage.wrap(buffer, offset, end);
            return massCancelAcceptedMessage;
        }
        if (messageType == 80L) {
            massCancelRejectedMessage.wrap(buffer, offset, end);
            return massCancelRejectedMessage;
        }
        if (messageType == 81L) {
            massCancelResultMessage.wrap(buffer, offset, end);
            return massCancelResultMessage;
        }
        return null;
    }
}
