package omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.dispatch;

import java.util.Optional;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesBuyInVolumeMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerCommoditiesMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerIndustryMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesInvestorActivitiesPerIssueEodMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesShortSellingMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.messages.application.SecuritiesTreasuryStocksTradedMessage;
import omi.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.types.Message;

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
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
