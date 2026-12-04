package omi.memx.memxequities.memo.sbe.v1_10;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportCanceledMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportNewMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportPendingCancelMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportPendingNewMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportPendingReplaceMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportRejectedMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportReplacedMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportRestatementMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportTradeBreakMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportTradeCorrectionMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.ExecutionReportTradeMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.MassCancelDoneMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.MassCancelRejectMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.MassCancelRequestMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.NewOrderSingleMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.OrderCancelRejectMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.OrderCancelReplaceRequestMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.OrderCancelRequestMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.application.PendingMassCancelMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.LoginAcceptedMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.LoginRejectedMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.LoginRequestMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.ReplayAllRequestMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.ReplayBeginMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.ReplayCompleteMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.ReplayRejectedMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.ReplayRequestMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.StartOfSessionMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.StreamBeginMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.StreamCompleteMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.StreamRejectedMessage;
import omi.memx.memxequities.memo.sbe.v1_10.messages.session.StreamRequestMessage;
import omi.memx.memxequities.memo.sbe.v1_10.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(ExecutionReportCanceledMessage::new);
        check(ExecutionReportNewMessage::new);
        check(ExecutionReportPendingCancelMessage::new);
        check(ExecutionReportPendingNewMessage::new);
        check(ExecutionReportPendingReplaceMessage::new);
        check(ExecutionReportRejectedMessage::new);
        check(ExecutionReportReplacedMessage::new);
        check(ExecutionReportRestatementMessage::new);
        check(ExecutionReportTradeBreakMessage::new);
        check(ExecutionReportTradeCorrectionMessage::new);
        check(ExecutionReportTradeMessage::new);
        check(LoginAcceptedMessage::new);
        check(LoginRejectedMessage::new);
        check(LoginRequestMessage::new);
        check(MassCancelDoneMessage::new);
        check(MassCancelRejectMessage::new);
        check(MassCancelRequestMessage::new);
        check(NewOrderSingleMessage::new);
        check(OrderCancelRejectMessage::new);
        check(OrderCancelReplaceRequestMessage::new);
        check(OrderCancelRequestMessage::new);
        check(PendingMassCancelMessage::new);
        check(ReplayAllRequestMessage::new);
        check(ReplayBeginMessage::new);
        check(ReplayCompleteMessage::new);
        check(ReplayRejectedMessage::new);
        check(ReplayRequestMessage::new);
        check(StartOfSessionMessage::new);
        check(StreamBeginMessage::new);
        check(StreamCompleteMessage::new);
        check(StreamRejectedMessage::new);
        check(StreamRequestMessage::new);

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
