package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.dispatch;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.ApplicationLayerRejectMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.AuctionPriceDataMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.AuctionRequestMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.DmmSymbolReferenceDataMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.EquitiesSymbolReferenceDataMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.GtBeginMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.GtEndMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.ManualActionRequestMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.MinimumPriceVariantClassReferenceDataMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.MmidConfigurationMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.MpidConfigurationMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.OrderModifyCancelRequestAcknowledgmentAndUroutMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.OrderPriorityUpdateAcknowledgmentMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.RiskControlAcknowledgementMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.RiskControlAlertMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.SessionConfigurationAcknowledgementMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.SymbolSubscriptionAcknowledgementMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application.TradeBustCorrectMessage;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Server Sequenced Message selects by Seq Msg Type, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class ServerSequencedMessageDecoder {

    private final EquitiesSymbolReferenceDataMessage equitiesSymbolReferenceDataMessage = new EquitiesSymbolReferenceDataMessage();

    private final DmmSymbolReferenceDataMessage dmmSymbolReferenceDataMessage = new DmmSymbolReferenceDataMessage();

    private final MinimumPriceVariantClassReferenceDataMessage minimumPriceVariantClassReferenceDataMessage = new MinimumPriceVariantClassReferenceDataMessage();

    private final MpidConfigurationMessage mpidConfigurationMessage = new MpidConfigurationMessage();

    private final MmidConfigurationMessage mmidConfigurationMessage = new MmidConfigurationMessage();

    private final SessionConfigurationAcknowledgementMessage sessionConfigurationAcknowledgementMessage = new SessionConfigurationAcknowledgementMessage();

    private final OrderModifyCancelRequestAcknowledgmentAndUroutMessage orderModifyCancelRequestAcknowledgmentAndUroutMessage = new OrderModifyCancelRequestAcknowledgmentAndUroutMessage();

    private final OrderPriorityUpdateAcknowledgmentMessage orderPriorityUpdateAcknowledgmentMessage = new OrderPriorityUpdateAcknowledgmentMessage();

    private final TradeBustCorrectMessage tradeBustCorrectMessage = new TradeBustCorrectMessage();

    private final ApplicationLayerRejectMessage applicationLayerRejectMessage = new ApplicationLayerRejectMessage();

    private final SymbolSubscriptionAcknowledgementMessage symbolSubscriptionAcknowledgementMessage = new SymbolSubscriptionAcknowledgementMessage();

    private final GtBeginMessage gtBeginMessage = new GtBeginMessage();

    private final GtEndMessage gtEndMessage = new GtEndMessage();

    private final AuctionPriceDataMessage auctionPriceDataMessage = new AuctionPriceDataMessage();

    private final AuctionRequestMessage auctionRequestMessage = new AuctionRequestMessage();

    private final ManualActionRequestMessage manualActionRequestMessage = new ManualActionRequestMessage();

    private final RiskControlAcknowledgementMessage riskControlAcknowledgementMessage = new RiskControlAcknowledgementMessage();

    private final RiskControlAlertMessage riskControlAlertMessage = new RiskControlAlertMessage();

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
     * @throws omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long seqMsgType, DirectBuffer buffer, int offset, int end) {
        if (seqMsgType == 562L) {
            equitiesSymbolReferenceDataMessage.wrap(buffer, offset, end);
            return equitiesSymbolReferenceDataMessage;
        }
        if (seqMsgType == 2098L) {
            dmmSymbolReferenceDataMessage.wrap(buffer, offset, end);
            return dmmSymbolReferenceDataMessage;
        }
        if (seqMsgType == 560L) {
            minimumPriceVariantClassReferenceDataMessage.wrap(buffer, offset, end);
            return minimumPriceVariantClassReferenceDataMessage;
        }
        if (seqMsgType == 626L) {
            mpidConfigurationMessage.wrap(buffer, offset, end);
            return mpidConfigurationMessage;
        }
        if (seqMsgType == 627L) {
            mmidConfigurationMessage.wrap(buffer, offset, end);
            return mmidConfigurationMessage;
        }
        if (seqMsgType == 545L) {
            sessionConfigurationAcknowledgementMessage.wrap(buffer, offset, end);
            return sessionConfigurationAcknowledgementMessage;
        }
        if (seqMsgType == 625L) {
            orderModifyCancelRequestAcknowledgmentAndUroutMessage.wrap(buffer, offset, end);
            return orderModifyCancelRequestAcknowledgmentAndUroutMessage;
        }
        if (seqMsgType == 610L) {
            orderPriorityUpdateAcknowledgmentMessage.wrap(buffer, offset, end);
            return orderPriorityUpdateAcknowledgmentMessage;
        }
        if (seqMsgType == 658L) {
            tradeBustCorrectMessage.wrap(buffer, offset, end);
            return tradeBustCorrectMessage;
        }
        if (seqMsgType == 611L) {
            applicationLayerRejectMessage.wrap(buffer, offset, end);
            return applicationLayerRejectMessage;
        }
        if (seqMsgType == 839L) {
            symbolSubscriptionAcknowledgementMessage.wrap(buffer, offset, end);
            return symbolSubscriptionAcknowledgementMessage;
        }
        if (seqMsgType == 841L) {
            gtBeginMessage.wrap(buffer, offset, end);
            return gtBeginMessage;
        }
        if (seqMsgType == 848L) {
            gtEndMessage.wrap(buffer, offset, end);
            return gtEndMessage;
        }
        if (seqMsgType == 850L) {
            auctionPriceDataMessage.wrap(buffer, offset, end);
            return auctionPriceDataMessage;
        }
        if (seqMsgType == 840L) {
            auctionRequestMessage.wrap(buffer, offset, end);
            return auctionRequestMessage;
        }
        if (seqMsgType == 851L) {
            manualActionRequestMessage.wrap(buffer, offset, end);
            return manualActionRequestMessage;
        }
        if (seqMsgType == 818L) {
            riskControlAcknowledgementMessage.wrap(buffer, offset, end);
            return riskControlAcknowledgementMessage;
        }
        if (seqMsgType == 819L) {
            riskControlAlertMessage.wrap(buffer, offset, end);
            return riskControlAlertMessage;
        }
        return null;
    }
}
