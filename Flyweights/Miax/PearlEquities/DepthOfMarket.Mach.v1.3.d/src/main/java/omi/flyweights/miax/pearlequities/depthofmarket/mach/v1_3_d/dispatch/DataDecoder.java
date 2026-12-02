package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.dispatch;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.AddOrderMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.DeleteOrderMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.ModifyOrderMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.OrderExecutionMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.SecurityTradingStatusNotificationMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.SymbolClearMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.SymbolUpdateMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.SystemStateMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.SystemTimeMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.TradeCancelMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application.TradeMessage;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class DataDecoder {

    private final SystemTimeMessage systemTimeMessage = new SystemTimeMessage();

    private final SymbolUpdateMessage symbolUpdateMessage = new SymbolUpdateMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final SecurityTradingStatusNotificationMessage securityTradingStatusNotificationMessage = new SecurityTradingStatusNotificationMessage();

    private final SymbolClearMessage symbolClearMessage = new SymbolClearMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public DataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 49L) {
            systemTimeMessage.wrap(buffer, offset, end);
            return systemTimeMessage;
        }
        if (messageType == 1L) {
            symbolUpdateMessage.wrap(buffer, offset, end);
            return symbolUpdateMessage;
        }
        if (messageType == 83L) {
            systemStateMessage.wrap(buffer, offset, end);
            return systemStateMessage;
        }
        if (messageType == 4L) {
            securityTradingStatusNotificationMessage.wrap(buffer, offset, end);
            return securityTradingStatusNotificationMessage;
        }
        if (messageType == 5L) {
            symbolClearMessage.wrap(buffer, offset, end);
            return symbolClearMessage;
        }
        if (messageType == 20L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 21L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 23L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 24L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        if (messageType == 10L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (messageType == 11L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        return null;
    }
}
