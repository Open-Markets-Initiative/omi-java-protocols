package omi.nasdaq.nomoptions.itto.itch.v3_2;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.Random;
import java.util.function.Supplier;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddOrderMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddOrderMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddQuoteMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.AddQuoteMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.BaseReferenceMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.BlockSingleSideDeleteMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.BrokenTradeOrOrderExecutionMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.NetOrderImbalanceIndicatorMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionOpenMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsCrossTradeMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsDirectoryMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsTradeNonAuctionMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OptionsTradingActionMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.OrderCancelMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.QuoteDeleteMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.QuoteReplaceMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.QuoteReplaceMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SecondsMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideDeleteMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideExecutedMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideExecutedWithPriceMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideReplaceMessageLongForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideReplaceMessageShortForm;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SingleSideUpdateMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.application.SystemEventMessage;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.ClientHeartbeat;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.DebugPacket;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.EndOfSession;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.LoginAcceptedPacket;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.LoginRejectedPacket;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.LoginRequestPacket;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.LogoutRequest;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.SequencedDataPacket;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.ServerHeartbeat;
import omi.nasdaq.nomoptions.itto.itch.v3_2.messages.session.UnsequencedDataPacket;
import omi.nasdaq.nomoptions.itto.itch.v3_2.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(AddOrderMessageLongForm::new);
        check(AddOrderMessageShortForm::new);
        check(AddQuoteMessageLongForm::new);
        check(AddQuoteMessageShortForm::new);
        check(BaseReferenceMessage::new);
        checkGrouped(BlockSingleSideDeleteMessage::new, RoundTrip::wire0, true, true, true, 1, 0);
        check(BrokenTradeOrOrderExecutionMessage::new);
        checkGrouped(DebugPacket::new, RoundTrip::wire1, true, false, false, 1, 0);
        check(LoginAcceptedPacket::new);
        check(LoginRejectedPacket::new);
        check(LoginRequestPacket::new);
        check(NetOrderImbalanceIndicatorMessage::new);
        check(OptionOpenMessage::new);
        check(OptionsCrossTradeMessage::new);
        check(OptionsDirectoryMessage::new);
        check(OptionsTradeNonAuctionMessage::new);
        check(OptionsTradingActionMessage::new);
        check(OrderCancelMessage::new);
        check(QuoteDeleteMessage::new);
        check(QuoteReplaceMessageLongForm::new);
        check(QuoteReplaceMessageShortForm::new);
        check(SecondsMessage::new);
        checkGrouped(SequencedDataPacket::new, RoundTrip::wire2, true, false, true, 8, 0);
        check(SingleSideDeleteMessage::new);
        check(SingleSideExecutedMessage::new);
        check(SingleSideExecutedWithPriceMessage::new);
        check(SingleSideReplaceMessageLongForm::new);
        check(SingleSideReplaceMessageShortForm::new);
        check(SingleSideUpdateMessage::new);
        check(SystemEventMessage::new);
        checkGrouped(UnsequencedDataPacket::new, RoundTrip::wire3, true, false, false, 1, 0);
        check(ClientHeartbeat::new);
        check(LogoutRequest::new);
        check(ServerHeartbeat::new);
        check(EndOfSession::new);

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

    private static int blockDelta;

    private static int delta(int root) {
        return blockDelta < 0 ? -Math.min(-blockDelta, root - 1) : blockDelta;
    }

    private interface Wire {
        byte[] build(Random random, int entries, long count);
    }

    private static void checkGrouped(Supplier<Message> create, Wire wire, boolean variable, boolean bounded, boolean counted, int builds, int leaves) {
        Message message = create.get();
        String name = message.getClass().getSimpleName();
        Random random = new Random(name.hashCode());

        for (int delta : new int[] { 0, 3, -1 }) {
            blockDelta = delta;
            for (int entries : new int[] { 0, 1, 3 }) {
                String label = name + " with " + entries + " entries, block " + blockDelta;
                byte[] bytes = wire.build(random, entries, entries);
                int offset = 1 + random.nextInt(7);
                byte[] shifted = new byte[offset + bytes.length + leaves + 3];
                random.nextBytes(shifted);
                System.arraycopy(bytes, 0, shifted, offset, bytes.length);

                expect(label + " decodes", message.parseFrom(shifted, offset, offset + bytes.length + leaves) && message.isDecoded());
                expect(label + " has its length", message.byteLength() == bytes.length);
                expect(label + " keeps its bytes", message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));
                expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
                Arrays.fill(shifted, (byte) 0x5A);
                expect(label + " keeps its bytes when the buffer is reused", Arrays.equals(message.toBytes(), bytes) && message.raw().map(raw -> Arrays.equals(raw, bytes)).orElse(false));

                Message again = create.get();
                again.parseFrom(Arrays.copyOf(bytes, bytes.length + leaves), 0);
                expect(label + " equals a second decode", message.equals(again) && message.hashCode() == again.hashCode());

                expect(label + " refuses a short buffer", !bounded || bytes.length == 0 || !message.parseFrom(bytes, 0, bytes.length - 1));
                message.clear();
                expect(label + " clears", !message.isDecoded() && message.raw().isEmpty());
            }
        }
        blockDelta = 0;

        for (int build = 0; build < builds; build++) {
            if (counted && variable && bounded) {
                expect(name + " refuses a count beyond its entries", !message.parseFrom(wire.build(random, 1, 2), 0));
            }
            if (counted && bounded) {
                expect(name + " refuses an absurd count", !message.parseFrom(wire.build(random, 1, Long.MAX_VALUE), 0));
            }
        }
    }

    private static void random(ByteArrayOutputStream wire, Random random, int length) {
        byte[] bytes = new byte[length];
        random.nextBytes(bytes);
        wire.writeBytes(bytes);
    }

    private static void count(ByteArrayOutputStream wire, long count, int width, boolean littleEndian) {
        for (int index = 0; index < width; index++) {
            wire.write((int) (count >>> (8 * (littleEndian ? index : width - 1 - index))));
        }
    }

    private static byte[] wire0(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 4);
        count(wire, count, 2, false);
        for (int entry0 = 0; entry0 < entries; entry0++) {
            random(wire, random, 4);
        }
        return wire.toByteArray();
    }

    private static byte[] wire1(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static byte[] wire2(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        int pick0 = random.nextInt(26);
        ByteArrayOutputStream outer0 = wire;
        wire = new ByteArrayOutputStream();
        if (pick0 == 0) {
            random(wire, random, 4);
        } else if (pick0 == 1) {
            random(wire, random, 5);
        } else if (pick0 == 2) {
            random(wire, random, 12);
        } else if (pick0 == 3) {
            random(wire, random, 39);
        } else if (pick0 == 4) {
            random(wire, random, 9);
        } else if (pick0 == 5) {
            random(wire, random, 9);
        } else if (pick0 == 6) {
            random(wire, random, 17);
        } else if (pick0 == 7) {
            random(wire, random, 21);
        } else if (pick0 == 8) {
            random(wire, random, 24);
        } else if (pick0 == 9) {
            random(wire, random, 32);
        } else if (pick0 == 10) {
            random(wire, random, 20);
        } else if (pick0 == 11) {
            random(wire, random, 25);
        } else if (pick0 == 12) {
            random(wire, random, 12);
        } else if (pick0 == 13) {
            random(wire, random, 16);
        } else if (pick0 == 14) {
            random(wire, random, 20);
        } else if (pick0 == 15) {
            random(wire, random, 8);
        } else if (pick0 == 16) {
            random(wire, random, 17);
        } else if (pick0 == 17) {
            random(wire, random, 28);
        } else if (pick0 == 18) {
            random(wire, random, 36);
        } else if (pick0 == 19) {
            random(wire, random, 12);
        } else if (pick0 == 20) {
            wire.writeBytes(wire0(random, entries, entries));
        } else if (pick0 == 21) {
            random(wire, random, 25);
        } else if (pick0 == 22) {
            random(wire, random, 25);
        } else if (pick0 == 23) {
            random(wire, random, 12);
        } else if (pick0 == 24) {
            random(wire, random, 30);
        } else {
            random(wire, random, 3);
        }
        byte[] measured0 = wire.toByteArray();
        wire = outer0;
        count(wire, new long[] { 84L, 83L, 76L, 82L, 72L, 79L, 97L, 65L, 106L, 74L, 69L, 67L, 88L, 117L, 85L, 68L, 71L, 107L, 75L, 89L, 90L, 80L, 81L, 66L, 73L, 32L }[pick0], 1, false);
        wire.writeBytes(measured0);
        return wire.toByteArray();
    }

    private static byte[] wire3(Random random, int entries, long count) {
        ByteArrayOutputStream wire = new ByteArrayOutputStream();
        random(wire, random, 1);
        random(wire, random, entries);
        return wire.toByteArray();
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
