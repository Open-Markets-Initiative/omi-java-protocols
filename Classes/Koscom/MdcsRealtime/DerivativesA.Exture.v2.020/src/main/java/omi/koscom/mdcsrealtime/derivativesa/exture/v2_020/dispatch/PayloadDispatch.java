package omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.dispatch;

import java.util.Optional;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.CommodityFuturesSettlementReferenceKtbMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.CommodityFuturesSpotSettlementReferenceMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DailyDisclosedRfrMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesBatchDataMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesDynamicUpperLowerLimitMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesGroupOrderAcceptanceHaltMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesInvestorActivitiesMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesIssueClosingMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesMarketOperationScheduleMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesMarketOperationTsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesMarketOperationTsPlusQuoteTenLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesNegotiatedTradeMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesOpenInterestMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesOrderFilledMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesOrderFilledPlusQuoteFiveLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesOrderFilledPlusQuoteTenLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesPriceLimitRangeIncreaseMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesQuantityAllocationMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesQuoteFiveLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesQuoteTenLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesSnapshotFiveLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.DerivativesSnapshotTenLevelsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.EquityDerivativesAdjustmentDetailsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.FuturesSettledPriceMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.OptionsBasePriceOfClearingMarginsMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.OptionsImpliedVolatilityMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.OptionsSensitivityMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.derivativesa.exture.v2_020.types.Message;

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
        } else if ("B601F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B602F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B603F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B606F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B607F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B608F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B609F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B610F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B611F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B612F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B613F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B615F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B616F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B617F".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B604F".equals(trCode)) {
            message = new DerivativesQuoteTenLevelsMessage();
        } else if ("B605F".equals(trCode)) {
            message = new DerivativesQuoteTenLevelsMessage();
        } else if ("B618F".equals(trCode)) {
            message = new DerivativesQuoteTenLevelsMessage();
        } else if ("B201F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B202F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B203F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B206F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B207F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B208F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B209F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B210F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B211F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B212F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B213F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B215F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B216F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B217F".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B204F".equals(trCode)) {
            message = new DerivativesSnapshotTenLevelsMessage();
        } else if ("B205F".equals(trCode)) {
            message = new DerivativesSnapshotTenLevelsMessage();
        } else if ("B218F".equals(trCode)) {
            message = new DerivativesSnapshotTenLevelsMessage();
        } else if ("A301F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A302F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A303F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A304F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A305F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A306F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A307F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A308F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A309F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A310F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A311F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A312F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A313F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A315F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A316F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A317F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A318F".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("G701F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G702F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G703F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G706F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G707F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G708F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G709F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G710F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G711F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G712F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G713F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G715F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G716F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G717F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G704F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteTenLevelsMessage();
        } else if ("G705F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteTenLevelsMessage();
        } else if ("G718F".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteTenLevelsMessage();
        } else if ("R101F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R102F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R103F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R106F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R107F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R108F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R109F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R110F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R111F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R112F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R113F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R115F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R116F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R117F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R104F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteTenLevelsMessage();
        } else if ("R105F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteTenLevelsMessage();
        } else if ("R118F".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteTenLevelsMessage();
        } else if ("C401F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C402F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C403F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C404F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C405F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C406F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C407F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C408F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C409F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C410F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C411F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C412F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C413F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C415F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C416F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C417F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C418F".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("A701S".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A702S".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A703S".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A704S".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A705S".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701Q".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701X".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701B".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701M".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701K".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701R".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A702F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A703F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A704F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A705F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A706F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A707F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A708F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A709F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A710F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A711F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A712F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A713F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A715F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A716F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A717F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A718F".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701G".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701E".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A601F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A602F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A603F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A604F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A605F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A606F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A607F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A608F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A609F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A610F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A611F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A612F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A613F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A615F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A616F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A617F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A618F".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("M401S".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M402S".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M403S".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M404S".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M405S".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401Q".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401X".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401B".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401M".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401K".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401R".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M402F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M403F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M404F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M405F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M406F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M407F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M408F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M409F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M410F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M411F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M412F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M413F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M415F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M416F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M417F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M418F".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401G".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401E".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("Q201F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q202F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q203F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q204F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q206F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q208F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q209F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q210F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q211F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q212F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q216F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q217F".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("V101F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V102F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V103F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V104F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V105F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V108F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V109F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V111F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V112F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V113F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V115F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V116F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V117F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V118F".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("O601S".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O603S".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O604S".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O605S".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O601Q".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O601X".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O601F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O602F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O603F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O604F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O605F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O606F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O607F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O608F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O609F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O610F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O611F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O612F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O613F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O615F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O616F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O617F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O618F".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("IF01S".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF02S".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF03S".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF04S".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF05S".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF01Q".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF01F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF02F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF03F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF04F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF05F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF06F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF07F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF08F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF09F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF10F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF11F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF12F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF13F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF15F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF16F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF17F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF18F".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("A001F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A002F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A003F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A004F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A005F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A006F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A007F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A008F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A009F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A010F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A011F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A012F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A013F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A015F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A016F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A017F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A018F".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("H404F".equals(trCode)) {
            message = new EquityDerivativesAdjustmentDetailsMessage();
        } else if ("H405F".equals(trCode)) {
            message = new EquityDerivativesAdjustmentDetailsMessage();
        } else if ("H418F".equals(trCode)) {
            message = new EquityDerivativesAdjustmentDetailsMessage();
        } else if ("H606F".equals(trCode)) {
            message = new CommodityFuturesSettlementReferenceKtbMessage();
        } else if ("H101F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H102F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H103F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H104F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H105F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H106F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H107F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H108F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H109F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H110F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H111F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H112F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H113F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H115F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H116F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H117F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H118F".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H201F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H202F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H203F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H204F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H205F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H206F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H207F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H208F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H209F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H210F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H211F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H212F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H213F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H215F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H216F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H217F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H218F".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H301F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H302F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H304F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H306F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H308F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H309F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H310F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H311F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H313F".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("ID03F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID05F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID07F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID12F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID15F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID16F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID17F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID18F".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("P103F".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P112F".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P115F".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P116F".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P117F".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("N703F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N705F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N707F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N712F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N715F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N716F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N717F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N718F".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("H506F".equals(trCode)) {
            message = new CommodityFuturesSpotSettlementReferenceMessage();
        } else if ("H599F".equals(trCode)) {
            message = new CommodityFuturesSpotSettlementReferenceMessage();
        } else if ("HA06F".equals(trCode)) {
            message = new DailyDisclosedRfrMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
