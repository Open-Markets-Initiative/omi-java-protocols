package omi.koscom.mdcsrealtime.bonda.exture.v2_020.dispatch;

import java.util.Optional;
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

/**
 * Selects the message a Payload branch holds by its Tr Code.
 */
public final class PayloadDispatch {

    private PayloadDispatch() {
    }

    /**
     * Decodes the message a Tr Code selects.
     *
     * @param trCode the value read ahead of the message
     * @param data the bytes holding the message
     * @param offset where the message starts
     * @param end the index just past the last byte the message may read
     * @return the selected message, decoded where its bytes allow, or empty when the value selects no message this library decodes
     */
    public static Optional<Message> decode(String trCode, byte[] data, int offset, int end) {
        Message message;
        if ("I2000".equals(trCode)) {
            message = new PollingDataMessage();
        } else if ("IA000".equals(trCode)) {
            message = new KrxIndexMessage();
        } else if ("IB000".equals(trCode)) {
            message = new KrxEstimatedIndexMessage();
        } else if ("J2000".equals(trCode)) {
            message = new GlobalIndexMessage();
        } else if ("J4000".equals(trCode)) {
            message = new BondPrimeIndexMessage();
        } else if ("K1000".equals(trCode)) {
            message = new BondKtbIndexMessage();
        } else if ("K8000".equals(trCode)) {
            message = new BondKtbIndexTermStructureMessage();
        } else if ("IG000".equals(trCode)) {
            message = new BondIndexKrxMessage();
        } else if ("A701S".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A702S".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A703S".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A704S".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A705S".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701Q".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701X".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701B".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701M".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701K".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701R".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A702F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A703F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A704F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A705F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A706F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A707F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A708F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A709F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A710F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A711F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A712F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A713F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A715F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A716F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A717F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A718F".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701G".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("A701E".equals(trCode)) {
            message = new MarketOperationTsMessage();
        } else if ("M401S".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M402S".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M403S".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M404S".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M405S".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401Q".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401X".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401B".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401M".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401K".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401R".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M402F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M403F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M404F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M405F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M406F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M407F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M408F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M409F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M410F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M411F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M412F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M413F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M415F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M416F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M417F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M418F".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401G".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("M401E".equals(trCode)) {
            message = new MarketOperationScheduleMessage();
        } else if ("A601B".equals(trCode)) {
            message = new IssueClosingMessage();
        } else if ("A601M".equals(trCode)) {
            message = new IssueClosingMessage();
        } else if ("A601K".equals(trCode)) {
            message = new IssueClosingMessage();
        } else if ("A601R".equals(trCode)) {
            message = new IssueClosingMessage();
        } else if ("R301S".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R302S".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R303S".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R304S".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R305S".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R301Q".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R301X".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R301B".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R301M".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R301K".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("R301R".equals(trCode)) {
            message = new MemberFirmSanctionsMessage();
        } else if ("B601B".equals(trCode)) {
            message = new RegularBondsKtbQuoteMessage();
        } else if ("B601K".equals(trCode)) {
            message = new RegularBondsKtbQuoteMessage();
        } else if ("A301B".equals(trCode)) {
            message = new BondsOrderFilledMessage();
        } else if ("A301M".equals(trCode)) {
            message = new BondsOrderFilledMessage();
        } else if ("A301K".equals(trCode)) {
            message = new BondsOrderFilledMessage();
        } else if ("G701B".equals(trCode)) {
            message = new GeneralBondsKtbOrderFilledPlusQuoteMessage();
        } else if ("G701K".equals(trCode)) {
            message = new GeneralBondsKtbOrderFilledPlusQuoteMessage();
        } else if ("C401B".equals(trCode)) {
            message = new BondsNegotiatedTradeDataMessage();
        } else if ("C401K".equals(trCode)) {
            message = new BondsNegotiatedTradeDataMessage();
        } else if ("C401R".equals(trCode)) {
            message = new RepoNegotiatedTradeDataMessage();
        } else if ("A001B".equals(trCode)) {
            message = new BondsBatchDataMessage();
        } else if ("A001R".equals(trCode)) {
            message = new RepoBatchDataMessage();
        } else if ("I601S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I602S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I603S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I604S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I605S".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I601Q".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I601X".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I601B".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I601M".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I601K".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("I601R".equals(trCode)) {
            message = new IssueEventMessage();
        } else if ("F901B".equals(trCode)) {
            message = new CorporateBondsReferenceMessage();
        } else if ("F901M".equals(trCode)) {
            message = new CorporateBondsReferenceMessage();
        } else if ("BN01B".equals(trCode)) {
            message = new RegularBondsInstallmentRepaymentDateMessage();
        } else if ("CB01R".equals(trCode)) {
            message = new RepoClassificationDataMessage();
        } else if ("S001R".equals(trCode)) {
            message = new RepoTradeAvailabilityPerTermMessage();
        } else if ("G300B".equals(trCode)) {
            message = new RetailBondsTypeCodeMessage();
        } else if ("G001M".equals(trCode)) {
            message = new BabyBondsReportingMarketYieldMessage();
        } else if ("PA01K".equals(trCode)) {
            message = new KtbConfirmedInfoForWitMessage();
        } else if ("PB01K".equals(trCode)) {
            message = new KtbShortTermYieldMessage();
        } else if ("PC01K".equals(trCode)) {
            message = new KtbAverageYieldMessage();
        } else if ("JA077".equals(trCode)) {
            message = new BondsCreditRatingInformationMessage();
        } else if ("R401B".equals(trCode)) {
            message = new RegularBondsDisclosureBasicExchangeRateMessage();
        } else if ("P401B".equals(trCode)) {
            message = new InvestorActivitiesPerBondTypesMessage();
        } else if ("P401M".equals(trCode)) {
            message = new InvestorActivitiesPerBondTypesMessage();
        } else if ("P401K".equals(trCode)) {
            message = new InvestorActivitiesPerBondTypesMessage();
        } else if ("J9077".equals(trCode)) {
            message = new BondsIsinIssueInformationMessage();
        } else if ("JB077".equals(trCode)) {
            message = new BondsIsinInformationTextMessage();
        } else if ("B601M".equals(trCode)) {
            message = new BabyBondsQuoteMessage();
        } else if ("B601R".equals(trCode)) {
            message = new RepoQuoteMessage();
        } else if ("OA01B".equals(trCode)) {
            message = new BondsTotalRemainingVolumeOnQuotesMessage();
        } else if ("OA01M".equals(trCode)) {
            message = new BondsTotalRemainingVolumeOnQuotesMessage();
        } else if ("G701M".equals(trCode)) {
            message = new BabyBondsOrderFilledPlusQuoteMessage();
        } else if ("G701R".equals(trCode)) {
            message = new RepoOrderFilledPlusQuoteMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
