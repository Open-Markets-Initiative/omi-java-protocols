package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.dispatch;

import java.util.Optional;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.HeartbeatMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LoginMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LoginResponseMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LogoutMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LogoutRequestMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderAddExtendedMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderAddMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderCancelMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderModifyExtendedMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderModifyMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteAddMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteCancelMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteModifyMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteRequestMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteRequestNotificationMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.TradeBustMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.TradeMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

/**
 * Selects the message a Payload branch holds by its Msg Type.
 *
 * <p>Messages it may select that this library does not decode: OrderAddResponseMessage, OrderCancelResponseMessage, OrderModifyResponseMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Msg Type selects.
     *
     * @param msgType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long msgType, byte[] data, int offset, int end) {
        Message message;
        if (msgType == 1L) {
            message = new LoginMessage();
        } else if (msgType == 2L) {
            message = new LoginResponseMessage();
        } else if (msgType == 0L) {
            message = new HeartbeatMessage();
        } else if (msgType == 3L) {
            message = new LogoutRequestMessage();
        } else if (msgType == 4L) {
            message = new LogoutMessage();
        } else if (msgType == 5L) {
            message = new OrderAddMessage();
        } else if (msgType == 21L) {
            message = new OrderAddExtendedMessage();
        } else if (msgType == 7L) {
            message = new OrderCancelMessage();
        } else if (msgType == 9L) {
            message = new OrderModifyMessage();
        } else if (msgType == 22L) {
            message = new OrderModifyExtendedMessage();
        } else if (msgType == 30L) {
            message = new QuoteRequestMessage();
        } else if (msgType == 31L) {
            message = new QuoteRequestNotificationMessage();
        } else if (msgType == 13L) {
            message = new QuoteAddMessage();
        } else if (msgType == 14L) {
            message = new QuoteModifyMessage();
        } else if (msgType == 15L) {
            message = new QuoteCancelMessage();
        } else if (msgType == 11L) {
            message = new TradeMessage();
        } else if (msgType == 12L) {
            message = new TradeBustMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
