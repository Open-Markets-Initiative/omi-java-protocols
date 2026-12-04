package omi.nse.nsefo.orderentry.nnfdirect.v9_50;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoardLotInTrimmedMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOffMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOnRequestInMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BoxSignOnRequestOutMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BranchOrderValueLimitUpdateMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BranchOrderValueLimitUpdateResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.BroadcastJournalVctMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.CollateralUserStatusChangeRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.CollateralUserStatusChangeResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ContingencyBroadcastMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ControlMessageToTraderMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.DealerLimitUpdateMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.DownloadRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.EnhancedMarketStatisticsReportMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ErrorResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ExchangePortfolioRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ExchangePortfolioResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.GatewayRouterRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.GiveupConfirmationMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.GlobalContractsMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.GlobalIndicesMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.IndustryIndexReportMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.InstrumentMasterChangeMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.KillSwitchRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.MarketIndexReportMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.NormalOrderLimitUpdateMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderCancellationRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderConfirmationMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderConfirmationTrimmedMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderEntryRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderModificationConfirmationMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderModificationRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderModifyCancelTrimmedMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.OrderResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ParticipantMasterChangeMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.PriceModificationMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.QuickAcknowledgementMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ResetUserPasswordMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.ResetUserPasswordResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SectorIndexReportMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SecureBoxRegistrationRequestInMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SecurityMasterChangeMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SecurityStatusChangeMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SignOffRequestOutMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SignOnRequestInMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SignOnRequestOutMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SpreadOrderEntryMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SpreadOrderLimitUpdateMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SpreadOrderResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SystemInformationInMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.SystemInformationOutMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.TradeConfirmationMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.TradeConfirmationTrimmedMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.TradeInquiryMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UpdateLocalDatabaseHeaderMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UpdateLocalDatabaseInMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UpdateLocalDatabaseTrailerMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserAddressUnlockApproveMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserAddressUnlockConfirmMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserAddressUnlockRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserOrderLimitUpdateMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserOrderValueLimitUpdateMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserTradeModifyCancelStatusChangeRequestMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.application.UserTradeModifyCancelStatusChangeResponseMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.session.HeaderRecordMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.session.HeartbeatMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.session.SecureBoxRegistrationResponseOutMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.session.SignOffRequestInMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.messages.session.TrailerRecordMessage;
import omi.nse.nsefo.orderentry.nnfdirect.v9_50.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BoardLotInTrimmedMessage::new);
        check(BoxSignOffMessage::new);
        check(BoxSignOnRequestInMessage::new);
        check(BoxSignOnRequestOutMessage::new);
        check(BranchOrderValueLimitUpdateMessage::new);
        check(BranchOrderValueLimitUpdateResponseMessage::new);
        check(BroadcastJournalVctMessage::new);
        check(CollateralUserStatusChangeRequestMessage::new);
        check(CollateralUserStatusChangeResponseMessage::new);
        check(ContingencyBroadcastMessage::new);
        check(ControlMessageToTraderMessage::new);
        check(DealerLimitUpdateMessage::new);
        check(DownloadRequestMessage::new);
        check(EnhancedMarketStatisticsReportMessage::new);
        check(ErrorResponseMessage::new);
        check(ExchangePortfolioRequestMessage::new);
        check(ExchangePortfolioResponseMessage::new);
        check(GatewayRouterRequestMessage::new);
        check(GiveupConfirmationMessage::new);
        check(GlobalContractsMessage::new);
        check(GlobalIndicesMessage::new);
        check(IndustryIndexReportMessage::new);
        check(InstrumentMasterChangeMessage::new);
        check(KillSwitchRequestMessage::new);
        check(MarketIndexReportMessage::new);
        check(NormalOrderLimitUpdateMessage::new);
        check(OrderCancellationRequestMessage::new);
        check(OrderConfirmationMessage::new);
        check(OrderConfirmationTrimmedMessage::new);
        check(OrderEntryRequestMessage::new);
        check(OrderModificationConfirmationMessage::new);
        check(OrderModificationRequestMessage::new);
        check(OrderModifyCancelTrimmedMessage::new);
        check(OrderResponseMessage::new);
        check(ParticipantMasterChangeMessage::new);
        check(PriceModificationMessage::new);
        check(QuickAcknowledgementMessage::new);
        check(ResetUserPasswordMessage::new);
        check(ResetUserPasswordResponseMessage::new);
        check(SectorIndexReportMessage::new);
        check(SecureBoxRegistrationRequestInMessage::new);
        check(SecurityMasterChangeMessage::new);
        check(SecurityStatusChangeMessage::new);
        check(SignOffRequestOutMessage::new);
        check(SignOnRequestInMessage::new);
        check(SignOnRequestOutMessage::new);
        check(SpreadOrderEntryMessage::new);
        check(SpreadOrderLimitUpdateMessage::new);
        check(SpreadOrderResponseMessage::new);
        check(SystemInformationInMessage::new);
        check(SystemInformationOutMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeConfirmationTrimmedMessage::new);
        check(TradeInquiryMessage::new);
        check(UpdateLocalDatabaseHeaderMessage::new);
        check(UpdateLocalDatabaseInMessage::new);
        check(UpdateLocalDatabaseTrailerMessage::new);
        check(UserAddressUnlockApproveMessage::new);
        check(UserAddressUnlockConfirmMessage::new);
        check(UserAddressUnlockRequestMessage::new);
        check(UserOrderLimitUpdateMessage::new);
        check(UserOrderValueLimitUpdateMessage::new);
        check(UserTradeModifyCancelStatusChangeRequestMessage::new);
        check(UserTradeModifyCancelStatusChangeResponseMessage::new);
        check(SignOffRequestInMessage::new);
        check(HeartbeatMessage::new);
        check(HeaderRecordMessage::new);
        check(TrailerRecordMessage::new);
        check(SecureBoxRegistrationResponseOutMessage::new);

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
