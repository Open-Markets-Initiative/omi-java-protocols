package omi.koscom.mdcsrealtime.bonda.exture.v2_020;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BabyBondsOrderFilledPlusQuoteMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BabyBondsQuoteMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BabyBondsReportingMarketYieldMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondsBatchDataMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondsCreditRatingInformationMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondsIsinInformationTextMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondsIsinIssueInformationMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondsNegotiatedTradeDataMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondsOrderFilledMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.BondsTotalRemainingVolumeOnQuotesMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.CorporateBondsReferenceMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.GeneralBondsKtbOrderFilledPlusQuoteMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.InvestorActivitiesPerBondTypesMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.IssueClosingMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.IssueEventMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.KtbAverageYieldMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.KtbConfirmedInfoForWitMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.KtbShortTermYieldMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.MarketOperationScheduleMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.MarketOperationTsMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.MemberFirmSanctionsMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RegularBondsDisclosureBasicExchangeRateMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RegularBondsInstallmentRepaymentDateMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RegularBondsKtbQuoteMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RepoBatchDataMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RepoClassificationDataMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RepoNegotiatedTradeDataMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RepoOrderFilledPlusQuoteMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RepoQuoteMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RepoTradeAvailabilityPerTermMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application.RetailBondsTypeCodeMessage;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BabyBondsOrderFilledPlusQuoteMessage::new);
        check(BabyBondsQuoteMessage::new);
        check(BabyBondsReportingMarketYieldMessage::new);
        check(BondIndexKrxMessage::new);
        check(BondKtbIndexMessage::new);
        check(BondKtbIndexTermStructureMessage::new);
        check(BondPrimeIndexMessage::new);
        check(BondsBatchDataMessage::new);
        check(BondsCreditRatingInformationMessage::new);
        check(BondsIsinInformationTextMessage::new);
        check(BondsIsinIssueInformationMessage::new);
        check(BondsNegotiatedTradeDataMessage::new);
        check(BondsOrderFilledMessage::new);
        check(BondsTotalRemainingVolumeOnQuotesMessage::new);
        check(CorporateBondsReferenceMessage::new);
        check(GeneralBondsKtbOrderFilledPlusQuoteMessage::new);
        check(GlobalIndexMessage::new);
        check(InvestorActivitiesPerBondTypesMessage::new);
        check(IssueClosingMessage::new);
        check(IssueEventMessage::new);
        check(KrxEstimatedIndexMessage::new);
        check(KrxIndexMessage::new);
        check(KtbAverageYieldMessage::new);
        check(KtbConfirmedInfoForWitMessage::new);
        check(KtbShortTermYieldMessage::new);
        check(MarketOperationScheduleMessage::new);
        check(MarketOperationTsMessage::new);
        check(MemberFirmSanctionsMessage::new);
        check(PollingDataMessage::new);
        check(RegularBondsDisclosureBasicExchangeRateMessage::new);
        check(RegularBondsInstallmentRepaymentDateMessage::new);
        check(RegularBondsKtbQuoteMessage::new);
        check(RepoBatchDataMessage::new);
        check(RepoClassificationDataMessage::new);
        check(RepoNegotiatedTradeDataMessage::new);
        check(RepoOrderFilledPlusQuoteMessage::new);
        check(RepoQuoteMessage::new);
        check(RepoTradeAvailabilityPerTermMessage::new);
        check(RetailBondsTypeCodeMessage::new);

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
