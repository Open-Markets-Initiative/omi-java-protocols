package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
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

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(CommodityFuturesSettlementReferenceKtbMessage::new);
        check(CommodityFuturesSpotSettlementReferenceMessage::new);
        check(DailyDisclosedRfrMessage::new);
        check(DerivativesBatchDataMessage::new);
        check(DerivativesDynamicUpperLowerLimitMessage::new);
        check(DerivativesGroupOrderAcceptanceHaltMessage::new);
        check(DerivativesInvestorActivitiesMessage::new);
        check(DerivativesIssueClosingMessage::new);
        check(DerivativesMarketOperationScheduleMessage::new);
        check(DerivativesMarketOperationTsMessage::new);
        check(DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage::new);
        check(DerivativesMarketOperationTsPlusQuoteTenLevelsMessage::new);
        check(DerivativesNegotiatedTradeMessage::new);
        check(DerivativesOpenInterestMessage::new);
        check(DerivativesOrderFilledMessage::new);
        check(DerivativesOrderFilledPlusQuoteFiveLevelsMessage::new);
        check(DerivativesOrderFilledPlusQuoteTenLevelsMessage::new);
        check(DerivativesPriceLimitRangeIncreaseMessage::new);
        check(DerivativesQuantityAllocationMessage::new);
        check(DerivativesQuoteFiveLevelsMessage::new);
        check(DerivativesQuoteTenLevelsMessage::new);
        check(DerivativesSnapshotFiveLevelsMessage::new);
        check(DerivativesSnapshotTenLevelsMessage::new);
        check(EquityDerivativesAdjustmentDetailsMessage::new);
        check(FuturesSettledPriceMessage::new);
        check(OptionsBasePriceOfClearingMarginsMessage::new);
        check(OptionsImpliedVolatilityMessage::new);
        check(OptionsSensitivityMessage::new);
        check(PollingDataMessage::new);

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
