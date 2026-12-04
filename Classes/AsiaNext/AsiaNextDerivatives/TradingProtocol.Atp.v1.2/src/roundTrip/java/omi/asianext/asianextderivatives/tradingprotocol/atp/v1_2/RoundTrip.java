package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.HeartbeatMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LoginMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LoginResponseMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LogoutMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.LogoutRequestMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderAddExtendedMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderAddMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderCancelMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderModifyExtendedMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.OrderModifyMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteAddMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteCancelMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteModifyMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteRequestMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.QuoteRequestNotificationMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.TradeBustMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application.TradeMessage;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(LoginMessage::new);
        check(LoginResponseMessage::new);
        check(LogoutMessage::new);
        check(OrderAddExtendedMessage::new);
        check(OrderAddMessage::new);
        check(OrderCancelMessage::new);
        check(OrderModifyExtendedMessage::new);
        check(OrderModifyMessage::new);
        check(QuoteAddMessage::new);
        check(QuoteCancelMessage::new);
        check(QuoteModifyMessage::new);
        check(QuoteRequestMessage::new);
        check(QuoteRequestNotificationMessage::new);
        check(TradeBustMessage::new);
        check(TradeMessage::new);
        check(HeartbeatMessage::new);
        check(LogoutRequestMessage::new);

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
