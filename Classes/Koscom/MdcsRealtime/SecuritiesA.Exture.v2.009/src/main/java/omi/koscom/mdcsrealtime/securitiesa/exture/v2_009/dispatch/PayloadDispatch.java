package omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.dispatch;

import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.AnnouncementAllMarketMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.AnnouncementKonexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.AnnouncementKosdaqMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.AnnouncementKospiMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.BondsBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.CorporateBondsReferenceMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.IssueEventMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.PreMarketAnnouncementAllMarketMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.PreMarketAnnouncementKonexMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.PreMarketAnnouncementKosdaqMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.PreMarketAnnouncementKospiMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.RegularBondsInstallmentRepaymentDateMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.RepoBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.RepoClassificationDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.RepoTradeAvailabilityPerTermMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.RetailBondsTypeCodeMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesABloxTradeQuotesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesBuyInVolumeMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesClosingDateMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesCurrentMovementMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesDeterminationOfBasePriceMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesDividendYieldPerIndustryMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesElwBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesEquitiesBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesEquitiesChangesOfBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesEquityIndexIndicatorMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesEtnBatchDataMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesEtnEarlyRedemptionMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesEtpConstituentsMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesGroupOrderAcceptanceHaltMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesInvestorActivitiesPerCommoditiesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesInvestorActivitiesPerIndustryMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesInvestorActivitiesPerIssueEodMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesIssueClosingMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesKnockOutElwMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesKnockOutUnderlyingMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesMarketOperationScheduleMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesMarketOperationTsMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesMemberFirmSanctionsMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesMemberInformationMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesMmLpInformationMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesNegotiatedTradeMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesOrderFilledMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesProgramTradingActivityPerInvestorMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesProgramTradingInformationOfTotalAggregatedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesProgramTradingInformationPerIssueAggregatedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesQuantityAllocationMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesQuoteMmLpExcludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesQuoteMmLpIncludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesRandomEndMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesShortSellingMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesSnapshotMmLpExcludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesSnapshotMmLpIncludedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesTopFiveTradersActivitiesMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesTreasuryStocksBatchMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesTreasuryStocksTradedMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application.SecuritiesTriggeringViMessage;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Message;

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
        } else if ("B601S".equals(trCode)) {
            message = new SecuritiesQuoteMmLpExcludedMessage();
        } else if ("B601Q".equals(trCode)) {
            message = new SecuritiesQuoteMmLpExcludedMessage();
        } else if ("B601X".equals(trCode)) {
            message = new SecuritiesQuoteMmLpExcludedMessage();
        } else if ("B702S".equals(trCode)) {
            message = new SecuritiesQuoteMmLpIncludedMessage();
        } else if ("B703S".equals(trCode)) {
            message = new SecuritiesQuoteMmLpIncludedMessage();
        } else if ("B704S".equals(trCode)) {
            message = new SecuritiesQuoteMmLpIncludedMessage();
        } else if ("B705S".equals(trCode)) {
            message = new SecuritiesQuoteMmLpIncludedMessage();
        } else if ("B201S".equals(trCode)) {
            message = new SecuritiesSnapshotMmLpExcludedMessage();
        } else if ("B201Q".equals(trCode)) {
            message = new SecuritiesSnapshotMmLpExcludedMessage();
        } else if ("B202S".equals(trCode)) {
            message = new SecuritiesSnapshotMmLpIncludedMessage();
        } else if ("B203S".equals(trCode)) {
            message = new SecuritiesSnapshotMmLpIncludedMessage();
        } else if ("B204S".equals(trCode)) {
            message = new SecuritiesSnapshotMmLpIncludedMessage();
        } else if ("B205S".equals(trCode)) {
            message = new SecuritiesSnapshotMmLpIncludedMessage();
        } else if ("A301S".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A302S".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A303S".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A304S".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A305S".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A301Q".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("A301X".equals(trCode)) {
            message = new SecuritiesOrderFilledMessage();
        } else if ("C401S".equals(trCode)) {
            message = new SecuritiesNegotiatedTradeMessage();
        } else if ("C402S".equals(trCode)) {
            message = new SecuritiesNegotiatedTradeMessage();
        } else if ("C403S".equals(trCode)) {
            message = new SecuritiesNegotiatedTradeMessage();
        } else if ("C404S".equals(trCode)) {
            message = new SecuritiesNegotiatedTradeMessage();
        } else if ("C405S".equals(trCode)) {
            message = new SecuritiesNegotiatedTradeMessage();
        } else if ("C401Q".equals(trCode)) {
            message = new SecuritiesNegotiatedTradeMessage();
        } else if ("C401X".equals(trCode)) {
            message = new SecuritiesNegotiatedTradeMessage();
        } else if ("A701S".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A702S".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A703S".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A704S".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A705S".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701Q".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701X".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701B".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701M".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701K".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701R".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A702F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A703F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A704F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A705F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A706F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A707F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A708F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A709F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A710F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A711F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A712F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A713F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A715F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A716F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A717F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A718F".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701G".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A701E".equals(trCode)) {
            message = new SecuritiesMarketOperationTsMessage();
        } else if ("A401S".equals(trCode)) {
            message = new SecuritiesDeterminationOfBasePriceMessage();
        } else if ("A403S".equals(trCode)) {
            message = new SecuritiesDeterminationOfBasePriceMessage();
        } else if ("A404S".equals(trCode)) {
            message = new SecuritiesDeterminationOfBasePriceMessage();
        } else if ("A405S".equals(trCode)) {
            message = new SecuritiesDeterminationOfBasePriceMessage();
        } else if ("A401Q".equals(trCode)) {
            message = new SecuritiesDeterminationOfBasePriceMessage();
        } else if ("A401X".equals(trCode)) {
            message = new SecuritiesDeterminationOfBasePriceMessage();
        } else if ("A601S".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A602S".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A603S".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A604S".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A605S".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A601Q".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A601X".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A601G".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("A601E".equals(trCode)) {
            message = new SecuritiesIssueClosingMessage();
        } else if ("M401S".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M402S".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M403S".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M404S".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M405S".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401Q".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401X".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401B".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401M".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401K".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401R".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M402F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M403F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M404F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M405F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M406F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M407F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M408F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M409F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M410F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M411F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M412F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M413F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M415F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M416F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M417F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M418F".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401G".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("M401E".equals(trCode)) {
            message = new SecuritiesMarketOperationScheduleMessage();
        } else if ("A501X".equals(trCode)) {
            message = new SecuritiesRandomEndMessage();
        } else if ("A501G".equals(trCode)) {
            message = new SecuritiesRandomEndMessage();
        } else if ("R801S".equals(trCode)) {
            message = new SecuritiesTriggeringViMessage();
        } else if ("R803S".equals(trCode)) {
            message = new SecuritiesTriggeringViMessage();
        } else if ("R804S".equals(trCode)) {
            message = new SecuritiesTriggeringViMessage();
        } else if ("R805S".equals(trCode)) {
            message = new SecuritiesTriggeringViMessage();
        } else if ("R801Q".equals(trCode)) {
            message = new SecuritiesTriggeringViMessage();
        } else if ("O601S".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O603S".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O604S".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O605S".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O601Q".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O601X".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O601F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O602F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O603F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O604F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O605F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O606F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O607F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O608F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O609F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O610F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O611F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O612F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O613F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O615F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O616F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O617F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("O618F".equals(trCode)) {
            message = new SecuritiesQuantityAllocationMessage();
        } else if ("R301S".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R302S".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R303S".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R304S".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R305S".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R301Q".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R301X".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R301B".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R301M".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R301K".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("R301R".equals(trCode)) {
            message = new SecuritiesMemberFirmSanctionsMessage();
        } else if ("A801S".equals(trCode)) {
            message = new SecuritiesEquitiesChangesOfBatchDataMessage();
        } else if ("A802S".equals(trCode)) {
            message = new SecuritiesEquitiesChangesOfBatchDataMessage();
        } else if ("A803S".equals(trCode)) {
            message = new SecuritiesEquitiesChangesOfBatchDataMessage();
        } else if ("A804S".equals(trCode)) {
            message = new SecuritiesEquitiesChangesOfBatchDataMessage();
        } else if ("A805S".equals(trCode)) {
            message = new SecuritiesEquitiesChangesOfBatchDataMessage();
        } else if ("A801Q".equals(trCode)) {
            message = new SecuritiesEquitiesChangesOfBatchDataMessage();
        } else if ("A801X".equals(trCode)) {
            message = new SecuritiesEquitiesChangesOfBatchDataMessage();
        } else if ("IF01S".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF02S".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF03S".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF04S".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF05S".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF01Q".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF01F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF02F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF03F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF04F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF05F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF06F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF07F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF08F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF09F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF10F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF11F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF12F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF13F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF15F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF16F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF17F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("IF18F".equals(trCode)) {
            message = new SecuritiesGroupOrderAcceptanceHaltMessage();
        } else if ("A001S".equals(trCode)) {
            message = new SecuritiesEquitiesBatchDataMessage();
        } else if ("A002S".equals(trCode)) {
            message = new SecuritiesEquitiesBatchDataMessage();
        } else if ("A003S".equals(trCode)) {
            message = new SecuritiesEquitiesBatchDataMessage();
        } else if ("A004S".equals(trCode)) {
            message = new SecuritiesEquitiesBatchDataMessage();
        } else if ("A005S".equals(trCode)) {
            message = new SecuritiesEquitiesBatchDataMessage();
        } else if ("A001Q".equals(trCode)) {
            message = new SecuritiesEquitiesBatchDataMessage();
        } else if ("A001X".equals(trCode)) {
            message = new SecuritiesEquitiesBatchDataMessage();
        } else if ("I501S".equals(trCode)) {
            message = new SecuritiesClosingDateMessage();
        } else if ("I503S".equals(trCode)) {
            message = new SecuritiesClosingDateMessage();
        } else if ("I504S".equals(trCode)) {
            message = new SecuritiesClosingDateMessage();
        } else if ("I505S".equals(trCode)) {
            message = new SecuritiesClosingDateMessage();
        } else if ("I501Q".equals(trCode)) {
            message = new SecuritiesClosingDateMessage();
        } else if ("I501X".equals(trCode)) {
            message = new SecuritiesClosingDateMessage();
        } else if ("I701S".equals(trCode)) {
            message = new SecuritiesMmLpInformationMessage();
        } else if ("I702S".equals(trCode)) {
            message = new SecuritiesMmLpInformationMessage();
        } else if ("I703S".equals(trCode)) {
            message = new SecuritiesMmLpInformationMessage();
        } else if ("I704S".equals(trCode)) {
            message = new SecuritiesMmLpInformationMessage();
        } else if ("I705S".equals(trCode)) {
            message = new SecuritiesMmLpInformationMessage();
        } else if ("I701Q".equals(trCode)) {
            message = new SecuritiesMmLpInformationMessage();
        } else if ("I701X".equals(trCode)) {
            message = new SecuritiesMmLpInformationMessage();
        } else if ("M900S".equals(trCode)) {
            message = new SecuritiesMemberInformationMessage();
        } else if ("M900Q".equals(trCode)) {
            message = new SecuritiesMemberInformationMessage();
        } else if ("M900X".equals(trCode)) {
            message = new SecuritiesMemberInformationMessage();
        } else if ("A901S".equals(trCode)) {
            message = new SecuritiesTreasuryStocksBatchMessage();
        } else if ("A901Q".equals(trCode)) {
            message = new SecuritiesTreasuryStocksBatchMessage();
        } else if ("A901X".equals(trCode)) {
            message = new SecuritiesTreasuryStocksBatchMessage();
        } else if ("CA01S".equals(trCode)) {
            message = new SecuritiesEquityIndexIndicatorMessage();
        } else if ("CA01Q".equals(trCode)) {
            message = new SecuritiesEquityIndexIndicatorMessage();
        } else if ("P200S".equals(trCode)) {
            message = new SecuritiesDividendYieldPerIndustryMessage();
        } else if ("P200Q".equals(trCode)) {
            message = new SecuritiesDividendYieldPerIndustryMessage();
        } else if ("C001S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIndustryMessage();
        } else if ("C001Q".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIndustryMessage();
        } else if ("C001X".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIndustryMessage();
        } else if ("C101S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("C102S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("C103S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("C104S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("C105S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("C101Q".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("C101X".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("C101G".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerIssueEodMessage();
        } else if ("IC02S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerCommoditiesMessage();
        } else if ("IC03S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerCommoditiesMessage();
        } else if ("IC04S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerCommoditiesMessage();
        } else if ("IC05S".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerCommoditiesMessage();
        } else if ("IC01G".equals(trCode)) {
            message = new SecuritiesInvestorActivitiesPerCommoditiesMessage();
        } else if ("I801S".equals(trCode)) {
            message = new SecuritiesShortSellingMessage();
        } else if ("I803S".equals(trCode)) {
            message = new SecuritiesShortSellingMessage();
        } else if ("I804S".equals(trCode)) {
            message = new SecuritiesShortSellingMessage();
        } else if ("I805S".equals(trCode)) {
            message = new SecuritiesShortSellingMessage();
        } else if ("I801Q".equals(trCode)) {
            message = new SecuritiesShortSellingMessage();
        } else if ("B001S".equals(trCode)) {
            message = new SecuritiesTreasuryStocksTradedMessage();
        } else if ("B001Q".equals(trCode)) {
            message = new SecuritiesTreasuryStocksTradedMessage();
        } else if ("B001X".equals(trCode)) {
            message = new SecuritiesTreasuryStocksTradedMessage();
        } else if ("O401S".equals(trCode)) {
            message = new SecuritiesBuyInVolumeMessage();
        } else if ("O402S".equals(trCode)) {
            message = new SecuritiesBuyInVolumeMessage();
        } else if ("O403S".equals(trCode)) {
            message = new SecuritiesBuyInVolumeMessage();
        } else if ("O404S".equals(trCode)) {
            message = new SecuritiesBuyInVolumeMessage();
        } else if ("O401Q".equals(trCode)) {
            message = new SecuritiesBuyInVolumeMessage();
        } else if ("O401X".equals(trCode)) {
            message = new SecuritiesBuyInVolumeMessage();
        } else if ("A102S".equals(trCode)) {
            message = new SecuritiesElwBatchDataMessage();
        } else if ("A104S".equals(trCode)) {
            message = new SecuritiesEtnBatchDataMessage();
        } else if ("X304S".equals(trCode)) {
            message = new SecuritiesEtnEarlyRedemptionMessage();
        } else if ("V600S".equals(trCode)) {
            message = new SecuritiesEtpConstituentsMessage();
        } else if ("M602S".equals(trCode)) {
            message = new SecuritiesKnockOutElwMessage();
        } else if ("M502S".equals(trCode)) {
            message = new SecuritiesKnockOutUnderlyingMessage();
        } else if ("P001S".equals(trCode)) {
            message = new SecuritiesProgramTradingActivityPerInvestorMessage();
        } else if ("P001Q".equals(trCode)) {
            message = new SecuritiesProgramTradingActivityPerInvestorMessage();
        } else if ("C301S".equals(trCode)) {
            message = new SecuritiesProgramTradingInformationPerIssueAggregatedMessage();
        } else if ("C301Q".equals(trCode)) {
            message = new SecuritiesProgramTradingInformationPerIssueAggregatedMessage();
        } else if ("J001S".equals(trCode)) {
            message = new SecuritiesProgramTradingInformationOfTotalAggregatedMessage();
        } else if ("J001Q".equals(trCode)) {
            message = new SecuritiesProgramTradingInformationOfTotalAggregatedMessage();
        } else if ("B901S".equals(trCode)) {
            message = new SecuritiesTopFiveTradersActivitiesMessage();
        } else if ("B901Q".equals(trCode)) {
            message = new SecuritiesTopFiveTradersActivitiesMessage();
        } else if ("B901X".equals(trCode)) {
            message = new SecuritiesTopFiveTradersActivitiesMessage();
        } else if ("B902S".equals(trCode)) {
            message = new SecuritiesTopFiveTradersActivitiesMessage();
        } else if ("B903S".equals(trCode)) {
            message = new SecuritiesTopFiveTradersActivitiesMessage();
        } else if ("B904S".equals(trCode)) {
            message = new SecuritiesTopFiveTradersActivitiesMessage();
        } else if ("B905S".equals(trCode)) {
            message = new SecuritiesTopFiveTradersActivitiesMessage();
        } else if ("F000S".equals(trCode)) {
            message = new AnnouncementKospiMessage();
        } else if ("F000Q".equals(trCode)) {
            message = new AnnouncementKosdaqMessage();
        } else if ("F000X".equals(trCode)) {
            message = new AnnouncementKonexMessage();
        } else if ("F0909".equals(trCode)) {
            message = new AnnouncementAllMarketMessage();
        } else if ("E900S".equals(trCode)) {
            message = new PreMarketAnnouncementKospiMessage();
        } else if ("E900Q".equals(trCode)) {
            message = new PreMarketAnnouncementKosdaqMessage();
        } else if ("E900X".equals(trCode)) {
            message = new PreMarketAnnouncementKonexMessage();
        } else if ("E9909".equals(trCode)) {
            message = new PreMarketAnnouncementAllMarketMessage();
        } else if ("B501S".equals(trCode)) {
            message = new SecuritiesCurrentMovementMessage();
        } else if ("B501Q".equals(trCode)) {
            message = new SecuritiesCurrentMovementMessage();
        } else if ("B501X".equals(trCode)) {
            message = new SecuritiesCurrentMovementMessage();
        } else if ("B801S".equals(trCode)) {
            message = new SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage();
        } else if ("B801Q".equals(trCode)) {
            message = new SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage();
        } else if ("B801X".equals(trCode)) {
            message = new SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage();
        } else if ("B803S".equals(trCode)) {
            message = new SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage();
        } else if ("B804S".equals(trCode)) {
            message = new SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage();
        } else if ("B805S".equals(trCode)) {
            message = new SecuritiesClosingPriceTradeRemainingQuantityOnQuotesMessage();
        } else if ("IE01S".equals(trCode)) {
            message = new SecuritiesABloxTradeQuotesMessage();
        } else if ("IE01Q".equals(trCode)) {
            message = new SecuritiesABloxTradeQuotesMessage();
        } else if ("IE03S".equals(trCode)) {
            message = new SecuritiesABloxTradeQuotesMessage();
        } else if ("IE04S".equals(trCode)) {
            message = new SecuritiesABloxTradeQuotesMessage();
        } else if ("IE05S".equals(trCode)) {
            message = new SecuritiesABloxTradeQuotesMessage();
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
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
