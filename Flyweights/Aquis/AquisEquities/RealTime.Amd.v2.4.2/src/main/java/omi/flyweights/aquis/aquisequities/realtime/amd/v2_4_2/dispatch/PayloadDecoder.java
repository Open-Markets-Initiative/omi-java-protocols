package omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.dispatch;

import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.AodUpdateMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.MacUpdateMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.OrderAddMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.OrderCancelMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.OrderModifyMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.SecurityDefinitionMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.SecurityStatusMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.TickTableDataMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.TradeBustMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.messages.application.TradeMessage;
import omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final OrderAddMessage orderAddMessage = new OrderAddMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderModifyMessage orderModifyMessage = new OrderModifyMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

    private final TickTableDataMessage tickTableDataMessage = new TickTableDataMessage();

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

    private final AodUpdateMessage aodUpdateMessage = new AodUpdateMessage();

    private final MacUpdateMessage macUpdateMessage = new MacUpdateMessage();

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
     * @throws omi.flyweights.aquis.aquisequities.realtime.amd.v2_4_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 2L) {
            orderAddMessage.wrap(buffer, offset, end);
            return orderAddMessage;
        }
        if (msgType == 3L) {
            orderCancelMessage.wrap(buffer, offset, end);
            return orderCancelMessage;
        }
        if (msgType == 4L) {
            orderModifyMessage.wrap(buffer, offset, end);
            return orderModifyMessage;
        }
        if (msgType == 5L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (msgType == 6L) {
            tradeBustMessage.wrap(buffer, offset, end);
            return tradeBustMessage;
        }
        if (msgType == 7L) {
            tickTableDataMessage.wrap(buffer, offset, end);
            return tickTableDataMessage;
        }
        if (msgType == 8L) {
            securityDefinitionMessage.wrap(buffer, offset, end);
            return securityDefinitionMessage;
        }
        if (msgType == 9L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        if (msgType == 17L) {
            aodUpdateMessage.wrap(buffer, offset, end);
            return aodUpdateMessage;
        }
        if (msgType == 16L) {
            macUpdateMessage.wrap(buffer, offset, end);
            return macUpdateMessage;
        }
        return null;
    }
}
