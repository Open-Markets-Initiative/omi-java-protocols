package omi.cboe.c1options.multicasttop.spin.v1_2_68;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.InstrumentDefinitionFinishedMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.InstrumentDefinitionRequestMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.InstrumentDefinitionResponseMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.LoginMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.LoginResponseMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.SingleSideUpdateExpandedLongMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.SingleSideUpdateExpandedShortMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.SpinFinishedMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.SpinImageAvailableMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.SpinRequestMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.SpinResponseMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.SymbolMappingMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.TimeMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.TimeReferenceMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.TopTradeMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.TradingStatusMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.TwoSideUpdateExpandedLongMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.TwoSideUpdateExpandedShortMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.messages.application.WidthUpdateMessage;
import omi.cboe.c1options.multicasttop.spin.v1_2_68.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(InstrumentDefinitionRequestMessage::new);
        check(InstrumentDefinitionResponseMessage::new);
        check(LoginMessage::new);
        check(LoginResponseMessage::new);
        check(SingleSideUpdateExpandedLongMessage::new);
        check(SingleSideUpdateExpandedShortMessage::new);
        check(SpinFinishedMessage::new);
        check(SpinImageAvailableMessage::new);
        check(SpinRequestMessage::new);
        check(SpinResponseMessage::new);
        check(SymbolMappingMessage::new);
        check(TimeMessage::new);
        check(TimeReferenceMessage::new);
        check(TopTradeMessage::new);
        check(TradingStatusMessage::new);
        check(TwoSideUpdateExpandedLongMessage::new);
        check(TwoSideUpdateExpandedShortMessage::new);
        check(WidthUpdateMessage::new);
        check(InstrumentDefinitionFinishedMessage::new);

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
