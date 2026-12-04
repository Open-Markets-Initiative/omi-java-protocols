package omi.six.sixswissexchange.totalview.itch.v1_24_0;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.AddOrderMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.BrokenTradeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.ExecutionSummaryMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.IndicativePriceQuantityMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderDeleteMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderExecutedMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderExecutedWithPriceMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderReplaceMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderbookDirectoryMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.OrderbookTradingActionMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.PriceTickSizeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.QuantityTickSizeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.SystemEventMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.TimeStampSecondsMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application.TradeMessage;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AddOrderMessage::new);
        check(BrokenTradeMessage::new);
        check(ExecutionSummaryMessage::new);
        check(IndicativePriceQuantityMessage::new);
        check(OrderDeleteMessage::new);
        check(OrderExecutedMessage::new);
        check(OrderExecutedWithPriceMessage::new);
        check(OrderReplaceMessage::new);
        check(OrderbookDirectoryMessage::new);
        check(OrderbookTradingActionMessage::new);
        check(PriceTickSizeMessage::new);
        check(QuantityTickSizeMessage::new);
        check(SystemEventMessage::new);
        check(TimeStampSecondsMessage::new);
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
