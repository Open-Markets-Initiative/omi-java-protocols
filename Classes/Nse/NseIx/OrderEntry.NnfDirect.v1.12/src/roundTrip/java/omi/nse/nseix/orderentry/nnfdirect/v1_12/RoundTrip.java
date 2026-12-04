package omi.nse.nseix.orderentry.nnfdirect.v1_12;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOffMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOnRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BoxSignOnRequestOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.BranchOrderValueLimitUpdateRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.CollateralUserStatusChangeResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ContingencyBroadcastMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ControlMessageToTraderMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.DealerLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.DownloadRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.GatewayRouterRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.GatewayRouterResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.GiveupConfirmationMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.MbaInquiryRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.MbaInquiryResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderInquiryRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderInquiryResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NltOrderMessageToTraderMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.NormalOrderLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.PriceModificationMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ResetUserPasswordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.ResetUserPasswordResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SignOffRequestOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SignOnRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderEntryRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SpreadOrderResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SystemInformationInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.SystemInformationOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.TradeInquiryMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.TradeInquiryResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockApproveMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockConfirmMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserAddressUnlockRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserOrderValueLimitUpdateMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.application.UserTradeModifyCancelStatusChangeResponseMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.HeaderRecordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.HeartbeatMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.NltTrailerRecordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.SecureBoxRegistrationResponseOutMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.SignOffRequestInMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.messages.session.TrailerRecordMessage;
import omi.nse.nseix.orderentry.nnfdirect.v1_12.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BoxSignOffMessage::new);
        check(BoxSignOnRequestInMessage::new);
        check(BoxSignOnRequestOutMessage::new);
        check(BranchOrderValueLimitUpdateRequestMessage::new);
        check(CollateralUserStatusChangeRequestMessage::new);
        check(CollateralUserStatusChangeResponseMessage::new);
        check(ContingencyBroadcastMessage::new);
        check(ControlMessageToTraderMessage::new);
        check(DealerLimitUpdateMessage::new);
        check(DownloadRequestMessage::new);
        check(GatewayRouterRequestMessage::new);
        check(GatewayRouterResponseMessage::new);
        check(GiveupConfirmationMessage::new);
        check(MbaInquiryRequestMessage::new);
        check(MbaInquiryResponseMessage::new);
        check(NltOrderInquiryRequestMessage::new);
        check(NltOrderInquiryResponseMessage::new);
        check(NltOrderMessageToTraderMessage::new);
        check(NormalOrderLimitUpdateMessage::new);
        check(PriceModificationMessage::new);
        check(ResetUserPasswordMessage::new);
        check(ResetUserPasswordResponseMessage::new);
        check(SecureBoxRegistrationRequestInMessage::new);
        check(SignOffRequestOutMessage::new);
        check(SignOnRequestInMessage::new);
        check(SpreadOrderEntryRequestMessage::new);
        check(SpreadOrderLimitUpdateMessage::new);
        check(SpreadOrderResponseMessage::new);
        check(SystemInformationInMessage::new);
        check(SystemInformationOutMessage::new);
        check(TradeInquiryMessage::new);
        check(TradeInquiryResponseMessage::new);
        check(UpdateLocalDatabaseHeaderMessage::new);
        check(UpdateLocalDatabaseInMessage::new);
        check(UpdateLocalDatabaseTrailerMessage::new);
        check(UserAddressUnlockApproveMessage::new);
        check(UserAddressUnlockConfirmMessage::new);
        check(UserAddressUnlockRequestMessage::new);
        check(UserOrderValueLimitUpdateMessage::new);
        check(UserTradeModifyCancelStatusChangeRequestMessage::new);
        check(UserTradeModifyCancelStatusChangeResponseMessage::new);
        check(SignOffRequestInMessage::new);
        check(HeartbeatMessage::new);
        check(HeaderRecordMessage::new);
        check(TrailerRecordMessage::new);
        check(SecureBoxRegistrationResponseOutMessage::new);
        check(NltTrailerRecordMessage::new);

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
