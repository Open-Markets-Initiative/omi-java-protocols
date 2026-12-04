package omi.nse.nsefo.dropcopy.nnfdc.v3_0;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.BatchOrderCancelMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.BatchSpreadCxlOutMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseOrderMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcErrorResponseTradeMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcOntSubscriptionRequestMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignOffMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignonInMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcSignonOutMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.DcTrdSubscriptionRequestMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.FreezeToControlMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.GiveupAppConfirmMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.GiveupRejConfirmMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.OnStopNotificationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderCancelConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderCancelRejectMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderErrorMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderModConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.OrderModRejectMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.PriceConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderCxlConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderCxlRejectedMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderModConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderModRejectMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.SpOrderRejectedMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.ThrlOrderConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.ThrlOrderCxlConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.ThrlOrderErrorMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeCancelConfirmMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeCancelRejectMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeModifyConfirmMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TradeModifyRejectedMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TwolOrderConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TwolOrderCxlConfirmationMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.application.TwolOrderErrorMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.session.GrRequestMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.session.GrSecureUserRegistrationRequestMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.session.GrSecureUserRegistrationResponseMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.messages.session.HeartbeatMessage;
import omi.nse.nsefo.dropcopy.nnfdc.v3_0.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BatchOrderCancelMessage::new);
        check(BatchSpreadCxlOutMessage::new);
        check(DcErrorResponseOrderMessage::new);
        check(DcErrorResponseTradeMessage::new);
        check(DcOntSubscriptionRequestMessage::new);
        check(DcSignOffMessage::new);
        check(DcSignonInMessage::new);
        check(DcSignonOutMessage::new);
        check(DcTrdSubscriptionRequestMessage::new);
        check(FreezeToControlMessage::new);
        check(GiveupAppConfirmMessage::new);
        check(GiveupRejConfirmMessage::new);
        check(OnStopNotificationMessage::new);
        check(OrderCancelConfirmationMessage::new);
        check(OrderCancelRejectMessage::new);
        check(OrderConfirmationMessage::new);
        check(OrderErrorMessage::new);
        check(OrderModConfirmationMessage::new);
        check(OrderModRejectMessage::new);
        check(PriceConfirmationMessage::new);
        check(SpOrderConfirmationMessage::new);
        check(SpOrderCxlConfirmationMessage::new);
        check(SpOrderCxlRejectedMessage::new);
        check(SpOrderModConfirmationMessage::new);
        check(SpOrderModRejectMessage::new);
        check(SpOrderRejectedMessage::new);
        check(ThrlOrderConfirmationMessage::new);
        check(ThrlOrderCxlConfirmationMessage::new);
        check(ThrlOrderErrorMessage::new);
        check(TradeCancelConfirmMessage::new);
        check(TradeCancelRejectMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeModifyConfirmMessage::new);
        check(TradeModifyRejectedMessage::new);
        check(TwolOrderConfirmationMessage::new);
        check(TwolOrderCxlConfirmationMessage::new);
        check(TwolOrderErrorMessage::new);
        check(GrRequestMessage::new);
        check(GrSecureUserRegistrationRequestMessage::new);
        check(HeartbeatMessage::new);
        check(GrSecureUserRegistrationResponseMessage::new);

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
