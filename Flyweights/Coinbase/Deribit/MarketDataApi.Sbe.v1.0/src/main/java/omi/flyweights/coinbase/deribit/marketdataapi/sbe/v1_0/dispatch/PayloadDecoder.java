package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.dispatch;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.AskDeleteMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.AskPutMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.AskQtyReducedMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.BidDeleteMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.BidPutMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.BidQtyReducedMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.EndOfCycleMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.IndexDefinitionMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.IndexInfoMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.InstrumentDefinitionMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.InstrumentInfoMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.InstrumentRefMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.InstrumentStatusUpdateMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.RetransmitRejectMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.RetransmitRequestMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.SnapshotHeaderMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.SnapshotTrailerMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.TradeMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application.TradeSummaryMessage;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final InstrumentDefinitionMessage instrumentDefinitionMessage = new InstrumentDefinitionMessage();

    private final IndexDefinitionMessage indexDefinitionMessage = new IndexDefinitionMessage();

    private final IndexInfoMessage indexInfoMessage = new IndexInfoMessage();

    private final InstrumentInfoMessage instrumentInfoMessage = new InstrumentInfoMessage();

    private final InstrumentRefMessage instrumentRefMessage = new InstrumentRefMessage();

    private final InstrumentStatusUpdateMessage instrumentStatusUpdateMessage = new InstrumentStatusUpdateMessage();

    private final BidPutMessage bidPutMessage = new BidPutMessage();

    private final AskPutMessage askPutMessage = new AskPutMessage();

    private final BidQtyReducedMessage bidQtyReducedMessage = new BidQtyReducedMessage();

    private final AskQtyReducedMessage askQtyReducedMessage = new AskQtyReducedMessage();

    private final BidDeleteMessage bidDeleteMessage = new BidDeleteMessage();

    private final AskDeleteMessage askDeleteMessage = new AskDeleteMessage();

    private final TradeSummaryMessage tradeSummaryMessage = new TradeSummaryMessage();

    private final TradeMessage tradeMessage = new TradeMessage();

    private final SnapshotHeaderMessage snapshotHeaderMessage = new SnapshotHeaderMessage();

    private final SnapshotTrailerMessage snapshotTrailerMessage = new SnapshotTrailerMessage();

    private final EndOfCycleMessage endOfCycleMessage = new EndOfCycleMessage();

    private final RetransmitRequestMessage retransmitRequestMessage = new RetransmitRequestMessage();

    private final RetransmitRejectMessage retransmitRejectMessage = new RetransmitRejectMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public PayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 10L) {
            instrumentDefinitionMessage.wrap(buffer, offset, end);
            return instrumentDefinitionMessage;
        }
        if (templateId == 11L) {
            indexDefinitionMessage.wrap(buffer, offset, end);
            return indexDefinitionMessage;
        }
        if (templateId == 12L) {
            indexInfoMessage.wrap(buffer, offset, end);
            return indexInfoMessage;
        }
        if (templateId == 14L) {
            instrumentInfoMessage.wrap(buffer, offset, end);
            return instrumentInfoMessage;
        }
        if (templateId == 15L) {
            instrumentRefMessage.wrap(buffer, offset, end);
            return instrumentRefMessage;
        }
        if (templateId == 16L) {
            instrumentStatusUpdateMessage.wrap(buffer, offset, end);
            return instrumentStatusUpdateMessage;
        }
        if (templateId == 20L) {
            bidPutMessage.wrap(buffer, offset, end);
            return bidPutMessage;
        }
        if (templateId == 21L) {
            askPutMessage.wrap(buffer, offset, end);
            return askPutMessage;
        }
        if (templateId == 22L) {
            bidQtyReducedMessage.wrap(buffer, offset, end);
            return bidQtyReducedMessage;
        }
        if (templateId == 23L) {
            askQtyReducedMessage.wrap(buffer, offset, end);
            return askQtyReducedMessage;
        }
        if (templateId == 24L) {
            bidDeleteMessage.wrap(buffer, offset, end);
            return bidDeleteMessage;
        }
        if (templateId == 25L) {
            askDeleteMessage.wrap(buffer, offset, end);
            return askDeleteMessage;
        }
        if (templateId == 30L) {
            tradeSummaryMessage.wrap(buffer, offset, end);
            return tradeSummaryMessage;
        }
        if (templateId == 31L) {
            tradeMessage.wrap(buffer, offset, end);
            return tradeMessage;
        }
        if (templateId == 100L) {
            snapshotHeaderMessage.wrap(buffer, offset, end);
            return snapshotHeaderMessage;
        }
        if (templateId == 101L) {
            snapshotTrailerMessage.wrap(buffer, offset, end);
            return snapshotTrailerMessage;
        }
        if (templateId == 119L) {
            endOfCycleMessage.wrap(buffer, offset, end);
            return endOfCycleMessage;
        }
        if (templateId == 200L) {
            retransmitRequestMessage.wrap(buffer, offset, end);
            return retransmitRequestMessage;
        }
        if (templateId == 202L) {
            retransmitRejectMessage.wrap(buffer, offset, end);
            return retransmitRejectMessage;
        }
        return null;
    }
}
