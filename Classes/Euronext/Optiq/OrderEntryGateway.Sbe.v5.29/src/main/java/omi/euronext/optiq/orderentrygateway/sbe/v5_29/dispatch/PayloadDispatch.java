package omi.euronext.optiq.orderentrygateway.sbe.v5_29.dispatch;

import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.AckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.AskForQuoteMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.ClearBookMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.CollarBreachConfirmationMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.CrossOrderMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.DeclarationCancelAndRefusalMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.FillMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.FundPriceInputAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.FundPriceInputMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.InstrumentSynchronizationListMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.KillMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.LiquidityProviderCommandMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.LogonAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.LogonMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.LogonRejectMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.LogoutMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.MassCancelAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.MmProtectionAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.MmProtectionRequestMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.MmSignInAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.MmSignInMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.NewWholesaleOrderMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.OpenOrderRequestMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.OwnershipRequestAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.OwnershipRequestMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.PriceInputMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.QuoteAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.QuoteRequestMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.QuotesMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.RejectMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.RequestForExecutionMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.RequestForImpliedExecutionMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.RfqAuditMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.RfqMatchingStatusMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.RfqNotificationMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.RfqlpMatchingStatusMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.SecurityDefinitionAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.SecurityDefinitionRequestMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.SynchronizationTimeMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.TechnicalRejectMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.TradeBustNotificationMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.WaveForLiquidityMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.WaveForLiquidityNotificationMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.application.WholesaleOrderAckMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.session.HeartbeatMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.messages.session.TestRequestMessage;
import omi.euronext.optiq.orderentrygateway.sbe.v5_29.types.Message;

/**
 * Selects the message a Payload branch holds by its Template Id.
 *
 * <p>Messages it may select that this library does not decode: NewOrderMessage, CancelReplaceMessage, CancelRequestMessage, MassCancelMessage, UserNotificationMessage, DeclarationEntryMessage, DeclarationEntryAckMessage, DeclarationNoticeMessage, DeclarationEntryRejectMessage.</p>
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
        if (templateId == 3L) {
            message = new AckMessage();
        } else if (templateId == 4L) {
            message = new FillMessage();
        } else if (templateId == 5L) {
            message = new KillMessage();
        } else if (templateId == 7L) {
            message = new RejectMessage();
        } else if (templateId == 8L) {
            message = new QuotesMessage();
        } else if (templateId == 9L) {
            message = new QuoteAckMessage();
        } else if (templateId == 10L) {
            message = new QuoteRequestMessage();
        } else if (templateId == 14L) {
            message = new MassCancelAckMessage();
        } else if (templateId == 15L) {
            message = new OpenOrderRequestMessage();
        } else if (templateId == 17L) {
            message = new OwnershipRequestAckMessage();
        } else if (templateId == 18L) {
            message = new OwnershipRequestMessage();
        } else if (templateId == 19L) {
            message = new TradeBustNotificationMessage();
        } else if (templateId == 20L) {
            message = new CollarBreachConfirmationMessage();
        } else if (templateId == 28L) {
            message = new PriceInputMessage();
        } else if (templateId == 32L) {
            message = new LiquidityProviderCommandMessage();
        } else if (templateId == 33L) {
            message = new AskForQuoteMessage();
        } else if (templateId == 34L) {
            message = new RequestForExecutionMessage();
        } else if (templateId == 35L) {
            message = new RfqNotificationMessage();
        } else if (templateId == 36L) {
            message = new RfqMatchingStatusMessage();
        } else if (templateId == 37L) {
            message = new RfqlpMatchingStatusMessage();
        } else if (templateId == 47L) {
            message = new MmSignInMessage();
        } else if (templateId == 48L) {
            message = new MmSignInAckMessage();
        } else if (templateId == 50L) {
            message = new InstrumentSynchronizationListMessage();
        } else if (templateId == 51L) {
            message = new SynchronizationTimeMessage();
        } else if (templateId == 60L) {
            message = new SecurityDefinitionRequestMessage();
        } else if (templateId == 61L) {
            message = new SecurityDefinitionAckMessage();
        } else if (templateId == 62L) {
            message = new MmProtectionRequestMessage();
        } else if (templateId == 63L) {
            message = new MmProtectionAckMessage();
        } else if (templateId == 64L) {
            message = new NewWholesaleOrderMessage();
        } else if (templateId == 65L) {
            message = new WholesaleOrderAckMessage();
        } else if (templateId == 66L) {
            message = new RequestForImpliedExecutionMessage();
        } else if (templateId == 67L) {
            message = new CrossOrderMessage();
        } else if (templateId == 72L) {
            message = new RfqAuditMessage();
        } else if (templateId == 73L) {
            message = new WaveForLiquidityMessage();
        } else if (templateId == 74L) {
            message = new WaveForLiquidityNotificationMessage();
        } else if (templateId == 75L) {
            message = new ClearBookMessage();
        } else if (templateId == 100L) {
            message = new LogonMessage();
        } else if (templateId == 101L) {
            message = new LogonAckMessage();
        } else if (templateId == 102L) {
            message = new LogonRejectMessage();
        } else if (templateId == 103L) {
            message = new LogoutMessage();
        } else if (templateId == 106L) {
            message = new HeartbeatMessage();
        } else if (templateId == 107L) {
            message = new TestRequestMessage();
        } else if (templateId == 108L) {
            message = new TechnicalRejectMessage();
        } else if (templateId == 43L) {
            message = new DeclarationCancelAndRefusalMessage();
        } else if (templateId == 44L) {
            message = new FundPriceInputMessage();
        } else if (templateId == 45L) {
            message = new FundPriceInputAckMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
