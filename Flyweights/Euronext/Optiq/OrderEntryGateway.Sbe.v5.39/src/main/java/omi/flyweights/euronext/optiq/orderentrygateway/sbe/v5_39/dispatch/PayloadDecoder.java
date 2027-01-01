package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.dispatch;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.AckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.AskForQuoteMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.ClearBookMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.CollarBreachConfirmationMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.CrossOrderMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.DeclarationCancelAndRefusalMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.FillMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.FundPriceInputAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.FundPriceInputMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.InstrumentSynchronizationListMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.KillMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.LiquidityProviderCommandMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.LogonAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.LogonMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.LogonRejectMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.LogoutMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.MassCancelAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.MmProtectionAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.MmProtectionRequestMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.MmSignInAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.MmSignInMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.NewWholesaleOrderMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.OpenOrderRequestMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.OwnershipRequestAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.OwnershipRequestMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.PriceInputMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.QuoteAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.QuoteRequestMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.QuotesMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.RejectMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.RequestForExecutionMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.RequestForImpliedExecutionMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.RfqAuditMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.RfqMatchingStatusMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.RfqNotificationMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.RfqlpMatchingStatusMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.SecurityDefinitionAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.SecurityDefinitionRequestMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.SynchronizationTimeMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.TechnicalRejectMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.TradeBustNotificationMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.WaveForLiquidityMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.WaveForLiquidityNotificationMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.messages.application.WholesaleOrderAckMessage;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Payload selects by Template Id, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class PayloadDecoder {

    private final AckMessage ackMessage = new AckMessage();

    private final FillMessage fillMessage = new FillMessage();

    private final KillMessage killMessage = new KillMessage();

    private final RejectMessage rejectMessage = new RejectMessage();

    private final QuotesMessage quotesMessage = new QuotesMessage();

    private final QuoteAckMessage quoteAckMessage = new QuoteAckMessage();

    private final QuoteRequestMessage quoteRequestMessage = new QuoteRequestMessage();

    private final MassCancelAckMessage massCancelAckMessage = new MassCancelAckMessage();

    private final OpenOrderRequestMessage openOrderRequestMessage = new OpenOrderRequestMessage();

    private final OwnershipRequestAckMessage ownershipRequestAckMessage = new OwnershipRequestAckMessage();

    private final OwnershipRequestMessage ownershipRequestMessage = new OwnershipRequestMessage();

    private final TradeBustNotificationMessage tradeBustNotificationMessage = new TradeBustNotificationMessage();

    private final CollarBreachConfirmationMessage collarBreachConfirmationMessage = new CollarBreachConfirmationMessage();

    private final PriceInputMessage priceInputMessage = new PriceInputMessage();

    private final LiquidityProviderCommandMessage liquidityProviderCommandMessage = new LiquidityProviderCommandMessage();

    private final AskForQuoteMessage askForQuoteMessage = new AskForQuoteMessage();

    private final RequestForExecutionMessage requestForExecutionMessage = new RequestForExecutionMessage();

    private final RfqNotificationMessage rfqNotificationMessage = new RfqNotificationMessage();

    private final RfqMatchingStatusMessage rfqMatchingStatusMessage = new RfqMatchingStatusMessage();

    private final RfqlpMatchingStatusMessage rfqlpMatchingStatusMessage = new RfqlpMatchingStatusMessage();

    private final MmSignInMessage mmSignInMessage = new MmSignInMessage();

    private final MmSignInAckMessage mmSignInAckMessage = new MmSignInAckMessage();

    private final InstrumentSynchronizationListMessage instrumentSynchronizationListMessage = new InstrumentSynchronizationListMessage();

    private final SynchronizationTimeMessage synchronizationTimeMessage = new SynchronizationTimeMessage();

    private final SecurityDefinitionRequestMessage securityDefinitionRequestMessage = new SecurityDefinitionRequestMessage();

    private final SecurityDefinitionAckMessage securityDefinitionAckMessage = new SecurityDefinitionAckMessage();

    private final MmProtectionRequestMessage mmProtectionRequestMessage = new MmProtectionRequestMessage();

    private final MmProtectionAckMessage mmProtectionAckMessage = new MmProtectionAckMessage();

    private final NewWholesaleOrderMessage newWholesaleOrderMessage = new NewWholesaleOrderMessage();

    private final WholesaleOrderAckMessage wholesaleOrderAckMessage = new WholesaleOrderAckMessage();

    private final RequestForImpliedExecutionMessage requestForImpliedExecutionMessage = new RequestForImpliedExecutionMessage();

    private final CrossOrderMessage crossOrderMessage = new CrossOrderMessage();

    private final RfqAuditMessage rfqAuditMessage = new RfqAuditMessage();

    private final WaveForLiquidityMessage waveForLiquidityMessage = new WaveForLiquidityMessage();

    private final WaveForLiquidityNotificationMessage waveForLiquidityNotificationMessage = new WaveForLiquidityNotificationMessage();

    private final ClearBookMessage clearBookMessage = new ClearBookMessage();

    private final LogonMessage logonMessage = new LogonMessage();

    private final LogonAckMessage logonAckMessage = new LogonAckMessage();

    private final LogonRejectMessage logonRejectMessage = new LogonRejectMessage();

    private final LogoutMessage logoutMessage = new LogoutMessage();

    private final TechnicalRejectMessage technicalRejectMessage = new TechnicalRejectMessage();

    private final DeclarationCancelAndRefusalMessage declarationCancelAndRefusalMessage = new DeclarationCancelAndRefusalMessage();

    private final FundPriceInputMessage fundPriceInputMessage = new FundPriceInputMessage();

    private final FundPriceInputAckMessage fundPriceInputAckMessage = new FundPriceInputAckMessage();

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
     * @throws omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_39.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long templateId, DirectBuffer buffer, int offset, int end) {
        if (templateId == 3L) {
            ackMessage.wrap(buffer, offset, end);
            return ackMessage;
        }
        if (templateId == 4L) {
            fillMessage.wrap(buffer, offset, end);
            return fillMessage;
        }
        if (templateId == 5L) {
            killMessage.wrap(buffer, offset, end);
            return killMessage;
        }
        if (templateId == 7L) {
            rejectMessage.wrap(buffer, offset, end);
            return rejectMessage;
        }
        if (templateId == 8L) {
            quotesMessage.wrap(buffer, offset, end);
            return quotesMessage;
        }
        if (templateId == 9L) {
            quoteAckMessage.wrap(buffer, offset, end);
            return quoteAckMessage;
        }
        if (templateId == 10L) {
            quoteRequestMessage.wrap(buffer, offset, end);
            return quoteRequestMessage;
        }
        if (templateId == 14L) {
            massCancelAckMessage.wrap(buffer, offset, end);
            return massCancelAckMessage;
        }
        if (templateId == 15L) {
            openOrderRequestMessage.wrap(buffer, offset, end);
            return openOrderRequestMessage;
        }
        if (templateId == 17L) {
            ownershipRequestAckMessage.wrap(buffer, offset, end);
            return ownershipRequestAckMessage;
        }
        if (templateId == 18L) {
            ownershipRequestMessage.wrap(buffer, offset, end);
            return ownershipRequestMessage;
        }
        if (templateId == 19L) {
            tradeBustNotificationMessage.wrap(buffer, offset, end);
            return tradeBustNotificationMessage;
        }
        if (templateId == 20L) {
            collarBreachConfirmationMessage.wrap(buffer, offset, end);
            return collarBreachConfirmationMessage;
        }
        if (templateId == 28L) {
            priceInputMessage.wrap(buffer, offset, end);
            return priceInputMessage;
        }
        if (templateId == 32L) {
            liquidityProviderCommandMessage.wrap(buffer, offset, end);
            return liquidityProviderCommandMessage;
        }
        if (templateId == 33L) {
            askForQuoteMessage.wrap(buffer, offset, end);
            return askForQuoteMessage;
        }
        if (templateId == 34L) {
            requestForExecutionMessage.wrap(buffer, offset, end);
            return requestForExecutionMessage;
        }
        if (templateId == 35L) {
            rfqNotificationMessage.wrap(buffer, offset, end);
            return rfqNotificationMessage;
        }
        if (templateId == 36L) {
            rfqMatchingStatusMessage.wrap(buffer, offset, end);
            return rfqMatchingStatusMessage;
        }
        if (templateId == 37L) {
            rfqlpMatchingStatusMessage.wrap(buffer, offset, end);
            return rfqlpMatchingStatusMessage;
        }
        if (templateId == 47L) {
            mmSignInMessage.wrap(buffer, offset, end);
            return mmSignInMessage;
        }
        if (templateId == 48L) {
            mmSignInAckMessage.wrap(buffer, offset, end);
            return mmSignInAckMessage;
        }
        if (templateId == 50L) {
            instrumentSynchronizationListMessage.wrap(buffer, offset, end);
            return instrumentSynchronizationListMessage;
        }
        if (templateId == 51L) {
            synchronizationTimeMessage.wrap(buffer, offset, end);
            return synchronizationTimeMessage;
        }
        if (templateId == 60L) {
            securityDefinitionRequestMessage.wrap(buffer, offset, end);
            return securityDefinitionRequestMessage;
        }
        if (templateId == 61L) {
            securityDefinitionAckMessage.wrap(buffer, offset, end);
            return securityDefinitionAckMessage;
        }
        if (templateId == 62L) {
            mmProtectionRequestMessage.wrap(buffer, offset, end);
            return mmProtectionRequestMessage;
        }
        if (templateId == 63L) {
            mmProtectionAckMessage.wrap(buffer, offset, end);
            return mmProtectionAckMessage;
        }
        if (templateId == 64L) {
            newWholesaleOrderMessage.wrap(buffer, offset, end);
            return newWholesaleOrderMessage;
        }
        if (templateId == 65L) {
            wholesaleOrderAckMessage.wrap(buffer, offset, end);
            return wholesaleOrderAckMessage;
        }
        if (templateId == 66L) {
            requestForImpliedExecutionMessage.wrap(buffer, offset, end);
            return requestForImpliedExecutionMessage;
        }
        if (templateId == 67L) {
            crossOrderMessage.wrap(buffer, offset, end);
            return crossOrderMessage;
        }
        if (templateId == 72L) {
            rfqAuditMessage.wrap(buffer, offset, end);
            return rfqAuditMessage;
        }
        if (templateId == 73L) {
            waveForLiquidityMessage.wrap(buffer, offset, end);
            return waveForLiquidityMessage;
        }
        if (templateId == 74L) {
            waveForLiquidityNotificationMessage.wrap(buffer, offset, end);
            return waveForLiquidityNotificationMessage;
        }
        if (templateId == 75L) {
            clearBookMessage.wrap(buffer, offset, end);
            return clearBookMessage;
        }
        if (templateId == 100L) {
            logonMessage.wrap(buffer, offset, end);
            return logonMessage;
        }
        if (templateId == 101L) {
            logonAckMessage.wrap(buffer, offset, end);
            return logonAckMessage;
        }
        if (templateId == 102L) {
            logonRejectMessage.wrap(buffer, offset, end);
            return logonRejectMessage;
        }
        if (templateId == 103L) {
            logoutMessage.wrap(buffer, offset, end);
            return logoutMessage;
        }
        if (templateId == 108L) {
            technicalRejectMessage.wrap(buffer, offset, end);
            return technicalRejectMessage;
        }
        if (templateId == 43L) {
            declarationCancelAndRefusalMessage.wrap(buffer, offset, end);
            return declarationCancelAndRefusalMessage;
        }
        if (templateId == 44L) {
            fundPriceInputMessage.wrap(buffer, offset, end);
            return fundPriceInputMessage;
        }
        if (templateId == 45L) {
            fundPriceInputAckMessage.wrap(buffer, offset, end);
            return fundPriceInputAckMessage;
        }
        return null;
    }
}
