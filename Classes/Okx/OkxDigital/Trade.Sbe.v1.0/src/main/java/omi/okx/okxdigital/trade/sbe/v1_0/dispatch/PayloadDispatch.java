package omi.okx.okxdigital.trade.sbe.v1_0.dispatch;

import java.util.Optional;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.AmendOrderMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.AmendOrderResponseMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.AmendOrdersMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.AmendOrdersResponseMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.CancelOrderMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.CancelOrderResponseMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.CancelOrdersMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.CancelOrdersResponseMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.PlaceOrderMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.PlaceOrderResponseMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.PlaceOrdersMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.messages.application.PlaceOrdersResponseMessage;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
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
        if (templateId == 1L) {
            message = new PlaceOrderMessage();
        } else if (templateId == 2L) {
            message = new PlaceOrderResponseMessage();
        } else if (templateId == 3L) {
            message = new PlaceOrdersMessage();
        } else if (templateId == 4L) {
            message = new PlaceOrdersResponseMessage();
        } else if (templateId == 5L) {
            message = new AmendOrderMessage();
        } else if (templateId == 6L) {
            message = new AmendOrderResponseMessage();
        } else if (templateId == 7L) {
            message = new AmendOrdersMessage();
        } else if (templateId == 8L) {
            message = new AmendOrdersResponseMessage();
        } else if (templateId == 9L) {
            message = new CancelOrderMessage();
        } else if (templateId == 10L) {
            message = new CancelOrderResponseMessage();
        } else if (templateId == 11L) {
            message = new CancelOrdersMessage();
        } else if (templateId == 12L) {
            message = new CancelOrdersResponseMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
