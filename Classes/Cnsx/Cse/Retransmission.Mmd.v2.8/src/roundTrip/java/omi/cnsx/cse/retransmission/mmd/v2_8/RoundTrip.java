package omi.cnsx.cse.retransmission.mmd.v2_8;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.AddOrderMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.BestBidOfferMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.BrokenTradeMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.ClosingPriceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.EopMocImbalanceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.GeneralMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.HeartbeatMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.IndicativePriceQuantityMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.LoginRequestMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.LoginResponseMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.MocImbalanceNotificationMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderDeleteMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderExecutedMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderExecutedWithPriceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.OrderReplaceMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.RetransmissionRequestMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.RetransmissionResponseMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SpinRequestMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SpinResponseMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SymbolDirectoryMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SymbolDynamicsMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.SystemEventMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.TimeMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.TradeMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.messages.application.TradingActionMessage;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AddOrderMessage::new);
        check(BestBidOfferMessage::new);
        check(BrokenTradeMessage::new);
        check(ClosingPriceMessage::new);
        check(EopMocImbalanceMessage::new);
        check(GeneralMessage::new);
        check(HeartbeatMessage::new);
        check(IndicativePriceQuantityMessage::new);
        check(LoginRequestMessage::new);
        check(LoginResponseMessage::new);
        check(MocImbalanceNotificationMessage::new);
        check(OrderDeleteMessage::new);
        check(OrderExecutedMessage::new);
        check(OrderExecutedWithPriceMessage::new);
        check(OrderReplaceMessage::new);
        check(RetransmissionRequestMessage::new);
        check(RetransmissionResponseMessage::new);
        check(SpinRequestMessage::new);
        check(SpinResponseMessage::new);
        check(SymbolDirectoryMessage::new);
        check(SymbolDynamicsMessage::new);
        check(SystemEventMessage::new);
        check(TimeMessage::new);
        check(TradeMessage::new);
        check(TradingActionMessage::new);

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
