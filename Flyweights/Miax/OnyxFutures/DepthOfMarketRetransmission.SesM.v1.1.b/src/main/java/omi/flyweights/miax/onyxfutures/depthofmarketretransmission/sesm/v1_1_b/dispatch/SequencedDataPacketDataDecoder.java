package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.dispatch;

import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.AddOrderMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.AnticipatedOpeningPriceMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.ComplexInstrumentDefinitionMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.DeleteOrderMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.InstrumentClearMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.InstrumentTradingStatusNotificationMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.ModifyOrderMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.OpenInterestUpdateMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.OrderExecutionMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.SettlementPriceUpdateMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.SimpleInstrumentDefinitionMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.SystemStateMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.TotalVolumeUpdateMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.messages.application.TradeCancelMessage;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Data selects by Message Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class SequencedDataPacketDataDecoder {

    private final SimpleInstrumentDefinitionMessage simpleInstrumentDefinitionMessage = new SimpleInstrumentDefinitionMessage();

    private final ComplexInstrumentDefinitionMessage complexInstrumentDefinitionMessage = new ComplexInstrumentDefinitionMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final InstrumentTradingStatusNotificationMessage instrumentTradingStatusNotificationMessage = new InstrumentTradingStatusNotificationMessage();

    private final AnticipatedOpeningPriceMessage anticipatedOpeningPriceMessage = new AnticipatedOpeningPriceMessage();

    private final SettlementPriceUpdateMessage settlementPriceUpdateMessage = new SettlementPriceUpdateMessage();

    private final OpenInterestUpdateMessage openInterestUpdateMessage = new OpenInterestUpdateMessage();

    private final TotalVolumeUpdateMessage totalVolumeUpdateMessage = new TotalVolumeUpdateMessage();

    private final InstrumentClearMessage instrumentClearMessage = new InstrumentClearMessage();

    private final AddOrderMessage addOrderMessage = new AddOrderMessage();

    private final ModifyOrderMessage modifyOrderMessage = new ModifyOrderMessage();

    private final DeleteOrderMessage deleteOrderMessage = new DeleteOrderMessage();

    private final OrderExecutionMessage orderExecutionMessage = new OrderExecutionMessage();

    private final TradeCancelMessage tradeCancelMessage = new TradeCancelMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public SequencedDataPacketDataDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param messageType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            simpleInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return simpleInstrumentDefinitionMessage;
        }
        if (messageType == 2L) {
            complexInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return complexInstrumentDefinitionMessage;
        }
        if (messageType == 3L) {
            systemStateMessage.wrap(buffer, offset, end);
            return systemStateMessage;
        }
        if (messageType == 4L) {
            instrumentTradingStatusNotificationMessage.wrap(buffer, offset, end);
            return instrumentTradingStatusNotificationMessage;
        }
        if (messageType == 5L) {
            anticipatedOpeningPriceMessage.wrap(buffer, offset, end);
            return anticipatedOpeningPriceMessage;
        }
        if (messageType == 6L) {
            settlementPriceUpdateMessage.wrap(buffer, offset, end);
            return settlementPriceUpdateMessage;
        }
        if (messageType == 7L) {
            openInterestUpdateMessage.wrap(buffer, offset, end);
            return openInterestUpdateMessage;
        }
        if (messageType == 8L) {
            totalVolumeUpdateMessage.wrap(buffer, offset, end);
            return totalVolumeUpdateMessage;
        }
        if (messageType == 9L) {
            instrumentClearMessage.wrap(buffer, offset, end);
            return instrumentClearMessage;
        }
        if (messageType == 10L) {
            addOrderMessage.wrap(buffer, offset, end);
            return addOrderMessage;
        }
        if (messageType == 11L) {
            modifyOrderMessage.wrap(buffer, offset, end);
            return modifyOrderMessage;
        }
        if (messageType == 12L) {
            deleteOrderMessage.wrap(buffer, offset, end);
            return deleteOrderMessage;
        }
        if (messageType == 13L) {
            orderExecutionMessage.wrap(buffer, offset, end);
            return orderExecutionMessage;
        }
        if (messageType == 14L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        return null;
    }
}
