package omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.dispatch;

import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.OrderAddMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.OrderCancelMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.OrderModifyMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.SecurityDefinitionFuturesMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.SecurityDefinitionMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.SecurityDefinitionOptionsMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.SecurityStatusMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.SequenceNumberResetMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.TickTableDataMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.TradeBustMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application.TradeMessage;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final SequenceNumberResetMessage sequenceNumberResetMessage = new SequenceNumberResetMessage();

    private final OrderAddMessage orderAddMessage = new OrderAddMessage();

    private final OrderCancelMessage orderCancelMessage = new OrderCancelMessage();

    private final OrderModifyMessage orderModifyMessage = new OrderModifyMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final TradeBustMessage tradeBustMessage = new TradeBustMessage();

    private final TickTableDataMessage tickTableDataMessage = new TickTableDataMessage();

    private final SecurityDefinitionMessage securityDefinitionMessage = new SecurityDefinitionMessage();

    private final SecurityDefinitionFuturesMessage securityDefinitionFuturesMessage = new SecurityDefinitionFuturesMessage();

    private final SecurityDefinitionOptionsMessage securityDefinitionOptionsMessage = new SecurityDefinitionOptionsMessage();

    private final SecurityStatusMessage securityStatusMessage = new SecurityStatusMessage();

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
     * @throws omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long msgType, DirectBuffer buffer, int offset, int end) {
        if (msgType == 29L) {
            sequenceNumberResetMessage.wrap(buffer, offset, end);
            return sequenceNumberResetMessage;
        }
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
        if (msgType == 30L) {
            securityDefinitionFuturesMessage.wrap(buffer, offset, end);
            return securityDefinitionFuturesMessage;
        }
        if (msgType == 32L) {
            securityDefinitionOptionsMessage.wrap(buffer, offset, end);
            return securityDefinitionOptionsMessage;
        }
        if (msgType == 9L) {
            securityStatusMessage.wrap(buffer, offset, end);
            return securityStatusMessage;
        }
        return null;
    }
}
