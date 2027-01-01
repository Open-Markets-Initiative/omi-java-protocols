package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.AssetOpenInterestMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.BroadcastJournalVctMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.CasReferencePriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedAssetOpenInterestMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedMarketWatchRoundRobinMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedOnlyMarketByPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedSpreadMarketByPriceDeltaMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.EnhancedTickerAndMarketIndexMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.IndicesMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.IndustryIndexUpdateMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.InstrumentMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.LimitPriceProtectionRangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.MarketByOrderAndMarketByPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.MarketStatusMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.MarketWatchRoundRobinMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.OnlyMarketByPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.ParticipantMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SecurityMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SecurityOpenPriceMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SecurityStatusChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SpreadCombinationMasterChangeMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SpreadMarketByPriceDeltaMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.SystemInformationBroadcastMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.TickerAndMarketIndexMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application.TurnoverExceededMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.session.CircuitCheckMessage;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AssetOpenInterestMessage::new);
        check(BroadcastJournalVctMessage::new);
        check(CasReferencePriceMessage::new);
        check(EnhancedAssetOpenInterestMessage::new);
        check(EnhancedMarketWatchRoundRobinMessage::new);
        check(EnhancedOnlyMarketByPriceMessage::new);
        check(EnhancedSpreadMarketByPriceDeltaMessage::new);
        check(EnhancedTickerAndMarketIndexMessage::new);
        check(IndicesMessage::new);
        check(IndustryIndexUpdateMessage::new);
        check(InstrumentMasterChangeMessage::new);
        check(LimitPriceProtectionRangeMessage::new);
        check(MarketByOrderAndMarketByPriceMessage::new);
        check(MarketStatusMessage::new);
        check(MarketWatchRoundRobinMessage::new);
        check(OnlyMarketByPriceMessage::new);
        check(ParticipantMasterChangeMessage::new);
        check(SecurityMasterChangeMessage::new);
        check(SecurityOpenPriceMessage::new);
        check(SecurityStatusChangeMessage::new);
        check(SpreadCombinationMasterChangeMessage::new);
        check(SpreadMarketByPriceDeltaMessage::new);
        check(SystemInformationBroadcastMessage::new);
        check(TickerAndMarketIndexMessage::new);
        check(TurnoverExceededMessage::new);
        check(CircuitCheckMessage::new);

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
