package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.dispatch;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.CancelOrderMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.CancelOrderRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.EventResendCompleteMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.EventResendRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.EventResendRequestMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.InstrumentInfoMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.InstrumentInfoRequestMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.LastExecIdMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.LastExecIdRequestMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.MassCancelOrderAckMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.MassCancelOrderMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.MassCancelOrderRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.NewIocOrderMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.NewOrderMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.ObsoleteStreamOrderMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.OrderCanceledMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.OrderEnteredMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.OrderFilledMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.OrderRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.OrderReplacedMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.PingMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.PongMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.ReplaceOrderMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.ResetOptionsFillProtectionAckMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.ResetOptionsFillProtectionMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.ResetOptionsFillProtectionRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.SetAccountMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.SetAckMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.SetTraderMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.SpreadOrderFilledMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.UnlockTradingAckMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.UnlockTradingMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application.UnlockTradingRejectMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Order Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class OrderPayloadDecoder {

    private final PingMessage pingMessage = new PingMessage();

    private final PongMessage pongMessage = new PongMessage();

    private final InstrumentInfoRequestMessage instrumentInfoRequestMessage = new InstrumentInfoRequestMessage();

    private final InstrumentInfoMessage instrumentInfoMessage = new InstrumentInfoMessage();

    private final SetAccountMessage setAccountMessage = new SetAccountMessage();

    private final SetTraderMessage setTraderMessage = new SetTraderMessage();

    private final SetAckMessage setAckMessage = new SetAckMessage();

    private final NewOrderMessage newOrderMessage = new NewOrderMessage();

    private final NewIocOrderMessage newIocOrderMessage = new NewIocOrderMessage();

    private final OrderEnteredMessage orderEnteredMessage = new OrderEnteredMessage();

    private final ReplaceOrderMessage replaceOrderMessage = new ReplaceOrderMessage();

    private final ObsoleteStreamOrderMessage obsoleteStreamOrderMessage = new ObsoleteStreamOrderMessage();

    private final OrderRejectMessage orderRejectMessage = new OrderRejectMessage();

    private final OrderReplacedMessage orderReplacedMessage = new OrderReplacedMessage();

    private final CancelOrderMessage cancelOrderMessage = new CancelOrderMessage();

    private final OrderCanceledMessage orderCanceledMessage = new OrderCanceledMessage();

    private final CancelOrderRejectMessage cancelOrderRejectMessage = new CancelOrderRejectMessage();

    private final MassCancelOrderMessage massCancelOrderMessage = new MassCancelOrderMessage();

    private final MassCancelOrderAckMessage massCancelOrderAckMessage = new MassCancelOrderAckMessage();

    private final MassCancelOrderRejectMessage massCancelOrderRejectMessage = new MassCancelOrderRejectMessage();

    private final UnlockTradingMessage unlockTradingMessage = new UnlockTradingMessage();

    private final UnlockTradingAckMessage unlockTradingAckMessage = new UnlockTradingAckMessage();

    private final UnlockTradingRejectMessage unlockTradingRejectMessage = new UnlockTradingRejectMessage();

    private final OrderFilledMessage orderFilledMessage = new OrderFilledMessage();

    private final SpreadOrderFilledMessage spreadOrderFilledMessage = new SpreadOrderFilledMessage();

    private final LastExecIdRequestMessage lastExecIdRequestMessage = new LastExecIdRequestMessage();

    private final LastExecIdMessage lastExecIdMessage = new LastExecIdMessage();

    private final EventResendRequestMessage eventResendRequestMessage = new EventResendRequestMessage();

    private final EventResendCompleteMessage eventResendCompleteMessage = new EventResendCompleteMessage();

    private final EventResendRejectMessage eventResendRejectMessage = new EventResendRejectMessage();

    private final ResetOptionsFillProtectionMessage resetOptionsFillProtectionMessage = new ResetOptionsFillProtectionMessage();

    private final ResetOptionsFillProtectionAckMessage resetOptionsFillProtectionAckMessage = new ResetOptionsFillProtectionAckMessage();

    private final ResetOptionsFillProtectionRejectMessage resetOptionsFillProtectionRejectMessage = new ResetOptionsFillProtectionRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public OrderPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 102L) {
            pingMessage.wrap(buffer, offset, end);
            return pingMessage;
        }
        if (templateId == 202L) {
            pongMessage.wrap(buffer, offset, end);
            return pongMessage;
        }
        if (templateId == 103L) {
            instrumentInfoRequestMessage.wrap(buffer, offset, end);
            return instrumentInfoRequestMessage;
        }
        if (templateId == 203L) {
            instrumentInfoMessage.wrap(buffer, offset, end);
            return instrumentInfoMessage;
        }
        if (templateId == 105L) {
            setAccountMessage.wrap(buffer, offset, end);
            return setAccountMessage;
        }
        if (templateId == 106L) {
            setTraderMessage.wrap(buffer, offset, end);
            return setTraderMessage;
        }
        if (templateId == 205L) {
            setAckMessage.wrap(buffer, offset, end);
            return setAckMessage;
        }
        if (templateId == 110L) {
            newOrderMessage.wrap(buffer, offset, end);
            return newOrderMessage;
        }
        if (templateId == 111L) {
            newIocOrderMessage.wrap(buffer, offset, end);
            return newIocOrderMessage;
        }
        if (templateId == 210L) {
            orderEnteredMessage.wrap(buffer, offset, end);
            return orderEnteredMessage;
        }
        if (templateId == 120L) {
            replaceOrderMessage.wrap(buffer, offset, end);
            return replaceOrderMessage;
        }
        if (templateId == 121L) {
            obsoleteStreamOrderMessage.wrap(buffer, offset, end);
            return obsoleteStreamOrderMessage;
        }
        if (templateId == 221L) {
            orderRejectMessage.wrap(buffer, offset, end);
            return orderRejectMessage;
        }
        if (templateId == 220L) {
            orderReplacedMessage.wrap(buffer, offset, end);
            return orderReplacedMessage;
        }
        if (templateId == 130L) {
            cancelOrderMessage.wrap(buffer, offset, end);
            return cancelOrderMessage;
        }
        if (templateId == 230L) {
            orderCanceledMessage.wrap(buffer, offset, end);
            return orderCanceledMessage;
        }
        if (templateId == 233L) {
            cancelOrderRejectMessage.wrap(buffer, offset, end);
            return cancelOrderRejectMessage;
        }
        if (templateId == 131L) {
            massCancelOrderMessage.wrap(buffer, offset, end);
            return massCancelOrderMessage;
        }
        if (templateId == 231L) {
            massCancelOrderAckMessage.wrap(buffer, offset, end);
            return massCancelOrderAckMessage;
        }
        if (templateId == 232L) {
            massCancelOrderRejectMessage.wrap(buffer, offset, end);
            return massCancelOrderRejectMessage;
        }
        if (templateId == 132L) {
            unlockTradingMessage.wrap(buffer, offset, end);
            return unlockTradingMessage;
        }
        if (templateId == 234L) {
            unlockTradingAckMessage.wrap(buffer, offset, end);
            return unlockTradingAckMessage;
        }
        if (templateId == 235L) {
            unlockTradingRejectMessage.wrap(buffer, offset, end);
            return unlockTradingRejectMessage;
        }
        if (templateId == 240L) {
            orderFilledMessage.wrap(buffer, offset, end);
            return orderFilledMessage;
        }
        if (templateId == 241L) {
            spreadOrderFilledMessage.wrap(buffer, offset, end);
            return spreadOrderFilledMessage;
        }
        if (templateId == 150L) {
            lastExecIdRequestMessage.wrap(buffer, offset, end);
            return lastExecIdRequestMessage;
        }
        if (templateId == 250L) {
            lastExecIdMessage.wrap(buffer, offset, end);
            return lastExecIdMessage;
        }
        if (templateId == 152L) {
            eventResendRequestMessage.wrap(buffer, offset, end);
            return eventResendRequestMessage;
        }
        if (templateId == 252L) {
            eventResendCompleteMessage.wrap(buffer, offset, end);
            return eventResendCompleteMessage;
        }
        if (templateId == 253L) {
            eventResendRejectMessage.wrap(buffer, offset, end);
            return eventResendRejectMessage;
        }
        if (templateId == 160L) {
            resetOptionsFillProtectionMessage.wrap(buffer, offset, end);
            return resetOptionsFillProtectionMessage;
        }
        if (templateId == 260L) {
            resetOptionsFillProtectionAckMessage.wrap(buffer, offset, end);
            return resetOptionsFillProtectionAckMessage;
        }
        if (templateId == 261L) {
            resetOptionsFillProtectionRejectMessage.wrap(buffer, offset, end);
            return resetOptionsFillProtectionRejectMessage;
        }
        return null;
    }
}
