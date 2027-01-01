package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.dispatch;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.AmendOrderRejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.AmendOrderRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.AmendOrderResponseMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.CancelOrderByIdRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.CancelOrderRejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.CancelOrderRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.CancelOrderResponseMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.GapFillMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.GetMassQuoteMmpStatusRejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.GetMassQuoteMmpStatusRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.GetMassQuoteMmpStatusResponseMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.GetOrdersMmpStatusRejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.GetOrdersMmpStatusRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.GetOrdersMmpStatusResponseMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.HeartbeatMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.LoggedOutMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.LogonConfMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.LogonMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.LogoutMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassCancelRejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassCancelRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassCancelResponseMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassQuoteCancelRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassQuoteMmpTriggeredMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassQuoteMmpUnfrozenMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassQuoteOrdersPlacedMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassQuoteRejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassQuoteRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.MassQuoteResponseMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.NewOrderRejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.NewOrderRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.NewOrderResponseMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.OrderFilledMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.OrderPlacedMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.OrdersCanceledMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.OrdersMmpTriggeredMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.OrdersMmpUnfrozenMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.RejectMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.ResendRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.messages.application.TestRequestMessage;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonConfMessage logonConfMessage = new LogonConfMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final LoggedOutMessage loggedOutMessage = new LoggedOutMessage();

    private final HeartbeatMessage heartbeatMessage = new HeartbeatMessage();

    private final TestRequestMessage testRequestMessage = new TestRequestMessage();

    private final ResendRequestMessage resendRequestMessage = new ResendRequestMessage();

    private final GapFillMessage gapFillMessage = new GapFillMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final NewOrderRequestMessage newOrderRequestMessage = new NewOrderRequestMessage();

    private final AmendOrderRequestMessage amendOrderRequestMessage = new AmendOrderRequestMessage();

    private final CancelOrderRequestMessage cancelOrderRequestMessage = new CancelOrderRequestMessage();

    private final CancelOrderByIdRequestMessage cancelOrderByIdRequestMessage = new CancelOrderByIdRequestMessage();

    private final MassQuoteRequestMessage massQuoteRequestMessage = new MassQuoteRequestMessage();

    private final MassCancelRequestMessage massCancelRequestMessage = new MassCancelRequestMessage();

    private final MassQuoteCancelRequestMessage massQuoteCancelRequestMessage = new MassQuoteCancelRequestMessage();

    private final GetMassQuoteMmpStatusRequestMessage getMassQuoteMmpStatusRequestMessage = new GetMassQuoteMmpStatusRequestMessage();

    private final GetOrdersMmpStatusRequestMessage getOrdersMmpStatusRequestMessage = new GetOrdersMmpStatusRequestMessage();

    private final NewOrderResponseMessage newOrderResponseMessage = new NewOrderResponseMessage();

    private final NewOrderRejectMessage newOrderRejectMessage = new NewOrderRejectMessage();

    private final AmendOrderResponseMessage amendOrderResponseMessage = new AmendOrderResponseMessage();

    private final AmendOrderRejectMessage amendOrderRejectMessage = new AmendOrderRejectMessage();

    private final CancelOrderResponseMessage cancelOrderResponseMessage = new CancelOrderResponseMessage();

    private final CancelOrderRejectMessage cancelOrderRejectMessage = new CancelOrderRejectMessage();

    private final MassQuoteResponseMessage massQuoteResponseMessage = new MassQuoteResponseMessage();

    private final MassQuoteRejectMessage massQuoteRejectMessage = new MassQuoteRejectMessage();

    private final MassCancelResponseMessage massCancelResponseMessage = new MassCancelResponseMessage();

    private final MassCancelRejectMessage massCancelRejectMessage = new MassCancelRejectMessage();

    private final GetMassQuoteMmpStatusResponseMessage getMassQuoteMmpStatusResponseMessage = new GetMassQuoteMmpStatusResponseMessage();

    private final GetMassQuoteMmpStatusRejectMessage getMassQuoteMmpStatusRejectMessage = new GetMassQuoteMmpStatusRejectMessage();

    private final GetOrdersMmpStatusResponseMessage getOrdersMmpStatusResponseMessage = new GetOrdersMmpStatusResponseMessage();

    private final GetOrdersMmpStatusRejectMessage getOrdersMmpStatusRejectMessage = new GetOrdersMmpStatusRejectMessage();

    private final OrderFilledMessage orderFilledMessage = new OrderFilledMessage();

    private final OrdersCanceledMessage ordersCanceledMessage = new OrdersCanceledMessage();

    private final OrderPlacedMessage orderPlacedMessage = new OrderPlacedMessage();

    private final MassQuoteOrdersPlacedMessage massQuoteOrdersPlacedMessage = new MassQuoteOrdersPlacedMessage();

    private final MassQuoteMmpTriggeredMessage massQuoteMmpTriggeredMessage = new MassQuoteMmpTriggeredMessage();

    private final OrdersMmpTriggeredMessage ordersMmpTriggeredMessage = new OrdersMmpTriggeredMessage();

    private final MassQuoteMmpUnfrozenMessage massQuoteMmpUnfrozenMessage = new MassQuoteMmpUnfrozenMessage();

    private final OrdersMmpUnfrozenMessage ordersMmpUnfrozenMessage = new OrdersMmpUnfrozenMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (templateId == 2L) {
            logonConfMessage.wrap(buffer, offset, end);
            return logonConfMessage;
        }
        if (templateId == 4L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (templateId == 5L) {
            loggedOutMessage.wrap(buffer, offset, end);
            return loggedOutMessage;
        }
        if (templateId == 10L) {
            heartbeatMessage.wrap(buffer, offset, end);
            return heartbeatMessage;
        }
        if (templateId == 11L) {
            testRequestMessage.wrap(buffer, offset, end);
            return testRequestMessage;
        }
        if (templateId == 20L) {
            resendRequestMessage.wrap(buffer, offset, end);
            return resendRequestMessage;
        }
        if (templateId == 21L) {
            gapFillMessage.wrap(buffer, offset, end);
            return gapFillMessage;
        }
        if (templateId == 30L) {
            rejectMessage.wrap(buffer, offset, end);
            return rejectMessage;
        }
        if (templateId == 100L) {
            newOrderRequestMessage.wrap(buffer, offset, end);
            return newOrderRequestMessage;
        }
        if (templateId == 110L) {
            amendOrderRequestMessage.wrap(buffer, offset, end);
            return amendOrderRequestMessage;
        }
        if (templateId == 120L) {
            cancelOrderRequestMessage.wrap(buffer, offset, end);
            return cancelOrderRequestMessage;
        }
        if (templateId == 125L) {
            cancelOrderByIdRequestMessage.wrap(buffer, offset, end);
            return cancelOrderByIdRequestMessage;
        }
        if (templateId == 130L) {
            massQuoteRequestMessage.wrap(buffer, offset, end);
            return massQuoteRequestMessage;
        }
        if (templateId == 140L) {
            massCancelRequestMessage.wrap(buffer, offset, end);
            return massCancelRequestMessage;
        }
        if (templateId == 145L) {
            massQuoteCancelRequestMessage.wrap(buffer, offset, end);
            return massQuoteCancelRequestMessage;
        }
        if (templateId == 155L) {
            getMassQuoteMmpStatusRequestMessage.wrap(buffer, offset, end);
            return getMassQuoteMmpStatusRequestMessage;
        }
        if (templateId == 156L) {
            getOrdersMmpStatusRequestMessage.wrap(buffer, offset, end);
            return getOrdersMmpStatusRequestMessage;
        }
        if (templateId == 200L) {
            newOrderResponseMessage.wrap(buffer, offset, end);
            return newOrderResponseMessage;
        }
        if (templateId == 202L) {
            newOrderRejectMessage.wrap(buffer, offset, end);
            return newOrderRejectMessage;
        }
        if (templateId == 210L) {
            amendOrderResponseMessage.wrap(buffer, offset, end);
            return amendOrderResponseMessage;
        }
        if (templateId == 212L) {
            amendOrderRejectMessage.wrap(buffer, offset, end);
            return amendOrderRejectMessage;
        }
        if (templateId == 220L) {
            cancelOrderResponseMessage.wrap(buffer, offset, end);
            return cancelOrderResponseMessage;
        }
        if (templateId == 222L) {
            cancelOrderRejectMessage.wrap(buffer, offset, end);
            return cancelOrderRejectMessage;
        }
        if (templateId == 230L) {
            massQuoteResponseMessage.wrap(buffer, offset, end);
            return massQuoteResponseMessage;
        }
        if (templateId == 232L) {
            massQuoteRejectMessage.wrap(buffer, offset, end);
            return massQuoteRejectMessage;
        }
        if (templateId == 240L) {
            massCancelResponseMessage.wrap(buffer, offset, end);
            return massCancelResponseMessage;
        }
        if (templateId == 242L) {
            massCancelRejectMessage.wrap(buffer, offset, end);
            return massCancelRejectMessage;
        }
        if (templateId == 280L) {
            getMassQuoteMmpStatusResponseMessage.wrap(buffer, offset, end);
            return getMassQuoteMmpStatusResponseMessage;
        }
        if (templateId == 281L) {
            getMassQuoteMmpStatusRejectMessage.wrap(buffer, offset, end);
            return getMassQuoteMmpStatusRejectMessage;
        }
        if (templateId == 282L) {
            getOrdersMmpStatusResponseMessage.wrap(buffer, offset, end);
            return getOrdersMmpStatusResponseMessage;
        }
        if (templateId == 283L) {
            getOrdersMmpStatusRejectMessage.wrap(buffer, offset, end);
            return getOrdersMmpStatusRejectMessage;
        }
        if (templateId == 300L) {
            orderFilledMessage.wrap(buffer, offset, end);
            return orderFilledMessage;
        }
        if (templateId == 310L) {
            ordersCanceledMessage.wrap(buffer, offset, end);
            return ordersCanceledMessage;
        }
        if (templateId == 312L) {
            orderPlacedMessage.wrap(buffer, offset, end);
            return orderPlacedMessage;
        }
        if (templateId == 314L) {
            massQuoteOrdersPlacedMessage.wrap(buffer, offset, end);
            return massQuoteOrdersPlacedMessage;
        }
        if (templateId == 320L) {
            massQuoteMmpTriggeredMessage.wrap(buffer, offset, end);
            return massQuoteMmpTriggeredMessage;
        }
        if (templateId == 322L) {
            ordersMmpTriggeredMessage.wrap(buffer, offset, end);
            return ordersMmpTriggeredMessage;
        }
        if (templateId == 324L) {
            massQuoteMmpUnfrozenMessage.wrap(buffer, offset, end);
            return massQuoteMmpUnfrozenMessage;
        }
        if (templateId == 326L) {
            ordersMmpUnfrozenMessage.wrap(buffer, offset, end);
            return ordersMmpUnfrozenMessage;
        }
        return null;
    }
}
