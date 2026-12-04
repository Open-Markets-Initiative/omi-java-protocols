package omi.aquis.aquisequities.tradingprotocol.atp.v4_5.dispatch;

import java.util.Optional;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.Heartbeat;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.IcebergOrderRefreshMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.IoiAddMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.IoiFirmupMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.IoiInviteMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.LoginMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.LoginResponseMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.LogoutMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.LogoutRequestMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.OrderAddExtendedMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.OrderAddMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.OrderCancelMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.OrderModifyExtendedMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.OrderModifyMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.TradeBustMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.TradeCaptureMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.TradeCaptureResponseMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application.TradeMessage;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Message;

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
            message = new Heartbeat();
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
        } else if (msgType == 23L) {
            message = new IcebergOrderRefreshMessage();
        } else if (msgType == 17L) {
            message = new TradeCaptureMessage();
        } else if (msgType == 18L) {
            message = new TradeCaptureResponseMessage();
        } else if (msgType == 11L) {
            message = new TradeMessage();
        } else if (msgType == 12L) {
            message = new TradeBustMessage();
        } else if (msgType == 27L) {
            message = new IoiAddMessage();
        } else if (msgType == 28L) {
            message = new IoiInviteMessage();
        } else if (msgType == 29L) {
            message = new IoiFirmupMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
