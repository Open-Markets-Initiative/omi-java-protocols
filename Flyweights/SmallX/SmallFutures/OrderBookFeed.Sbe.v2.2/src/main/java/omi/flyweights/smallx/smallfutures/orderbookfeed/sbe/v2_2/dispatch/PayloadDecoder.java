package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.dispatch;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application.IndexValueSnapshotMessage;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application.InstrumentTradingStatusIncrementalMessage;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application.MarketSummaryIncrementalMessage;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application.MarketSummarySnapshotMessage;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application.SingleInstrumentDefinitionIncrementalV2Message;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application.SingleInstrumentDefinitionSnapshotV2Message;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final InstrumentTradingStatusIncrementalMessage instrumentTradingStatusIncrementalMessage = new InstrumentTradingStatusIncrementalMessage();

    private final MarketSummaryIncrementalMessage marketSummaryIncrementalMessage = new MarketSummaryIncrementalMessage();

    private final MarketSummarySnapshotMessage marketSummarySnapshotMessage = new MarketSummarySnapshotMessage();

    private final IndexValueSnapshotMessage indexValueSnapshotMessage = new IndexValueSnapshotMessage();

    private final SingleInstrumentDefinitionIncrementalV2Message singleInstrumentDefinitionIncrementalV2Message = new SingleInstrumentDefinitionIncrementalV2Message();

    private final SingleInstrumentDefinitionSnapshotV2Message singleInstrumentDefinitionSnapshotV2Message = new SingleInstrumentDefinitionSnapshotV2Message();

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
     * @throws omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 3L) {
            instrumentTradingStatusIncrementalMessage.wrap(buffer, offset, end);
            return instrumentTradingStatusIncrementalMessage;
        }
        if (templateId == 8L) {
            marketSummaryIncrementalMessage.wrap(buffer, offset, end);
            return marketSummaryIncrementalMessage;
        }
        if (templateId == 12L) {
            marketSummarySnapshotMessage.wrap(buffer, offset, end);
            return marketSummarySnapshotMessage;
        }
        if (templateId == 13L) {
            indexValueSnapshotMessage.wrap(buffer, offset, end);
            return indexValueSnapshotMessage;
        }
        if (templateId == 14L) {
            singleInstrumentDefinitionIncrementalV2Message.wrap(buffer, offset, end);
            return singleInstrumentDefinitionIncrementalV2Message;
        }
        if (templateId == 16L) {
            singleInstrumentDefinitionSnapshotV2Message.wrap(buffer, offset, end);
            return singleInstrumentDefinitionSnapshotV2Message;
        }
        return null;
    }
}
