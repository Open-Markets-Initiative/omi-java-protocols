package omi.koscom.mdcsrealtime.commodities.exture.v2_018.dispatch;

import java.util.Optional;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.BondIndexKrxMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.BondKtbIndexMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.BondKtbIndexTermStructureMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.BondPrimeIndexMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsAuctionResultsMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsBatchDataMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsDeterminationOfBasePriceMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsIssueClosingMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsMarketOperationScheduleMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsMarketOperationTsMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsMarketOperationTsPlusQuoteMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsNegotiatedTradeMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsOrderFilledMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsOrderFilledPlusQuoteMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsQuoteMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.EmissionsSnapshotMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.ExternalGoldSpotClosingPriceMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.GlobalIndexMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.KrxEstimatedIndexMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.KrxIndexMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldBatchDataMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldIssueClosingMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldMarketOperationScheduleMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldMarketOperationTsMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldMarketOperationTsPlusQuoteMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldNegotiatedTradeMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldOrderFilledMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldOrderFilledPlusQuoteMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldQuoteMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldRandomEndMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application.SpotGoldSnapshotMessage;
import omi.koscom.mdcsrealtime.commodities.exture.v2_018.types.Message;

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
        } else if ("B601G".equals(trCode)) {
            message = new SpotGoldQuoteMessage();
        } else if ("A301G".equals(trCode)) {
            message = new SpotGoldOrderFilledMessage();
        } else if ("G701G".equals(trCode)) {
            message = new SpotGoldOrderFilledPlusQuoteMessage();
        } else if ("R101G".equals(trCode)) {
            message = new SpotGoldMarketOperationTsPlusQuoteMessage();
        } else if ("B201G".equals(trCode)) {
            message = new SpotGoldSnapshotMessage();
        } else if ("C401G".equals(trCode)) {
            message = new SpotGoldNegotiatedTradeMessage();
        } else if ("B601E".equals(trCode)) {
            message = new EmissionsQuoteMessage();
        } else if ("A301E".equals(trCode)) {
            message = new EmissionsOrderFilledMessage();
        } else if ("G701E".equals(trCode)) {
            message = new EmissionsOrderFilledPlusQuoteMessage();
        } else if ("R101E".equals(trCode)) {
            message = new EmissionsMarketOperationTsPlusQuoteMessage();
        } else if ("B201E".equals(trCode)) {
            message = new EmissionsSnapshotMessage();
        } else if ("C401E".equals(trCode)) {
            message = new EmissionsNegotiatedTradeMessage();
        } else if ("A401E".equals(trCode)) {
            message = new EmissionsDeterminationOfBasePriceMessage();
        } else if ("AC01E".equals(trCode)) {
            message = new EmissionsAuctionResultsMessage();
        } else if ("A001G".equals(trCode)) {
            message = new SpotGoldBatchDataMessage();
        } else if ("A001E".equals(trCode)) {
            message = new EmissionsBatchDataMessage();
        } else if ("M200G".equals(trCode)) {
            message = new ExternalGoldSpotClosingPriceMessage();
        } else if ("A701G".equals(trCode)) {
            message = new SpotGoldMarketOperationTsMessage();
        } else if ("A601G".equals(trCode)) {
            message = new SpotGoldIssueClosingMessage();
        } else if ("M401G".equals(trCode)) {
            message = new SpotGoldMarketOperationScheduleMessage();
        } else if ("A701E".equals(trCode)) {
            message = new EmissionsMarketOperationTsMessage();
        } else if ("A601E".equals(trCode)) {
            message = new EmissionsIssueClosingMessage();
        } else if ("M401E".equals(trCode)) {
            message = new EmissionsMarketOperationScheduleMessage();
        } else if ("A501X".equals(trCode)) {
            message = new SpotGoldRandomEndMessage();
        } else if ("A501G".equals(trCode)) {
            message = new SpotGoldRandomEndMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
