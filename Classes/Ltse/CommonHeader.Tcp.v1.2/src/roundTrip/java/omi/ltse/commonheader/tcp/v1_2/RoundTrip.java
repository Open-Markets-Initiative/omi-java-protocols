package omi.ltse.commonheader.tcp.v1_2;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.ltse.commonheader.tcp.v1_2.messages.session.LoginAcceptedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.LoginRejectedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.LoginRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayAllRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayBeginMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayCompleteMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayRejectedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.ReplayRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StartOfSessionMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamBeginMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamCompleteMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamRejectedMessage;
import omi.ltse.commonheader.tcp.v1_2.messages.session.StreamRequestMessage;
import omi.ltse.commonheader.tcp.v1_2.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(LoginAcceptedMessage::new);
        check(LoginRejectedMessage::new);
        check(LoginRequestMessage::new);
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
