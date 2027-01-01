package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.dispatch;

import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.ApplicationLayerRejectMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.BulkQuoteAcknowledgmentMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.BulkQuoteAcknowledgmentWithDetailsMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.ComplexSeriesRequestAcknowledgementMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.MinimumPriceVariantClassReferenceDataMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.MpidConfigurationMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.OptionsMarketMakerSymbolAppointmentReferenceDataMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.OrderPriorityUpdateAcknowledgmentMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.RiskControlAcknowledgementMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.RiskControlAlertMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.SeriesReferenceDataMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.SessionConfigurationAcknowledgementMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.TradeBustCorrectMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.messages.application.UnderlyingSymbolReferenceDataMessage;
import omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Sequenced Message selects by Seq Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerSequencedMessageDecoder {

    private final UnderlyingSymbolReferenceDataMessage underlyingSymbolReferenceDataMessage = new UnderlyingSymbolReferenceDataMessage();

    private final SeriesReferenceDataMessage seriesReferenceDataMessage = new SeriesReferenceDataMessage();

    private final MinimumPriceVariantClassReferenceDataMessage minimumPriceVariantClassReferenceDataMessage = new MinimumPriceVariantClassReferenceDataMessage();

    private final MpidConfigurationMessage mpidConfigurationMessage = new MpidConfigurationMessage();

    private final OptionsMarketMakerSymbolAppointmentReferenceDataMessage optionsMarketMakerSymbolAppointmentReferenceDataMessage = new OptionsMarketMakerSymbolAppointmentReferenceDataMessage();

    private final SessionConfigurationAcknowledgementMessage sessionConfigurationAcknowledgementMessage = new SessionConfigurationAcknowledgementMessage();

    private final BulkQuoteAcknowledgmentMessage bulkQuoteAcknowledgmentMessage = new BulkQuoteAcknowledgmentMessage();

    private final BulkQuoteAcknowledgmentWithDetailsMessage bulkQuoteAcknowledgmentWithDetailsMessage = new BulkQuoteAcknowledgmentWithDetailsMessage();

    private final OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage orderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage = new OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage();

    private final OrderPriorityUpdateAcknowledgmentMessage orderPriorityUpdateAcknowledgmentMessage = new OrderPriorityUpdateAcknowledgmentMessage();

    private final TradeBustCorrectMessage tradeBustCorrectMessage = new TradeBustCorrectMessage();

    private final ApplicationLayerRejectMessage applicationLayerRejectMessage = new ApplicationLayerRejectMessage();

    private final RiskControlAcknowledgementMessage riskControlAcknowledgementMessage = new RiskControlAcknowledgementMessage();

    private final RiskControlAlertMessage riskControlAlertMessage = new RiskControlAlertMessage();

    private final ComplexSeriesRequestAcknowledgementMessage complexSeriesRequestAcknowledgementMessage = new ComplexSeriesRequestAcknowledgementMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerSequencedMessageDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param seqMsgType the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long seqMsgType, DirectBuffer buffer, int offset, int end) {
        if (seqMsgType == 563L) {
            underlyingSymbolReferenceDataMessage.wrap(buffer, offset, end);
            return underlyingSymbolReferenceDataMessage;
        }
        if (seqMsgType == 564L) {
            seriesReferenceDataMessage.wrap(buffer, offset, end);
            return seriesReferenceDataMessage;
        }
        if (seqMsgType == 560L) {
            minimumPriceVariantClassReferenceDataMessage.wrap(buffer, offset, end);
            return minimumPriceVariantClassReferenceDataMessage;
        }
        if (seqMsgType == 626L) {
            mpidConfigurationMessage.wrap(buffer, offset, end);
            return mpidConfigurationMessage;
        }
        if (seqMsgType == 2099L) {
            optionsMarketMakerSymbolAppointmentReferenceDataMessage.wrap(buffer, offset, end);
            return optionsMarketMakerSymbolAppointmentReferenceDataMessage;
        }
        if (seqMsgType == 545L) {
            sessionConfigurationAcknowledgementMessage.wrap(buffer, offset, end);
            return sessionConfigurationAcknowledgementMessage;
        }
        if (seqMsgType == 660L) {
            bulkQuoteAcknowledgmentMessage.wrap(buffer, offset, end);
            return bulkQuoteAcknowledgmentMessage;
        }
        if (seqMsgType == 776L) {
            bulkQuoteAcknowledgmentWithDetailsMessage.wrap(buffer, offset, end);
            return bulkQuoteAcknowledgmentWithDetailsMessage;
        }
        if (seqMsgType == 632L) {
            orderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage.wrap(buffer, offset, end);
            return orderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage;
        }
        if (seqMsgType == 616L) {
            orderPriorityUpdateAcknowledgmentMessage.wrap(buffer, offset, end);
            return orderPriorityUpdateAcknowledgmentMessage;
        }
        if (seqMsgType == 659L) {
            tradeBustCorrectMessage.wrap(buffer, offset, end);
            return tradeBustCorrectMessage;
        }
        if (seqMsgType == 615L) {
            applicationLayerRejectMessage.wrap(buffer, offset, end);
            return applicationLayerRejectMessage;
        }
        if (seqMsgType == 818L) {
            riskControlAcknowledgementMessage.wrap(buffer, offset, end);
            return riskControlAcknowledgementMessage;
        }
        if (seqMsgType == 819L) {
            riskControlAlertMessage.wrap(buffer, offset, end);
            return riskControlAlertMessage;
        }
        if (seqMsgType == 856L) {
            complexSeriesRequestAcknowledgementMessage.wrap(buffer, offset, end);
            return complexSeriesRequestAcknowledgementMessage;
        }
        return null;
    }
}
