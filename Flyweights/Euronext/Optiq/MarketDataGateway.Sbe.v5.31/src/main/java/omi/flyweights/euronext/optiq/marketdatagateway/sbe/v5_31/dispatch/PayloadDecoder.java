package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.dispatch;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.ApaFullTradeInformationMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.ApaQuotesMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.ApaStandingDataMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.BfInstrumentReferenceMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.BfInstrumentSuspensionMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.BfTradeMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.BfnavMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.ContractStandingDataMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.EndOfDayMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.EndOfSnapshotMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.HealthStatusMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.IndexSummaryMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.LisPackageStructureMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.LongOrderUpdateMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.MarketStatusChangeMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.MarketUpdateMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.OrderUpdateMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.OutrightStandingDataMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.PriceUpdateMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.RealTimeIndexMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.StandingDataMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.StartOfDayMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.StartOfSnapshotMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.StatisticsMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.StrategyStandingDataMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.TechnicalNotificationMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application.TimetableMessage;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.types.Message;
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

    private final MarketUpdateMessage marketUpdateMessage = new MarketUpdateMessage();

    private final OrderUpdateMessage orderUpdateMessage = new OrderUpdateMessage();

    private final PriceUpdateMessage priceUpdateMessage = new PriceUpdateMessage();

    private final MarketStatusChangeMessage marketStatusChangeMessage = new MarketStatusChangeMessage();

    private final TimetableMessage timetableMessage = new TimetableMessage();

    private final StandingDataMessage standingDataMessage = new StandingDataMessage();

    private final RealTimeIndexMessage realTimeIndexMessage = new RealTimeIndexMessage();

    private final StatisticsMessage statisticsMessage = new StatisticsMessage();

    private final IndexSummaryMessage indexSummaryMessage = new IndexSummaryMessage();

    private final StrategyStandingDataMessage strategyStandingDataMessage = new StrategyStandingDataMessage();

    private final ContractStandingDataMessage contractStandingDataMessage = new ContractStandingDataMessage();

    private final OutrightStandingDataMessage outrightStandingDataMessage = new OutrightStandingDataMessage();

    private final LongOrderUpdateMessage longOrderUpdateMessage = new LongOrderUpdateMessage();

    private final LisPackageStructureMessage lisPackageStructureMessage = new LisPackageStructureMessage();

    private final ApaQuotesMessage apaQuotesMessage = new ApaQuotesMessage();

    private final ApaStandingDataMessage apaStandingDataMessage = new ApaStandingDataMessage();

    private final ApaFullTradeInformationMessage apaFullTradeInformationMessage = new ApaFullTradeInformationMessage();

    private final BfInstrumentReferenceMessage bfInstrumentReferenceMessage = new BfInstrumentReferenceMessage();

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
     * @throws omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.types.DecodeException when the bytes are too few for the message selected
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
        if (templateId == 1001L) {
            marketUpdateMessage.wrap(buffer, offset, end);
            return marketUpdateMessage;
        }
        if (templateId == 1002L) {
            orderUpdateMessage.wrap(buffer, offset, end);
            return orderUpdateMessage;
        }
        if (templateId == 1003L) {
            priceUpdateMessage.wrap(buffer, offset, end);
            return priceUpdateMessage;
        }
        if (templateId == 1005L) {
            marketStatusChangeMessage.wrap(buffer, offset, end);
            return marketStatusChangeMessage;
        }
        if (templateId == 1006L) {
            timetableMessage.wrap(buffer, offset, end);
            return timetableMessage;
        }
        if (templateId == 1007L) {
            standingDataMessage.wrap(buffer, offset, end);
            return standingDataMessage;
        }
        if (templateId == 1008L) {
            realTimeIndexMessage.wrap(buffer, offset, end);
            return realTimeIndexMessage;
        }
        if (templateId == 1009L) {
            statisticsMessage.wrap(buffer, offset, end);
            return statisticsMessage;
        }
        if (templateId == 1011L) {
            indexSummaryMessage.wrap(buffer, offset, end);
            return indexSummaryMessage;
        }
        if (templateId == 1012L) {
            strategyStandingDataMessage.wrap(buffer, offset, end);
            return strategyStandingDataMessage;
        }
        if (templateId == 1013L) {
            contractStandingDataMessage.wrap(buffer, offset, end);
            return contractStandingDataMessage;
        }
        if (templateId == 1014L) {
            outrightStandingDataMessage.wrap(buffer, offset, end);
            return outrightStandingDataMessage;
        }
        if (templateId == 1015L) {
            longOrderUpdateMessage.wrap(buffer, offset, end);
            return longOrderUpdateMessage;
        }
        if (templateId == 1016L) {
            lisPackageStructureMessage.wrap(buffer, offset, end);
            return lisPackageStructureMessage;
        }
        if (templateId == 1026L) {
            apaQuotesMessage.wrap(buffer, offset, end);
            return apaQuotesMessage;
        }
        if (templateId == 1027L) {
            apaStandingDataMessage.wrap(buffer, offset, end);
            return apaStandingDataMessage;
        }
        if (templateId == 1028L) {
            apaFullTradeInformationMessage.wrap(buffer, offset, end);
            return apaFullTradeInformationMessage;
        }
        if (templateId == 1201L) {
            bfInstrumentReferenceMessage.wrap(buffer, offset, end);
            return bfInstrumentReferenceMessage;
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
