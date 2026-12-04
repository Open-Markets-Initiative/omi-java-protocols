package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.dispatch;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.ApaFullTradeInformationMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.ApaQuotesMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.BfInstrumentSuspensionMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.BfTradeMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.BfnavMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.EndOfDayMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.EndOfSnapshotMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.HealthStatusMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.IndexSummaryMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.RealTimeIndexMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.StartOfDayMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.StartOfSnapshotMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application.TechnicalNotificationMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final StartOfDayMessage startOfDayMessage = new StartOfDayMessage();

    private final EndOfDayMessage endOfDayMessage = new EndOfDayMessage();

    private final HealthStatusMessage healthStatusMessage = new HealthStatusMessage();

    private final TechnicalNotificationMessage technicalNotificationMessage = new TechnicalNotificationMessage();

    private final RealTimeIndexMessage realTimeIndexMessage = new RealTimeIndexMessage();

    private final IndexSummaryMessage indexSummaryMessage = new IndexSummaryMessage();

    private final ApaQuotesMessage apaQuotesMessage = new ApaQuotesMessage();

    private final ApaFullTradeInformationMessage apaFullTradeInformationMessage = new ApaFullTradeInformationMessage();

    private final BfTradeMessage bfTradeMessage = new BfTradeMessage();

    private final BfnavMessage bfnavMessage = new BfnavMessage();

    private final BfInstrumentSuspensionMessage bfInstrumentSuspensionMessage = new BfInstrumentSuspensionMessage();

    private final StartOfSnapshotMessage startOfSnapshotMessage = new StartOfSnapshotMessage();

    private final EndOfSnapshotMessage endOfSnapshotMessage = new EndOfSnapshotMessage();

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
     * @throws omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 1101L) {
            startOfDayMessage.wrap(buffer, offset, end);
            return startOfDayMessage;
        }
        if (templateId == 1102L) {
            endOfDayMessage.wrap(buffer, offset, end);
            return endOfDayMessage;
        }
        if (templateId == 1103L) {
            healthStatusMessage.wrap(buffer, offset, end);
            return healthStatusMessage;
        }
        if (templateId == 1106L) {
            technicalNotificationMessage.wrap(buffer, offset, end);
            return technicalNotificationMessage;
        }
        if (templateId == 1008L) {
            realTimeIndexMessage.wrap(buffer, offset, end);
            return realTimeIndexMessage;
        }
        if (templateId == 1011L) {
            indexSummaryMessage.wrap(buffer, offset, end);
            return indexSummaryMessage;
        }
        if (templateId == 1026L) {
            apaQuotesMessage.wrap(buffer, offset, end);
            return apaQuotesMessage;
        }
        if (templateId == 1028L) {
            apaFullTradeInformationMessage.wrap(buffer, offset, end);
            return apaFullTradeInformationMessage;
        }
        if (templateId == 1202L) {
            bfTradeMessage.wrap(buffer, offset, end);
            return bfTradeMessage;
        }
        if (templateId == 1203L) {
            bfnavMessage.wrap(buffer, offset, end);
            return bfnavMessage;
        }
        if (templateId == 1204L) {
            bfInstrumentSuspensionMessage.wrap(buffer, offset, end);
            return bfInstrumentSuspensionMessage;
        }
        if (templateId == 2101L) {
            startOfSnapshotMessage.wrap(buffer, offset, end);
            return startOfSnapshotMessage;
        }
        if (templateId == 2102L) {
            endOfSnapshotMessage.wrap(buffer, offset, end);
            return endOfSnapshotMessage;
        }
        return null;
    }
}
