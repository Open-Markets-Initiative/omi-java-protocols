package omi.box.boxoptions.solaorderentry.sail.v2_25.dispatch;

import java.util.Optional;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.AuctionOrImprovementCancellationAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuoteAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuoteDataAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.CancellationOfAllQuotesNotices;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ComplexOrderAuctionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ConnectionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedOrderCancellationNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedOrderNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DisconnectionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DisconnectionInstructionAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.EndOfTransmission;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ErrorNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExcludedInstrumentNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutionCancellationNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutionNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.GlobalCancellationConfirmation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.GroupStateChange;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.HeartbeatQuestion;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ImprovementOrderAcknowlegment;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.LegExecutionCancellationNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.LegExecutionNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.NewComplexOrderInstrumentAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderCancellationAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderCancellationNoticeBySystem;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderModificationAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OutOfSequence;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.QualityMarketMakerNotification;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.QuoteNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.StandardAcknowledgement;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.TechnicalErrorNotice;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.TraderStatus;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;

/**
 * Selects the message a Exchange Message branch holds by its Message Type.
 */
public final class ExchangeMessageDispatch {

    private ExchangeMessageDispatch() {
    }

    /**
     * Decodes the message a Message Type selects.
     *
     * @param messageType the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String messageType, byte[] data, int offset, int end) {
        Message message;
        if ("TH".equals(messageType)) {
            message = new HeartbeatQuestion();
        } else if ("TO".equals(messageType)) {
            message = new OutOfSequence();
        } else if ("TE".equals(messageType)) {
            message = new TechnicalErrorNotice();
        } else if ("TM".equals(messageType)) {
            message = new DisconnectionInstructionAcknowledgement();
        } else if ("TK".equals(messageType)) {
            message = new ConnectionAcknowledgement();
        } else if ("TL".equals(messageType)) {
            message = new DisconnectionAcknowledgement();
        } else if ("TT".equals(messageType)) {
            message = new EndOfTransmission();
        } else if ("ER".equals(messageType)) {
            message = new ErrorNotice();
        } else if ("KD".equals(messageType)) {
            message = new BulkQuoteDataAcknowledgement();
        } else if ("KE".equals(messageType)) {
            message = new OrderAcknowledgement();
        } else if ("KG".equals(messageType)) {
            message = new GlobalCancellationConfirmation();
        } else if ("KI".equals(messageType)) {
            message = new ImprovementOrderAcknowlegment();
        } else if ("KM".equals(messageType)) {
            message = new OrderModificationAcknowledgement();
        } else if ("KN".equals(messageType)) {
            message = new NewComplexOrderInstrumentAcknowledgement();
        } else if ("KO".equals(messageType)) {
            message = new StandardAcknowledgement();
        } else if ("KT".equals(messageType)) {
            message = new ComplexOrderAuctionAcknowledgement();
        } else if ("KY".equals(messageType)) {
            message = new AuctionOrImprovementCancellationAcknowledgement();
        } else if ("KZ".equals(messageType)) {
            message = new OrderCancellationAcknowledgement();
        } else if ("LA".equals(messageType)) {
            message = new BulkQuoteAcknowledgement();
        } else if ("MU".equals(messageType)) {
            message = new TraderStatus();
        } else if ("NC".equals(messageType)) {
            message = new DirectedOrderCancellationNotice();
        } else if ("ND".equals(messageType)) {
            message = new DirectedOrderNotice();
        } else if ("NE".equals(messageType)) {
            message = new ExcludedInstrumentNotice();
        } else if ("NG".equals(messageType)) {
            message = new GroupStateChange();
        } else if ("NL".equals(messageType)) {
            message = new LegExecutionNotice();
        } else if ("NP".equals(messageType)) {
            message = new CancellationOfAllQuotesNotices();
        } else if ("NQ".equals(messageType)) {
            message = new QualityMarketMakerNotification();
        } else if ("NT".equals(messageType)) {
            message = new ExecutionNotice();
        } else if ("NU".equals(messageType)) {
            message = new QuoteNotice();
        } else if ("NX".equals(messageType)) {
            message = new ExecutionCancellationNotice();
        } else if ("NY".equals(messageType)) {
            message = new LegExecutionCancellationNotice();
        } else if ("NZ".equals(messageType)) {
            message = new OrderCancellationNoticeBySystem();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
