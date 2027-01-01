package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.dispatch;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.ApplicationLayerRejectMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.BulkQuoteAckMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.ExecutionReportMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.InstrumentRefDataMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.MarketMakerSymbolAppointmentMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.MassCancelAckMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.MpidConfigurationAcknowledgementMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.NewIocQuoteAckMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.OrderAckMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.OrderCancelAckMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.PurgeAckMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.QuoteCanceledMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.QuoteRestatedMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.RiskControlAcknowledgmentMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.RiskControlAlertMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.SessionConfigurationAcknowledgementMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.TradeBustCorrectMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.UnderlyingRefDataMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application.UnsolicitedModifyAckMessage;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Business Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerBusinessPayloadDecoder {

    private final OrderAckMessage orderAckMessage = new OrderAckMessage();

    private final UnsolicitedModifyAckMessage unsolicitedModifyAckMessage = new UnsolicitedModifyAckMessage();

    private final OrderCancelAckMessage orderCancelAckMessage = new OrderCancelAckMessage();

    private final MassCancelAckMessage massCancelAckMessage = new MassCancelAckMessage();

    private final BulkQuoteAckMessage bulkQuoteAckMessage = new BulkQuoteAckMessage();

    private final NewIocQuoteAckMessage newIocQuoteAckMessage = new NewIocQuoteAckMessage();

    private final QuoteRestatedMessage quoteRestatedMessage = new QuoteRestatedMessage();

    private final QuoteCanceledMessage quoteCanceledMessage = new QuoteCanceledMessage();

    private final PurgeAckMessage purgeAckMessage = new PurgeAckMessage();

    private final ExecutionReportMessage executionReportMessage = new ExecutionReportMessage();

    private final TradeBustCorrectMessage tradeBustCorrectMessage = new TradeBustCorrectMessage();

    private final ApplicationLayerRejectMessage applicationLayerRejectMessage = new ApplicationLayerRejectMessage();

    private final UnderlyingRefDataMessage underlyingRefDataMessage = new UnderlyingRefDataMessage();

    private final InstrumentRefDataMessage instrumentRefDataMessage = new InstrumentRefDataMessage();

    private final MpidConfigurationAcknowledgementMessage mpidConfigurationAcknowledgementMessage = new MpidConfigurationAcknowledgementMessage();

    private final MarketMakerSymbolAppointmentMessage marketMakerSymbolAppointmentMessage = new MarketMakerSymbolAppointmentMessage();

    private final SessionConfigurationAcknowledgementMessage sessionConfigurationAcknowledgementMessage = new SessionConfigurationAcknowledgementMessage();

    private final RiskControlAcknowledgmentMessage riskControlAcknowledgmentMessage = new RiskControlAcknowledgmentMessage();

    private final RiskControlAlertMessage riskControlAlertMessage = new RiskControlAlertMessage();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public ServerBusinessPayloadDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param templateId the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 101L) {
            orderAckMessage.wrap(buffer, offset, end);
            return orderAckMessage;
        }
        if (templateId == 102L) {
            unsolicitedModifyAckMessage.wrap(buffer, offset, end);
            return unsolicitedModifyAckMessage;
        }
        if (templateId == 103L) {
            orderCancelAckMessage.wrap(buffer, offset, end);
            return orderCancelAckMessage;
        }
        if (templateId == 104L) {
            massCancelAckMessage.wrap(buffer, offset, end);
            return massCancelAckMessage;
        }
        if (templateId == 105L) {
            bulkQuoteAckMessage.wrap(buffer, offset, end);
            return bulkQuoteAckMessage;
        }
        if (templateId == 106L) {
            newIocQuoteAckMessage.wrap(buffer, offset, end);
            return newIocQuoteAckMessage;
        }
        if (templateId == 107L) {
            quoteRestatedMessage.wrap(buffer, offset, end);
            return quoteRestatedMessage;
        }
        if (templateId == 108L) {
            quoteCanceledMessage.wrap(buffer, offset, end);
            return quoteCanceledMessage;
        }
        if (templateId == 109L) {
            purgeAckMessage.wrap(buffer, offset, end);
            return purgeAckMessage;
        }
        if (templateId == 110L) {
            executionReportMessage.wrap(buffer, offset, end);
            return executionReportMessage;
        }
        if (templateId == 111L) {
            tradeBustCorrectMessage.wrap(buffer, offset, end);
            return tradeBustCorrectMessage;
        }
        if (templateId == 112L) {
            applicationLayerRejectMessage.wrap(buffer, offset, end);
            return applicationLayerRejectMessage;
        }
        if (templateId == 151L) {
            underlyingRefDataMessage.wrap(buffer, offset, end);
            return underlyingRefDataMessage;
        }
        if (templateId == 152L) {
            instrumentRefDataMessage.wrap(buffer, offset, end);
            return instrumentRefDataMessage;
        }
        if (templateId == 153L) {
            mpidConfigurationAcknowledgementMessage.wrap(buffer, offset, end);
            return mpidConfigurationAcknowledgementMessage;
        }
        if (templateId == 154L) {
            marketMakerSymbolAppointmentMessage.wrap(buffer, offset, end);
            return marketMakerSymbolAppointmentMessage;
        }
        if (templateId == 155L) {
            sessionConfigurationAcknowledgementMessage.wrap(buffer, offset, end);
            return sessionConfigurationAcknowledgementMessage;
        }
        if (templateId == 156L) {
            riskControlAcknowledgmentMessage.wrap(buffer, offset, end);
            return riskControlAcknowledgmentMessage;
        }
        if (templateId == 157L) {
            riskControlAlertMessage.wrap(buffer, offset, end);
            return riskControlAlertMessage;
        }
        return null;
    }
}
