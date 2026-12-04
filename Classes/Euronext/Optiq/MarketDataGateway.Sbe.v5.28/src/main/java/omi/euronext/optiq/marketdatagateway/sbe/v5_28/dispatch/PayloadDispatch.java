package omi.euronext.optiq.marketdatagateway.sbe.v5_28.dispatch;

import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.ApaFullTradeInformationMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.ApaQuotesMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.ApaStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.BfInstrumentReferenceMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.BfInstrumentSuspensionMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.BfTradeMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.BfnavMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.ContractStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.EndOfDayMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.EndOfSnapshotMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.HealthStatusMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.IndexSummaryMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.LisPackageStructureMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.LongOrderUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.MarketStatusChangeMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.MarketUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.OrderUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.OutrightStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.PriceUpdateMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.RealTimeIndexMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.StandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.StartOfDayMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.StartOfSnapshotMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.StatisticsMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.StrategyStandingDataMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.TechnicalNotificationMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application.TimetableMessage;
import omi.euronext.optiq.marketdatagateway.sbe.v5_28.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: FullTradeInformationMessage.</p>
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Template Id selects.
     *
     * @param templateId the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(long templateId, byte[] data, int offset, int end) {
        Message message;
        if (templateId == 1101L) {
            message = new StartOfDayMessage();
        } else if (templateId == 1102L) {
            message = new EndOfDayMessage();
        } else if (templateId == 1103L) {
            message = new HealthStatusMessage();
        } else if (templateId == 1106L) {
            message = new TechnicalNotificationMessage();
        } else if (templateId == 1001L) {
            message = new MarketUpdateMessage();
        } else if (templateId == 1002L) {
            message = new OrderUpdateMessage();
        } else if (templateId == 1003L) {
            message = new PriceUpdateMessage();
        } else if (templateId == 1005L) {
            message = new MarketStatusChangeMessage();
        } else if (templateId == 1006L) {
            message = new TimetableMessage();
        } else if (templateId == 1007L) {
            message = new StandingDataMessage();
        } else if (templateId == 1008L) {
            message = new RealTimeIndexMessage();
        } else if (templateId == 1009L) {
            message = new StatisticsMessage();
        } else if (templateId == 1011L) {
            message = new IndexSummaryMessage();
        } else if (templateId == 1012L) {
            message = new StrategyStandingDataMessage();
        } else if (templateId == 1013L) {
            message = new ContractStandingDataMessage();
        } else if (templateId == 1014L) {
            message = new OutrightStandingDataMessage();
        } else if (templateId == 1015L) {
            message = new LongOrderUpdateMessage();
        } else if (templateId == 1016L) {
            message = new LisPackageStructureMessage();
        } else if (templateId == 1026L) {
            message = new ApaQuotesMessage();
        } else if (templateId == 1027L) {
            message = new ApaStandingDataMessage();
        } else if (templateId == 1028L) {
            message = new ApaFullTradeInformationMessage();
        } else if (templateId == 1201L) {
            message = new BfInstrumentReferenceMessage();
        } else if (templateId == 1202L) {
            message = new BfTradeMessage();
        } else if (templateId == 1203L) {
            message = new BfnavMessage();
        } else if (templateId == 1204L) {
            message = new BfInstrumentSuspensionMessage();
        } else if (templateId == 2101L) {
            message = new StartOfSnapshotMessage();
        } else if (templateId == 2102L) {
            message = new EndOfSnapshotMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
