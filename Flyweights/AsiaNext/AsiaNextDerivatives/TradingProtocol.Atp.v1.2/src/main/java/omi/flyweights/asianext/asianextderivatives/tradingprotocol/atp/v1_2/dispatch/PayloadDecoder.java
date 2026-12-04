package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.dispatch;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LoginMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LoginResponseMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LogoutMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderAddExtendedMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderAddMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderCancelMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderModifyExtendedMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderModifyMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteAddMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteCancelMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteModifyMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteRequestMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteRequestNotificationMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.TradeBustMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.TradeMessage;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;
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

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

    private final QuoteRequestNotificationMessage quoteRequestNotificationMessage = new QuoteRequestNotificationMessage();

    private final QuoteAddMessage quoteAddMessage = new QuoteAddMessage();

    private final QuoteModifyMessage quoteModifyMessage = new QuoteModifyMessage();

    private final QuoteCancelMessage quoteCancelMessage = new QuoteCancelMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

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
     * @throws omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.DecodeException when the bytes are too few for the message selected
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
        if (msgType == 30L) {
            quoteRequestMessage.wrap(buffer, offset, end);
            return quoteRequestMessage;
        }
        if (msgType == 31L) {
            quoteRequestNotificationMessage.wrap(buffer, offset, end);
            return quoteRequestNotificationMessage;
        }
        if (msgType == 13L) {
            quoteAddMessage.wrap(buffer, offset, end);
            return quoteAddMessage;
        }
        if (msgType == 14L) {
            quoteModifyMessage.wrap(buffer, offset, end);
            return quoteModifyMessage;
        }
        if (msgType == 15L) {
            quoteCancelMessage.wrap(buffer, offset, end);
            return quoteCancelMessage;
        }
        if (msgType == 11L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (msgType == 12L) {
            tradeBustMessage.wrap(buffer, offset, end);
            return tradeBustMessage;
        }
        return null;
    }
}
