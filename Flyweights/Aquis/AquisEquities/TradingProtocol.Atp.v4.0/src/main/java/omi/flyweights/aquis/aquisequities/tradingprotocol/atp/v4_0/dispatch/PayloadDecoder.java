package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.dispatch;

import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.IcebergOrderRefreshMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.IoiAddMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.IoiFirmupMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.IoiInviteMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.LoginMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.LoginResponseMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.LogoutMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.OrderAddExtendedMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.OrderAddMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.OrderCancelMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.OrderModifyExtendedMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.OrderModifyMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.TradeBustMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.TradeCaptureMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.TradeCaptureResponseMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application.TradeMessage;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final LoginMessage loginMessage = new LoginMessage();

    private final LoginResponseMessage loginResponseMessage = new LoginResponseMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final OrderAddMessage orderAddMessage = new OrderAddMessage();

    private final OrderAddExtendedMessage orderAddExtendedMessage = new OrderAddExtendedMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderModifyMessage orderModifyMessage = new OrderModifyMessage();

    private final OrderModifyExtendedMessage orderModifyExtendedMessage = new OrderModifyExtendedMessage();

    private final IcebergOrderRefreshMessage icebergOrderRefreshMessage = new IcebergOrderRefreshMessage();

    private final TradeCaptureMessage tradeCaptureMessage = new TradeCaptureMessage();

    private final TradeCaptureResponseMessage tradeCaptureResponseMessage = new TradeCaptureResponseMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

    private final IoiAddMessage ioiAddMessage = new IoiAddMessage();

    private final IoiInviteMessage ioiInviteMessage = new IoiInviteMessage();

    private final IoiFirmupMessage ioiFirmupMessage = new IoiFirmupMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param msgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 1L) {
            loginMessage.wrap(buffer, offset, end);
            return loginMessage;
        }
        if (msgType == 2L) {
            loginResponseMessage.wrap(buffer, offset, end);
            return loginResponseMessage;
        }
        if (msgType == 4L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (msgType == 5L) {
            orderAddMessage.wrap(buffer, offset, end);
            return orderAddMessage;
        }
        if (msgType == 21L) {
            orderAddExtendedMessage.wrap(buffer, offset, end);
            return orderAddExtendedMessage;
        }
        if (msgType == 7L) {
            orderCancelMessage.wrap(buffer, offset, end);
            return orderCancelMessage;
        }
        if (msgType == 9L) {
            orderModifyMessage.wrap(buffer, offset, end);
            return orderModifyMessage;
        }
        if (msgType == 22L) {
            orderModifyExtendedMessage.wrap(buffer, offset, end);
            return orderModifyExtendedMessage;
        }
        if (msgType == 23L) {
            icebergOrderRefreshMessage.wrap(buffer, offset, end);
            return icebergOrderRefreshMessage;
        }
        if (msgType == 17L) {
            tradeCaptureMessage.wrap(buffer, offset, end);
            return tradeCaptureMessage;
        }
        if (msgType == 18L) {
            tradeCaptureResponseMessage.wrap(buffer, offset, end);
            return tradeCaptureResponseMessage;
        }
        if (msgType == 11L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (msgType == 12L) {
            tradeBustMessage.wrap(buffer, offset, end);
            return tradeBustMessage;
        }
        if (msgType == 27L) {
            ioiAddMessage.wrap(buffer, offset, end);
            return ioiAddMessage;
        }
        if (msgType == 28L) {
            ioiInviteMessage.wrap(buffer, offset, end);
            return ioiInviteMessage;
        }
        if (msgType == 29L) {
            ioiFirmupMessage.wrap(buffer, offset, end);
            return ioiFirmupMessage;
        }
        return null;
    }
}
