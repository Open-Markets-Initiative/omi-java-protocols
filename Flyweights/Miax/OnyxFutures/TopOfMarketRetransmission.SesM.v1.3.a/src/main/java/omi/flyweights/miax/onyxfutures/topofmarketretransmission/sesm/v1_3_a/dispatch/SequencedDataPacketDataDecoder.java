package omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.dispatch;

import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.BestBidAndOfferMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.ComplexInstrumentDefinitionDeprecatedMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.ComplexInstrumentDefinitionMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.InstrumentTradingStatusNotificationMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.LastSaleMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.SimpleInstrumentDefinitionMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.SystemStateMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application.TradeCancelMessage;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.types.Message;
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

    private final ComplexInstrumentDefinitionDeprecatedMessage complexInstrumentDefinitionDeprecatedMessage = new ComplexInstrumentDefinitionDeprecatedMessage();

    private final SystemStateMessage systemStateMessage = new SystemStateMessage();

    private final InstrumentTradingStatusNotificationMessage instrumentTradingStatusNotificationMessage = new InstrumentTradingStatusNotificationMessage();

    private final BestBidAndOfferMessage bestBidAndOfferMessage = new BestBidAndOfferMessage();

    private final LastSaleMessage lastSaleMessage = new LastSaleMessage();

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
     * @throws omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long messageType, DirectBuffer buffer, int offset, int end) {
        if (messageType == 1L) {
            simpleInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return simpleInstrumentDefinitionMessage;
        }
        if (messageType == 17L) {
            complexInstrumentDefinitionMessage.wrap(buffer, offset, end);
            return complexInstrumentDefinitionMessage;
        }
        if (messageType == 2L) {
            complexInstrumentDefinitionDeprecatedMessage.wrap(buffer, offset, end);
            return complexInstrumentDefinitionDeprecatedMessage;
        }
        if (messageType == 3L) {
            systemStateMessage.wrap(buffer, offset, end);
            return systemStateMessage;
        }
        if (messageType == 4L) {
            instrumentTradingStatusNotificationMessage.wrap(buffer, offset, end);
            return instrumentTradingStatusNotificationMessage;
        }
        if (messageType == 15L) {
            bestBidAndOfferMessage.wrap(buffer, offset, end);
            return bestBidAndOfferMessage;
        }
        if (messageType == 16L) {
            lastSaleMessage.wrap(buffer, offset, end);
            return lastSaleMessage;
        }
        if (messageType == 14L) {
            tradeCancelMessage.wrap(buffer, offset, end);
            return tradeCancelMessage;
        }
        return null;
    }
}
