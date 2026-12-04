package omi.box.boxoptions.solaorderentry.sail.v2_25.dispatch;

import java.util.Optional;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.AuctionEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuote;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.BulkQuoteData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ComplexOrderAuctionEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedOrderAcceptation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DirectedRoutedOrderRejectionAndQuote;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.DisconnectionInstruction;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutingParticipantConnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ExecutingParticipantDisconnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.GlobalCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.HeartbeatResponse;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ImprovementOrderCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.ImprovementOrderEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.MarketMakerProtectionSubscription;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.NewComplexOrderInstrument;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.OrderModification;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.RequestForQuote;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.UserConnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.UserDisconnection;
import omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application.UserGlobalCancellation;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;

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
        } else if ("TD".equals(messageType)) {
            message = new UserDisconnection();
        } else if ("TA".equals(messageType)) {
            message = new DisconnectionInstruction();
        } else if ("TI".equals(messageType)) {
            message = new HeartbeatResponse();
        } else if ("BD".equals(messageType)) {
            message = new BulkQuoteData();
        } else if ("GC".equals(messageType)) {
            message = new GlobalCancellation();
        } else if ("GZ".equals(messageType)) {
            message = new UserGlobalCancellation();
        } else if ("KQ".equals(messageType)) {
            message = new DirectedRoutedOrderRejectionAndQuote();
        } else if ("OA".equals(messageType)) {
            message = new AuctionEntry();
        } else if ("OD".equals(messageType)) {
            message = new DirectedOrderAcceptation();
        } else if ("OE".equals(messageType)) {
            message = new OrderEntry();
        } else if ("OI".equals(messageType)) {
            message = new ImprovementOrderEntry();
        } else if ("OM".equals(messageType)) {
            message = new OrderModification();
        } else if ("ON".equals(messageType)) {
            message = new NewComplexOrderInstrument();
        } else if ("OT".equals(messageType)) {
            message = new ComplexOrderAuctionEntry();
        } else if ("QP".equals(messageType)) {
            message = new BulkQuote();
        } else if ("RE".equals(messageType)) {
            message = new ExecutingParticipantConnection();
        } else if ("RF".equals(messageType)) {
            message = new ExecutingParticipantDisconnection();
        } else if ("RP".equals(messageType)) {
            message = new MarketMakerProtectionSubscription();
        } else if ("RQ".equals(messageType)) {
            message = new RequestForQuote();
        } else if ("XE".equals(messageType)) {
            message = new OrderCancellation();
        } else if ("XI".equals(messageType)) {
            message = new ImprovementOrderCancellation();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
