package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.dispatch;

import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.BondsBatchDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.CorporateBondsReferenceMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.EquityDerivativesUnderlyingSnapshotKosdaqMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.EquityDerivativesUnderlyingSnapshotKospiMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.IssueEventMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.RegularBondsInstallmentRepaymentDateMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.RepoBatchDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.RepoClassificationDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.RepoTradeAvailabilityPerTermMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.RetailBondsTypeCodeMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.SecuritiesClosingDateMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.SecuritiesDividendYieldPerIndustryMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.SecuritiesEquitiesBatchDataMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.SecuritiesEquityIndexIndicatorMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.SecuritiesMemberInformationMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.SecuritiesMmLpInformationMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application.SecuritiesTreasuryStocksBatchMessage;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;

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
        } else if ("B201S".equals(trCode)) {
            message = new EquityDerivativesUnderlyingSnapshotKospiMessage();
        } else if ("B201Q".equals(trCode)) {
            message = new EquityDerivativesUnderlyingSnapshotKosdaqMessage();
        } else if ("B202S".equals(trCode)) {
            message = new EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage();
        } else if ("B203S".equals(trCode)) {
            message = new EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage();
        } else if ("B204S".equals(trCode)) {
            message = new EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage();
        } else if ("B205S".equals(trCode)) {
            message = new EquityDerivativesUnderlyingSnapshotKospiMmLpIncludedMessage();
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
