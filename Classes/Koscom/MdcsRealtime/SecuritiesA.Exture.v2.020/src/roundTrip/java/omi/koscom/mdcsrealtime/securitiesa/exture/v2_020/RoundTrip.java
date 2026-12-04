package omi.koscom.mdcsrealtime.securitiesa.exture.v2_020;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.AnnouncementAllMarketMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.AnnouncementKonexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.AnnouncementKosdaqMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.AnnouncementKospiMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.BondsBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.CorporateBondsReferenceMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.IssueEventMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.PreMarketAnnouncementAllMarketMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.PreMarketAnnouncementKonexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.PreMarketAnnouncementKosdaqMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.PreMarketAnnouncementKospiMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.RegularBondsInstallmentRepaymentDateMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.RepoBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.RepoClassificationDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.RepoTradeAvailabilityPerTermMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.RetailBondsTypeCodeMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesABloxTradeQuotesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesBuyInVolumeMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesClosingDateMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesCurrentMovementMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesDeterminationOfBasePriceMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesDividendYieldPerIndustryMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesElwBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesEquitiesBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesEquitiesChangesOfBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesEquityIndexIndicatorMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesEtnBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesEtnEarlyRedemptionMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesEtpConstituentsMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesGroupOrderAcceptanceHaltMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerCommoditiesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerIndustryMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerIssueEodMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesIssueClosingMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesKnockOutElwMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesKnockOutUnderlyingMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesMarketOperationScheduleMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesMarketOperationTsMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesMemberFirmSanctionsMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesMemberInformationMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesMmLpInformationMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesNegotiatedTradeMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesOrderFilledMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesProgramTradingActivityPerInvestorMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesProgramTradingInformationOfTotalAggregatedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesProgramTradingInformationPerIssueAggregatedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesQuantityAllocationMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesQuoteMmLpExcludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesQuoteMmLpIncludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesRandomEndMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesShortSellingMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesSnapshotMmLpExcludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesSnapshotMmLpIncludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesTopFiveTradersActivitiesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesTreasuryStocksBatchMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesTreasuryStocksTradedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application.SecuritiesTriggeringViMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AnnouncementAllMarketMessage::new);
        check(AnnouncementKonexMessage::new);
        check(AnnouncementKosdaqMessage::new);
        check(AnnouncementKospiMessage::new);
        check(BondIndexKrxMessage::new);
        check(BondKtbIndexMessage::new);
        check(BondKtbIndexTermStructureMessage::new);
        check(BondPrimeIndexMessage::new);
        check(BondsBatchDataMessage::new);
        check(CorporateBondsReferenceMessage::new);
        check(GlobalIndexMessage::new);
        check(IssueEventMessage::new);
        check(KrxEstimatedIndexMessage::new);
        check(KrxIndexMessage::new);
        check(PollingDataMessage::new);
        check(PreMarketAnnouncementAllMarketMessage::new);
        check(PreMarketAnnouncementKonexMessage::new);
        check(PreMarketAnnouncementKosdaqMessage::new);
        check(PreMarketAnnouncementKospiMessage::new);
        check(RegularBondsInstallmentRepaymentDateMessage::new);
        check(RepoBatchDataMessage::new);
        check(RepoClassificationDataMessage::new);
        check(RepoTradeAvailabilityPerTermMessage::new);
        check(RetailBondsTypeCodeMessage::new);
        check(SecuritiesABloxTradeQuotesMessage::new);
        check(SecuritiesBuyInVolumeMessage::new);
        check(SecuritiesClosingDateMessage::new);
        check(SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage::new);
        check(SecuritiesCurrentMovementMessage::new);
        check(SecuritiesDeterminationOfBasePriceMessage::new);
        check(SecuritiesDividendYieldPerIndustryMessage::new);
        check(SecuritiesElwBatchDataMessage::new);
        check(SecuritiesEquitiesBatchDataMessage::new);
        check(SecuritiesEquitiesChangesOfBatchDataMessage::new);
        check(SecuritiesEquityIndexIndicatorMessage::new);
        check(SecuritiesEtnBatchDataMessage::new);
        check(SecuritiesEtnEarlyRedemptionMessage::new);
        check(SecuritiesEtpConstituentsMessage::new);
        check(SecuritiesGroupOrderAcceptanceHaltMessage::new);
        check(SecuritiesInvestorActivitiesPerCommoditiesMessage::new);
        check(SecuritiesInvestorActivitiesPerIndustryMessage::new);
        check(SecuritiesInvestorActivitiesPerIssueEodMessage::new);
        check(SecuritiesIssueClosingMessage::new);
        check(SecuritiesKnockOutElwMessage::new);
        check(SecuritiesKnockOutUnderlyingMessage::new);
        check(SecuritiesMarketOperationScheduleMessage::new);
        check(SecuritiesMarketOperationTsMessage::new);
        check(SecuritiesMemberFirmSanctionsMessage::new);
        check(SecuritiesMemberInformationMessage::new);
        check(SecuritiesMmLpInformationMessage::new);
        check(SecuritiesNegotiatedTradeMessage::new);
        check(SecuritiesOrderFilledMessage::new);
        check(SecuritiesProgramTradingActivityPerInvestorMessage::new);
        check(SecuritiesProgramTradingInformationOfTotalAggregatedMessage::new);
        check(SecuritiesProgramTradingInformationPerIssueAggregatedMessage::new);
        check(SecuritiesQuantityAllocationMessage::new);
        check(SecuritiesQuoteMmLpExcludedMessage::new);
        check(SecuritiesQuoteMmLpIncludedMessage::new);
        check(SecuritiesRandomEndMessage::new);
        check(SecuritiesShortSellingMessage::new);
        check(SecuritiesSnapshotMmLpExcludedMessage::new);
        check(SecuritiesSnapshotMmLpIncludedMessage::new);
        check(SecuritiesTopFiveTradersActivitiesMessage::new);
        check(SecuritiesTreasuryStocksBatchMessage::new);
        check(SecuritiesTreasuryStocksTradedMessage::new);
        check(SecuritiesTriggeringViMessage::new);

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
