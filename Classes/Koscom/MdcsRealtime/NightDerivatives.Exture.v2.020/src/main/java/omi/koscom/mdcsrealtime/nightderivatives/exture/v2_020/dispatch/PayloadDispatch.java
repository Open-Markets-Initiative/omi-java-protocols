package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.dispatch;

import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.CommodityFuturesSettlementReferenceKtbMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.CommodityFuturesSpotSettlementReferenceMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DailyDisclosedRfrMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesBatchDataMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesDynamicUpperLowerLimitMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesGroupOrderAcceptanceHaltMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesInvestorActivitiesMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesIssueClosingMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesMarketOperationScheduleMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesMarketOperationTsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesMarketOperationTsPlusQuoteTenLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesNegotiatedTradeMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesOpenInterestMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesOrderFilledMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesOrderFilledPlusQuoteFiveLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesOrderFilledPlusQuoteTenLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesPriceLimitRangeIncreaseMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesQuantityAllocationMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesQuoteFiveLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesQuoteTenLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesSnapshotFiveLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.DerivativesSnapshotTenLevelsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.EquityDerivativesAdjustmentDetailsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.FuturesSettledPriceMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.OptionsBasePriceOfClearingMarginsMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.OptionsImpliedVolatilityMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.OptionsSensitivityMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application.PollingDataMessage;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;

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
        } else if ("B601V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B602V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B603V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B606V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B607V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B608V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B609V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B610V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B611V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B612V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B613V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B615V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B616V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B617V".equals(trCode)) {
            message = new DerivativesQuoteFiveLevelsMessage();
        } else if ("B604V".equals(trCode)) {
            message = new DerivativesQuoteTenLevelsMessage();
        } else if ("B605V".equals(trCode)) {
            message = new DerivativesQuoteTenLevelsMessage();
        } else if ("B618V".equals(trCode)) {
            message = new DerivativesQuoteTenLevelsMessage();
        } else if ("B201V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B202V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B203V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B206V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B207V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B208V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B209V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B210V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B211V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B212V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B213V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B215V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B216V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B217V".equals(trCode)) {
            message = new DerivativesSnapshotFiveLevelsMessage();
        } else if ("B204V".equals(trCode)) {
            message = new DerivativesSnapshotTenLevelsMessage();
        } else if ("B205V".equals(trCode)) {
            message = new DerivativesSnapshotTenLevelsMessage();
        } else if ("B218V".equals(trCode)) {
            message = new DerivativesSnapshotTenLevelsMessage();
        } else if ("A301V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A302V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A303V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A304V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A305V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A306V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A307V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A308V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A309V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A310V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A311V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A312V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A313V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A315V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A316V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A317V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("A318V".equals(trCode)) {
            message = new DerivativesOrderFilledMessage();
        } else if ("G701V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G702V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G703V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G706V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G707V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G708V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G709V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G710V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G711V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G712V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G713V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G715V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G716V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G717V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteFiveLevelsMessage();
        } else if ("G704V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteTenLevelsMessage();
        } else if ("G705V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteTenLevelsMessage();
        } else if ("G718V".equals(trCode)) {
            message = new DerivativesOrderFilledPlusQuoteTenLevelsMessage();
        } else if ("R101V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R102V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R103V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R106V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R107V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R108V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R109V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R110V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R111V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R112V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R113V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R115V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R116V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R117V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage();
        } else if ("R104V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteTenLevelsMessage();
        } else if ("R105V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteTenLevelsMessage();
        } else if ("R118V".equals(trCode)) {
            message = new DerivativesMarketOperationTsPlusQuoteTenLevelsMessage();
        } else if ("C401V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C402V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C403V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C404V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C405V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C406V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C407V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C408V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C409V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C410V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C411V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C412V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C413V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C415V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C416V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C417V".equals(trCode)) {
            message = new DerivativesNegotiatedTradeMessage();
        } else if ("C418V".equals(trCode)) {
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
        } else if ("A701V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A702V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A703V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A704V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A705V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A706V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A707V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A708V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A709V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A710V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A711V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A712V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A713V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A715V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A716V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A717V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A718V".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701G".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A701E".equals(trCode)) {
            message = new DerivativesMarketOperationTsMessage();
        } else if ("A601V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A602V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A603V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A604V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A605V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A606V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A607V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A608V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A609V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A610V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A611V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A612V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A613V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A615V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A616V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A617V".equals(trCode)) {
            message = new DerivativesIssueClosingMessage();
        } else if ("A618V".equals(trCode)) {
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
        } else if ("M401V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M402V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M403V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M404V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M405V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M406V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M407V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M408V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M409V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M410V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M411V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M412V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M413V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M415V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M416V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M417V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M418V".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401G".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("M401E".equals(trCode)) {
            message = new DerivativesMarketOperationScheduleMessage();
        } else if ("Q201V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q202V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q203V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q204V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q206V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q208V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q209V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q210V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q211V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q212V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q216V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("Q217V".equals(trCode)) {
            message = new DerivativesDynamicUpperLowerLimitMessage();
        } else if ("V101V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V102V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V103V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V104V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V105V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V108V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V109V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V111V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V112V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V113V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V115V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V116V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V117V".equals(trCode)) {
            message = new DerivativesPriceLimitRangeIncreaseMessage();
        } else if ("V118V".equals(trCode)) {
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
        } else if ("O601V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O602V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O603V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O604V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O605V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O606V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O607V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O608V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O609V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O610V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O611V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O612V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O613V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O615V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O616V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O617V".equals(trCode)) {
            message = new DerivativesQuantityAllocationMessage();
        } else if ("O618V".equals(trCode)) {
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
        } else if ("IF01V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF02V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF03V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF04V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF05V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF06V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF07V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF08V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF09V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF10V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF11V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF12V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF13V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF15V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF16V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF17V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("IF18V".equals(trCode)) {
            message = new DerivativesGroupOrderAcceptanceHaltMessage();
        } else if ("A001V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A002V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A003V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A004V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A005V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A006V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A007V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A008V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A009V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A010V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A011V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A012V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A013V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A015V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A016V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A017V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("A018V".equals(trCode)) {
            message = new DerivativesBatchDataMessage();
        } else if ("H404V".equals(trCode)) {
            message = new EquityDerivativesAdjustmentDetailsMessage();
        } else if ("H405V".equals(trCode)) {
            message = new EquityDerivativesAdjustmentDetailsMessage();
        } else if ("H418V".equals(trCode)) {
            message = new EquityDerivativesAdjustmentDetailsMessage();
        } else if ("H606V".equals(trCode)) {
            message = new CommodityFuturesSettlementReferenceKtbMessage();
        } else if ("H101V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H102V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H103V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H104V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H105V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H106V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H107V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H108V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H109V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H110V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H111V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H112V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H113V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H115V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H116V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H117V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H118V".equals(trCode)) {
            message = new DerivativesInvestorActivitiesMessage();
        } else if ("H201V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H202V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H203V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H204V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H205V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H206V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H207V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H208V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H209V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H210V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H211V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H212V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H213V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H215V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H216V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H217V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H218V".equals(trCode)) {
            message = new DerivativesOpenInterestMessage();
        } else if ("H301V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H302V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H304V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H306V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H308V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H309V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H310V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H311V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("H313V".equals(trCode)) {
            message = new FuturesSettledPriceMessage();
        } else if ("ID03V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID05V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID07V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID12V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID15V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID16V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID17V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("ID18V".equals(trCode)) {
            message = new OptionsBasePriceOfClearingMarginsMessage();
        } else if ("P103V".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P112V".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P115V".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P116V".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("P117V".equals(trCode)) {
            message = new OptionsImpliedVolatilityMessage();
        } else if ("N703V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N705V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N707V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N712V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N715V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N716V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N717V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("N718V".equals(trCode)) {
            message = new OptionsSensitivityMessage();
        } else if ("H506V".equals(trCode)) {
            message = new CommodityFuturesSpotSettlementReferenceMessage();
        } else if ("H599V".equals(trCode)) {
            message = new CommodityFuturesSpotSettlementReferenceMessage();
        } else if ("HA06V".equals(trCode)) {
            message = new DailyDisclosedRfrMessage();
        } else {
            return Optional.empty();
        }

        message.parseFrom(data, offset, end);
        return Optional.of(message);
    }
}
