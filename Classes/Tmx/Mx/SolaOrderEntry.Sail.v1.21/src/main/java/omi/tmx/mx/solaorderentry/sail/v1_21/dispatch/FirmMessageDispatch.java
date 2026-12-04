package omi.tmx.mx.solaorderentry.sail.v1_21.dispatch;

import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuote;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteData;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuoteParticipantBqpProtectionSubscription;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice10Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice10Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice10Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice4Quantity8;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice6Quantity8;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity2;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity4;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity6;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.BulkQuotePrice8Quantity8;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.CrossEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.DisconnectionInstruction;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.FirmRiskConfig;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.GlobalCancellation;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.HeartbeatResponse;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.NewStrategyInstrument;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderCancellation;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderModification;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.OrderRequest;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.RequestForQuote;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.SailRequestForQuoteWithSide;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.SetGlobalRiskLimits;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.SetGroupRiskLimits;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.UserConnection;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.UserDisconnection;
import omi.tmx.mx.solaorderentry.sail.v1_21.messages.application.UserGlobalCancellation;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;

/**
 * Selects the message a Firm Message branch holds by its Message Type.
 */
public final class FirmMessageDispatch {

    private FirmMessageDispatch() {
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
        if ("TC".equals(messageType)) {
            message = new UserConnection();
        } else if ("TA".equals(messageType)) {
            message = new DisconnectionInstruction();
        } else if ("TI".equals(messageType)) {
            message = new HeartbeatResponse();
        } else if ("TD".equals(messageType)) {
            message = new UserDisconnection();
        } else if ("AF".equals(messageType)) {
            message = new OrderRequest();
        } else if ("BD".equals(messageType)) {
            message = new BulkQuoteData();
        } else if ("CR".equals(messageType)) {
            message = new FirmRiskConfig();
        } else if ("GC".equals(messageType)) {
            message = new GlobalCancellation();
        } else if ("GZ".equals(messageType)) {
            message = new UserGlobalCancellation();
        } else if ("MK".equals(messageType)) {
            message = new SetGroupRiskLimits();
        } else if ("ML".equals(messageType)) {
            message = new SetGlobalRiskLimits();
        } else if ("OE".equals(messageType)) {
            message = new OrderEntry();
        } else if ("OM".equals(messageType)) {
            message = new OrderModification();
        } else if ("ON".equals(messageType)) {
            message = new NewStrategyInstrument();
        } else if ("OX".equals(messageType)) {
            message = new CrossEntry();
        } else if ("QA".equals(messageType)) {
            message = new BulkQuotePrice4Quantity2();
        } else if ("QB".equals(messageType)) {
            message = new BulkQuotePrice6Quantity2();
        } else if ("QC".equals(messageType)) {
            message = new BulkQuotePrice8Quantity2();
        } else if ("QD".equals(messageType)) {
            message = new BulkQuotePrice10Quantity2();
        } else if ("QE".equals(messageType)) {
            message = new BulkQuotePrice4Quantity4();
        } else if ("QF".equals(messageType)) {
            message = new BulkQuotePrice6Quantity4();
        } else if ("QG".equals(messageType)) {
            message = new BulkQuotePrice8Quantity4();
        } else if ("QH".equals(messageType)) {
            message = new BulkQuotePrice10Quantity4();
        } else if ("QI".equals(messageType)) {
            message = new BulkQuotePrice4Quantity6();
        } else if ("QJ".equals(messageType)) {
            message = new BulkQuotePrice6Quantity6();
        } else if ("QK".equals(messageType)) {
            message = new BulkQuotePrice8Quantity6();
        } else if ("QL".equals(messageType)) {
            message = new BulkQuotePrice10Quantity6();
        } else if ("QM".equals(messageType)) {
            message = new BulkQuotePrice4Quantity8();
        } else if ("QN".equals(messageType)) {
            message = new BulkQuotePrice6Quantity8();
        } else if ("QO".equals(messageType)) {
            message = new BulkQuotePrice8Quantity8();
        } else if ("QP".equals(messageType)) {
            message = new BulkQuote();
        } else if ("QS".equals(messageType)) {
            message = new SailRequestForQuoteWithSide();
        } else if ("RP".equals(messageType)) {
            message = new BulkQuoteParticipantBqpProtectionSubscription();
        } else if ("RQ".equals(messageType)) {
            message = new RequestForQuote();
        } else if ("XE".equals(messageType)) {
            message = new OrderCancellation();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
