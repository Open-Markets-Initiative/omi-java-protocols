package omi.currenex.currenexforex.orderservice.cbp.v26;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.GapFill;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Heartbeat;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.InstrumentInfo;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.InstrumentInfoRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Logon;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Logout;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.NewOrderAck;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.NewOrderRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCancelReject;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCancelRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderCanceledOrExpired;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderReplaceOrCancelAck;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.OrderReplaceOrCancelRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.PendingFill;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.PendingFillCancel;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.ResendRequest;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.Trade;
import omi.currenex.currenexforex.orderservice.cbp.v26.messages.application.TradePending;
import omi.currenex.currenexforex.orderservice.cbp.v26.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(GapFill::new);
        check(Heartbeat::new);
        check(InstrumentInfo::new);
        check(InstrumentInfoRequest::new);
        check(Logon::new);
        check(Logout::new);
        check(NewOrderAck::new);
        check(NewOrderRequest::new);
        check(OrderCancelReject::new);
        check(OrderCancelRequest::new);
        check(OrderCanceledOrExpired::new);
        check(OrderReplaceOrCancelAck::new);
        check(OrderReplaceOrCancelRequest::new);
        check(PendingFill::new);
        check(PendingFillCancel::new);
        check(ResendRequest::new);
        check(Trade::new);
        check(TradePending::new);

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
