package omi.nse.nsecm.orderentry.nnfdirect.v6_8;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.AuctionInquiryRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.AuctionInquiryResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.BoxSignOffMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.BoxSignOnRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.BoxSignOnResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.BranchOrderValueLimitUpdateInMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.BranchOrderValueLimitUpdateOutMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.CancelOnLogoutStatusRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.CancelOnLogoutStatusResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.ContingencyBroadcastMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.ControlMessageToTraderMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.ErrorResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.GatewayRouterRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.MessageDownloadRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderEntryInMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderEntryOutMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderEntryRequestTrimmedMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderEntryShortMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderLimitUpdateInMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderLimitUpdateOutMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderModifyCancelRequestTrimmedMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.OrderModifyCancelResponseTrimmedMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.PasswordResetInMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.PasswordResetOutMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.QuickAcknowledgementMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.SecureBoxRegistrationRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.SecurityMasterChangeMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.SecurityStatusChangeMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.SignOnRequestInMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.SignOnRequestOutMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.SignOnResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.SystemInformationMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeConfirmationMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeConfirmationTrimmedMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeInquiryInMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeInquiryOutMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeModificationCancellationStatusRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.TradeModificationCancellationStatusResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UpdateLocalDatabaseRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserOrderValueLimitUpdateInMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserOrderValueLimitUpdateOutMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserUnlockApprovalRejectionMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserUnlockRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.application.UserUnlockRequestedResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.HeaderRecordMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.HeartbeatMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.MessageRecordMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.SecureBoxRegistrationResponseMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.SignOffConfirmationMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.SignOffRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.SystemInformationRequestMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.messages.session.TrailerRecordMessage;
import omi.nse.nsecm.orderentry.nnfdirect.v6_8.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AuctionInquiryRequestMessage::new);
        check(AuctionInquiryResponseMessage::new);
        check(BoxSignOffMessage::new);
        check(BoxSignOnRequestMessage::new);
        check(BoxSignOnResponseMessage::new);
        check(BranchOrderValueLimitUpdateInMessage::new);
        check(BranchOrderValueLimitUpdateOutMessage::new);
        check(CancelOnLogoutStatusRequestMessage::new);
        check(CancelOnLogoutStatusResponseMessage::new);
        check(ContingencyBroadcastMessage::new);
        check(ControlMessageToTraderMessage::new);
        check(ErrorResponseMessage::new);
        check(GatewayRouterRequestMessage::new);
        check(MessageDownloadRequestMessage::new);
        check(OrderEntryInMessage::new);
        check(OrderEntryOutMessage::new);
        check(OrderEntryRequestTrimmedMessage::new);
        check(OrderEntryShortMessage::new);
        check(OrderLimitUpdateInMessage::new);
        check(OrderLimitUpdateOutMessage::new);
        check(OrderModifyCancelRequestTrimmedMessage::new);
        check(OrderModifyCancelResponseTrimmedMessage::new);
        check(PasswordResetInMessage::new);
        check(PasswordResetOutMessage::new);
        check(QuickAcknowledgementMessage::new);
        check(SecureBoxRegistrationRequestMessage::new);
        check(SecurityMasterChangeMessage::new);
        check(SecurityStatusChangeMessage::new);
        check(SignOnRequestInMessage::new);
        check(SignOnRequestOutMessage::new);
        check(SignOnResponseMessage::new);
        check(SystemInformationMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeConfirmationTrimmedMessage::new);
        check(TradeInquiryInMessage::new);
        check(TradeInquiryOutMessage::new);
        check(TradeModificationCancellationStatusRequestMessage::new);
        check(TradeModificationCancellationStatusResponseMessage::new);
        check(UpdateLocalDatabaseHeaderMessage::new);
        check(UpdateLocalDatabaseRequestMessage::new);
        check(UpdateLocalDatabaseTrailerMessage::new);
        check(UserOrderValueLimitUpdateInMessage::new);
        check(UserOrderValueLimitUpdateOutMessage::new);
        check(UserUnlockApprovalRejectionMessage::new);
        check(UserUnlockRequestMessage::new);
        check(UserUnlockRequestedResponseMessage::new);
        check(SystemInformationRequestMessage::new);
        check(SignOffRequestMessage::new);
        check(HeartbeatMessage::new);
        check(SignOffConfirmationMessage::new);
        check(HeaderRecordMessage::new);
        check(MessageRecordMessage::new);
        check(TrailerRecordMessage::new);
        check(SecureBoxRegistrationResponseMessage::new);

        if (failures > 0) {
            System.out.println(failures + " FAILED");
            System.exit(1);
        }
        System.out.println("PASS");
    }

    private static void check(Supplier<Message> create) {
        Message message = create.get();
        String name = message.getClass().getSimpleName();
        int length = message.byteLength();
        Random random = new Random(name.hashCode());
        int offset = 1 + random.nextInt(7);
        byte[] wire = new byte[offset + length + 3];
        random.nextBytes(wire);
        byte[] bytes = Arrays.copyOfRange(wire, offset, offset + length);

        expect(name + " decodes", message.parseFrom(wire, offset) && message.isDecoded());
        expect(name + " keeps its bytes", message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));
        expect(name + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
        Arrays.fill(wire, (byte) 0x5A);
        expect(name + " keeps its bytes when the buffer is reused", Arrays.equals(message.toBytes(), bytes) && message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));

        Message again = create.get();
        again.parseFrom(bytes, 0);
        expect(name + " equals a second decode", message.equals(again) && message.hashCode() == again.hashCode());

        message.clear();
        expect(name + " clears", !message.isDecoded() && message.raw().isEmpty());
        expect(name + " refuses a short buffer", length == 0 || !message.parseFrom(bytes, 1));
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
