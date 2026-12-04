package omi.gpw.wse.orderentry.wats.v1_7_6_20;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.BidOfferUpdate;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.ConnectionClose;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.GapFill;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Heartbeat;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Login;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.LoginResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Logout;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.LogoutResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MarketMakerCommand;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MarketMakerCommandResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MassQuote;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.MassQuoteResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderAdd;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderAddResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderCancel;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderCancelResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderExecute;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderMassCancel;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderMassCancelResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderModify;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.OrderModifyResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Reject;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.RequestForExecution;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.Test;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TestEvent;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeBust;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportDual;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportResponse;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradeCaptureReportSingle;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application.TradingSessionStatus;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BidOfferUpdate::new);
        check(ConnectionClose::new);
        check(Login::new);
        check(LoginResponse::new);
        check(MarketMakerCommand::new);
        check(MarketMakerCommandResponse::new);
        check(MassQuote::new);
        check(MassQuoteResponse::new);
        check(OrderAdd::new);
        check(OrderAddResponse::new);
        check(OrderCancel::new);
        check(OrderCancelResponse::new);
        check(OrderExecute::new);
        check(OrderMassCancel::new);
        check(OrderMassCancelResponse::new);
        check(OrderModify::new);
        check(OrderModifyResponse::new);
        check(Reject::new);
        check(RequestForExecution::new);
        check(Test::new);
        check(TestEvent::new);
        check(TradeBust::new);
        check(TradeCaptureReportDual::new);
        check(TradeCaptureReportResponse::new);
        check(TradeCaptureReportSingle::new);
        check(TradingSessionStatus::new);
        check(Logout::new);
        check(LogoutResponse::new);
        check(Heartbeat::new);
        check(GapFill::new);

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
