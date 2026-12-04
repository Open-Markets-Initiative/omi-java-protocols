package omi.tmx.mx.solaorderentry.sail.v1_21.dispatch;

import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkCommandAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteDataAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.CancellationOfAllQuotesNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ConnectionAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.DisconnectionAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.DisconnectionInstructionAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.EndOfTransmission;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ErrorNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ExcludedInstrumentNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ExecutionCancellationNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.ExecutionNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.GlobalCancellationConfirmation;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.GroupStateChange;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.HeartbeatQuestion;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.InstrumentStateChange;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.LegExecutionCancellationNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.LegExecutionNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.NewStrategyInstrumentAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderCancellationAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderCancellationNoticeByModOrSystem;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderModificationAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderReply;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OutOfSequence;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OversteppedOrderOrQuoteNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.RequestForQuoteWithSideAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.RiskLimitsUsage;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.StandardAcknowledgement;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.TechnicalErrorNotice;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;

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
        if ("TK".equals(messageType)) {
            message = new ConnectionAcknowledgement();
        } else if ("TM".equals(messageType)) {
            message = new DisconnectionInstructionAcknowledgement();
        } else if ("TH".equals(messageType)) {
            message = new HeartbeatQuestion();
        } else if ("TO".equals(messageType)) {
            message = new OutOfSequence();
        } else if ("TE".equals(messageType)) {
            message = new TechnicalErrorNotice();
        } else if ("TL".equals(messageType)) {
            message = new DisconnectionAcknowledgement();
        } else if ("TT".equals(messageType)) {
            message = new EndOfTransmission();
        } else if ("AE".equals(messageType)) {
            message = new OrderReply();
        } else if ("ER".equals(messageType)) {
            message = new ErrorNotice();
        } else if ("KD".equals(messageType)) {
            message = new BulkQuoteDataAcknowledgement();
        } else if ("KE".equals(messageType)) {
            message = new OrderAcknowledgement();
        } else if ("KG".equals(messageType)) {
            message = new GlobalCancellationConfirmation();
        } else if ("KM".equals(messageType)) {
            message = new OrderModificationAcknowledgement();
        } else if ("KN".equals(messageType)) {
            message = new NewStrategyInstrumentAcknowledgement();
        } else if ("KO".equals(messageType)) {
            message = new StandardAcknowledgement();
        } else if ("KZ".equals(messageType)) {
            message = new OrderCancellationAcknowledgement();
        } else if ("LA".equals(messageType)) {
            message = new BulkQuoteAcknowledgement();
        } else if ("LB".equals(messageType)) {
            message = new BulkCommandAcknowledgement();
        } else if ("MN".equals(messageType)) {
            message = new RiskLimitsUsage();
        } else if ("NE".equals(messageType)) {
            message = new ExcludedInstrumentNotice();
        } else if ("NG".equals(messageType)) {
            message = new GroupStateChange();
        } else if ("NI".equals(messageType)) {
            message = new InstrumentStateChange();
        } else if ("NL".equals(messageType)) {
            message = new LegExecutionNotice();
        } else if ("NO".equals(messageType)) {
            message = new OversteppedOrderOrQuoteNotice();
        } else if ("NP".equals(messageType)) {
            message = new CancellationOfAllQuotesNotice();
        } else if ("NT".equals(messageType)) {
            message = new ExecutionNotice();
        } else if ("NX".equals(messageType)) {
            message = new ExecutionCancellationNotice();
        } else if ("NY".equals(messageType)) {
            message = new LegExecutionCancellationNotice();
        } else if ("NZ".equals(messageType)) {
            message = new OrderCancellationNoticeByModOrSystem();
        } else if ("QW".equals(messageType)) {
            message = new RequestForQuoteWithSideAcknowledgement();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
