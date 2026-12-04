package omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.AuctionStatusMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.AuctionTradeMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.BrokenAuctionTradeMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.BrokenTradeMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.ClearBookMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.CorrectedAuctionTradeMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.CorrectedTradeMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.InstrumentDirectoryMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.OrderAddedMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.OrderDeletedMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.OrderExecutedMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.OrderReducedMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.RegShoRestrictionMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.SecurityTradingStatusMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.SnapshotCompleteMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.TradeMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.messages.application.TradingSessionStatusMessage;
import omi.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AuctionStatusMessage::new);
        check(AuctionTradeMessage::new);
        check(BrokenAuctionTradeMessage::new);
        check(BrokenTradeMessage::new);
        check(ClearBookMessage::new);
        check(CorrectedAuctionTradeMessage::new);
        check(CorrectedTradeMessage::new);
        check(InstrumentDirectoryMessage::new);
        check(OrderAddedMessage::new);
        check(OrderDeletedMessage::new);
        check(OrderExecutedMessage::new);
        check(OrderReducedMessage::new);
        check(RegShoRestrictionMessage::new);
        check(SecurityTradingStatusMessage::new);
        check(SnapshotCompleteMessage::new);
        check(TradeMessage::new);
        check(TradingSessionStatusMessage::new);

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
