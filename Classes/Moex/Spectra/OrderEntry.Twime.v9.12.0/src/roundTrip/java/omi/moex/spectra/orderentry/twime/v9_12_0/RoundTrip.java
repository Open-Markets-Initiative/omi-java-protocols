package omi.moex.spectra.orderentry.twime.v9_12_0;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.BusinessMessageRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EmptyBookMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishmentAckMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.EstablishmentRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.ExecutionMultilegReportMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.ExecutionSingleReportMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.FloodRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderIcebergXMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderSingleMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.NewOrderSingleResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderCancelRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderCancelResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderIcebergCancelRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderIcebergReplaceRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelByBfLimitRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderMassCancelResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderReplaceRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.OrderReplaceResponseMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.RetransmissionMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.RetransmitRequestMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.SequenceMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.SessionRejectMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.SystemEventMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.messages.application.TerminateMessage;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BusinessMessageRejectMessage::new);
        check(EmptyBookMessage::new);
        check(EstablishMessage::new);
        check(EstablishmentAckMessage::new);
        check(EstablishmentRejectMessage::new);
        check(ExecutionMultilegReportMessage::new);
        check(ExecutionSingleReportMessage::new);
        check(FloodRejectMessage::new);
        check(NewOrderIcebergMessage::new);
        check(NewOrderIcebergResponseMessage::new);
        check(NewOrderIcebergXMessage::new);
        check(NewOrderSingleMessage::new);
        check(NewOrderSingleResponseMessage::new);
        check(OrderCancelRequestMessage::new);
        check(OrderCancelResponseMessage::new);
        check(OrderIcebergCancelRequestMessage::new);
        check(OrderIcebergReplaceRequestMessage::new);
        check(OrderMassCancelByBfLimitRequestMessage::new);
        check(OrderMassCancelRequestMessage::new);
        check(OrderMassCancelResponseMessage::new);
        check(OrderReplaceRequestMessage::new);
        check(OrderReplaceResponseMessage::new);
        check(RetransmissionMessage::new);
        check(RetransmitRequestMessage::new);
        check(SequenceMessage::new);
        check(SessionRejectMessage::new);
        check(SystemEventMessage::new);
        check(TerminateMessage::new);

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
