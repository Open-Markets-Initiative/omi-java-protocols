package omi.moex.asts.orderentry.twime.v1_2;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.BusinessMessageRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordAckMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ChangePasswordRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.EstablishMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.EstablishmentAckMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.EstablishmentRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.ExecutionReportMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.NewOrderSingleMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderCancelRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderMassCancelReportMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderMassCancelRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.OrderReplaceRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.RetransmissionMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.RetransmitRequestMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.SequenceMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.SessionRejectMessage;
import omi.moex.asts.orderentry.twime.v1_2.messages.application.TerminateMessage;
import omi.moex.asts.orderentry.twime.v1_2.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BusinessMessageRejectMessage::new);
        check(ChangePasswordAckMessage::new);
        check(ChangePasswordMessage::new);
        check(ChangePasswordRejectMessage::new);
        check(EstablishMessage::new);
        check(EstablishmentAckMessage::new);
        check(EstablishmentRejectMessage::new);
        check(ExecutionReportMessage::new);
        check(NewOrderSingleMessage::new);
        check(OrderCancelRequestMessage::new);
        check(OrderMassCancelReportMessage::new);
        check(OrderMassCancelRequestMessage::new);
        check(OrderReplaceRequestMessage::new);
        check(RetransmissionMessage::new);
        check(RetransmitRequestMessage::new);
        check(SequenceMessage::new);
        check(SessionRejectMessage::new);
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
