package omi.koscom.mdcsrealtime.commodities.exture.v2_018;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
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

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BondIndexKrxMessage::new);
        check(BondKtbIndexMessage::new);
        check(BondKtbIndexTermStructureMessage::new);
        check(BondPrimeIndexMessage::new);
        check(EmissionsAuctionResultsMessage::new);
        check(EmissionsBatchDataMessage::new);
        check(EmissionsDeterminationOfBasePriceMessage::new);
        check(EmissionsIssueClosingMessage::new);
        check(EmissionsMarketOperationScheduleMessage::new);
        check(EmissionsMarketOperationTsMessage::new);
        check(EmissionsMarketOperationTsPlusQuoteMessage::new);
        check(EmissionsNegotiatedTradeMessage::new);
        check(EmissionsOrderFilledMessage::new);
        check(EmissionsOrderFilledPlusQuoteMessage::new);
        check(EmissionsQuoteMessage::new);
        check(EmissionsSnapshotMessage::new);
        check(ExternalGoldSpotClosingPriceMessage::new);
        check(GlobalIndexMessage::new);
        check(KrxEstimatedIndexMessage::new);
        check(KrxIndexMessage::new);
        check(PollingDataMessage::new);
        check(SpotGoldBatchDataMessage::new);
        check(SpotGoldIssueClosingMessage::new);
        check(SpotGoldMarketOperationScheduleMessage::new);
        check(SpotGoldMarketOperationTsMessage::new);
        check(SpotGoldMarketOperationTsPlusQuoteMessage::new);
        check(SpotGoldNegotiatedTradeMessage::new);
        check(SpotGoldOrderFilledMessage::new);
        check(SpotGoldOrderFilledPlusQuoteMessage::new);
        check(SpotGoldQuoteMessage::new);
        check(SpotGoldRandomEndMessage::new);
        check(SpotGoldSnapshotMessage::new);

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
