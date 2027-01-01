package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BatchOrderCancelMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BatchSpreadOrderCancelMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.BoardLotOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.DcDownloadRequestMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.DcOrdTrdRequestMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.DcOrderRequestMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.FreezeToControlMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.GiveupAppConfirmTmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.GiveupRejConfirmTmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltCxlRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTradeConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdCxlRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.NltTrdModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderCancelRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.OrderModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SignOnOutMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SignonInMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpNetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadCxlRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadModConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadModRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.SpreadOrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlNetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlOrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlOrderCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.ThrlOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeCancelConfirmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeCancelRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeModifyConfirmMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TradeModifyRejectMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolNetOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolOrderConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolOrderCxlConfirmationMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application.TwolOrderErrorMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.session.HeartbeatMessage;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BatchOrderCancelMessage::new);
        check(BatchSpreadOrderCancelMessage::new);
        check(BoardLotOutMessage::new);
        check(DcDownloadRequestMessage::new);
        check(DcOrdTrdRequestMessage::new);
        check(DcOrderRequestMessage::new);
        check(FreezeToControlMessage::new);
        check(GiveupAppConfirmTmMessage::new);
        check(GiveupRejConfirmTmMessage::new);
        check(NetOrderErrorMessage::new);
        check(NltConfirmationMessage::new);
        check(NltCxlConfirmationMessage::new);
        check(NltCxlRejectMessage::new);
        check(NltModConfirmationMessage::new);
        check(NltModRejectMessage::new);
        check(NltTradeConfirmationMessage::new);
        check(NltTrdCxlConfirmationMessage::new);
        check(NltTrdCxlRejectMessage::new);
        check(NltTrdModConfirmationMessage::new);
        check(NltTrdModRejectMessage::new);
        check(OrderCancelConfirmationMessage::new);
        check(OrderCancelOutMessage::new);
        check(OrderCancelRejectMessage::new);
        check(OrderConfirmationMessage::new);
        check(OrderErrorMessage::new);
        check(OrderModConfirmationMessage::new);
        check(OrderModOutMessage::new);
        check(OrderModRejectMessage::new);
        check(SignOnOutMessage::new);
        check(SignonInMessage::new);
        check(SpNetOrderErrorMessage::new);
        check(SpOrderErrorMessage::new);
        check(SpreadCxlConfirmationMessage::new);
        check(SpreadCxlRejectMessage::new);
        check(SpreadModConfirmationMessage::new);
        check(SpreadModRejectMessage::new);
        check(SpreadOrderConfirmationMessage::new);
        check(ThrlNetOrderErrorMessage::new);
        check(ThrlOrderConfirmationMessage::new);
        check(ThrlOrderCxlConfirmationMessage::new);
        check(ThrlOrderErrorMessage::new);
        check(TradeCancelConfirmMessage::new);
        check(TradeCancelRejectMessage::new);
        check(TradeConfirmationMessage::new);
        check(TradeModifyConfirmMessage::new);
        check(TradeModifyRejectMessage::new);
        check(TwolNetOrderErrorMessage::new);
        check(TwolOrderConfirmationMessage::new);
        check(TwolOrderCxlConfirmationMessage::new);
        check(TwolOrderErrorMessage::new);
        check(HeartbeatMessage::new);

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
