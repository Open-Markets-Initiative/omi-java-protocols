package omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.AddOrderMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.CrossTradeMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.ExtendedStockDirectoryMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderCancelMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderDeleteMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderExecutedMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderExecutedWithPriceMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.OrderReplaceMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.StockDirectoryMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.StockTradingActionMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.SystemEventMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.TradeAmendMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.TradeBustMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application.TradeMessage;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.session.RequestPacket;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AddOrderMessage::new);
        check(CrossTradeMessage::new);
        check(ExtendedStockDirectoryMessage::new);
        check(OrderCancelMessage::new);
        check(OrderDeleteMessage::new);
        check(OrderExecutedMessage::new);
        check(OrderExecutedWithPriceMessage::new);
        check(OrderReplaceMessage::new);
        check(RequestPacket::new);
        check(StockDirectoryMessage::new);
        check(StockTradingActionMessage::new);
        check(SystemEventMessage::new);
        check(TradeAmendMessage::new);
        check(TradeBustMessage::new);
        check(TradeMessage::new);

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
