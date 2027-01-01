package omi.coinbase.deribit.ordersapi.sbe.v1_5_25.dispatch;

import java.util.Optional;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.AmendOrderRejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.AmendOrderRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.CancelOrderByIdRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.CancelOrderRejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.CancelOrderRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.GapFillMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.GetMassQuoteMmpStatusRejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.GetMassQuoteMmpStatusRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.GetMassQuoteMmpStatusResponseMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.GetOrdersMmpStatusRejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.GetOrdersMmpStatusRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.GetOrdersMmpStatusResponseMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.HeartbeatMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.LoggedOutMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.LogonConfMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.LogoutMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassCancelRejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassCancelRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassCancelResponseMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassQuoteCancelRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassQuoteFillsContinuedMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassQuoteMmpTriggeredMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassQuoteMmpUnfrozenMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassQuoteRejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.MassQuoteRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.NewOrderRejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.NewOrderRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.OrderFilledMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.OrderFillsContinuedMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.OrdersMmpTriggeredMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.OrdersMmpUnfrozenMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.PositionMovedMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.RejectMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.ResendRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application.TestRequestMessage;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: LogonMessage, NewOrderResponseMessage, AmendOrderResponseMessage, CancelOrderResponseMessage, MassQuoteResponseMessage, OrdersCanceledMessage, OrderPlacedMessage, MassQuoteOrdersPlacedMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 2L) {
            message = new LogonConfMessage();
        } else if (templateId == 4L) {
            message = new LogoutMessage();
        } else if (templateId == 5L) {
            message = new LoggedOutMessage();
        } else if (templateId == 10L) {
            message = new HeartbeatMessage();
        } else if (templateId == 11L) {
            message = new TestRequestMessage();
        } else if (templateId == 20L) {
            message = new ResendRequestMessage();
        } else if (templateId == 21L) {
            message = new GapFillMessage();
        } else if (templateId == 30L) {
            message = new RejectMessage();
        } else if (templateId == 100L) {
            message = new NewOrderRequestMessage();
        } else if (templateId == 110L) {
            message = new AmendOrderRequestMessage();
        } else if (templateId == 120L) {
            message = new CancelOrderRequestMessage();
        } else if (templateId == 125L) {
            message = new CancelOrderByIdRequestMessage();
        } else if (templateId == 130L) {
            message = new MassQuoteRequestMessage();
        } else if (templateId == 140L) {
            message = new MassCancelRequestMessage();
        } else if (templateId == 145L) {
            message = new MassQuoteCancelRequestMessage();
        } else if (templateId == 155L) {
            message = new GetMassQuoteMmpStatusRequestMessage();
        } else if (templateId == 156L) {
            message = new GetOrdersMmpStatusRequestMessage();
        } else if (templateId == 202L) {
            message = new NewOrderRejectMessage();
        } else if (templateId == 212L) {
            message = new AmendOrderRejectMessage();
        } else if (templateId == 222L) {
            message = new CancelOrderRejectMessage();
        } else if (templateId == 232L) {
            message = new MassQuoteRejectMessage();
        } else if (templateId == 240L) {
            message = new MassCancelResponseMessage();
        } else if (templateId == 242L) {
            message = new MassCancelRejectMessage();
        } else if (templateId == 280L) {
            message = new GetMassQuoteMmpStatusResponseMessage();
        } else if (templateId == 281L) {
            message = new GetMassQuoteMmpStatusRejectMessage();
        } else if (templateId == 282L) {
            message = new GetOrdersMmpStatusResponseMessage();
        } else if (templateId == 283L) {
            message = new GetOrdersMmpStatusRejectMessage();
        } else if (templateId == 300L) {
            message = new OrderFilledMessage();
        } else if (templateId == 316L) {
            message = new OrderFillsContinuedMessage();
        } else if (templateId == 318L) {
            message = new MassQuoteFillsContinuedMessage();
        } else if (templateId == 320L) {
            message = new MassQuoteMmpTriggeredMessage();
        } else if (templateId == 322L) {
            message = new OrdersMmpTriggeredMessage();
        } else if (templateId == 324L) {
            message = new MassQuoteMmpUnfrozenMessage();
        } else if (templateId == 326L) {
            message = new OrdersMmpUnfrozenMessage();
        } else if (templateId == 330L) {
            message = new PositionMovedMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
