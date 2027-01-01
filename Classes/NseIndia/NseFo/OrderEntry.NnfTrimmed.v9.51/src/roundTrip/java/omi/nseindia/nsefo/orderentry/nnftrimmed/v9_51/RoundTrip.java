package omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.messages.application.BoardLotInTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.messages.application.OrderConfirmationTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.messages.application.OrderModifyCancelTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.messages.application.QuickAcknowledgementMessage;
import omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.messages.application.TradeConfirmationTrimmedMessage;
import omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.types.Message;

// Decodes deterministic bytes into every message at a non-zero offset and requires each to
// encode back to them, to compare equal to a second decode, and to clear. Needs no capture.
public final class RoundTrip {

    private static int failures;

    private RoundTrip() {
    }

    public static void main(String[] args) {
        check(BoardLotInTrimmedMessage::new);
        check(OrderConfirmationTrimmedMessage::new);
        check(OrderModifyCancelTrimmedMessage::new);
        check(QuickAcknowledgementMessage::new);
        check(TradeConfirmationTrimmedMessage::new);
        checkCase(BoardLotInTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 62 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(BoardLotInTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 62 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 100 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 100 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(OrderModifyCancelTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 82 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(OrderModifyCancelTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 82 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);
        checkCase(TradeConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 80 }, new String[] { "\u0000\u0000\u0080\u0000" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DATE_SECONDS);
        checkCase(TradeConfirmationTrimmedMessage::new, message -> message.goodTillDate().selected(), null, new int[] { 80 }, new String[] { "\u0000\u0000\u007F\u00FF" }, omi.nseindia.nsefo.orderentry.nnftrimmed.v9_51.branches.GoodTillDate.Case.GOOD_TILL_DAYS);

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

    private static <M extends Message> void checkCase(Supplier<M> create, Function<M, Object> selected, Consumer<M> select, int[] at, String[] spelled, Object expected) {
        M message = create.get();
        String label = message.getClass().getSimpleName() + " selects " + expected + " by " + Arrays.toString(spelled);
        byte[] bytes = new byte[message.byteLength()];
        new Random(label.hashCode()).nextBytes(bytes);
        for (int index = 0; index < at.length; index++) {
            for (int character = 0; character < spelled[index].length(); character++) {
                bytes[at[index] + character] = (byte) spelled[index].charAt(character);
            }
        }
        expect(label + " decodes", message.parseFrom(bytes, 0));
        expect(label, selected.apply(message) == expected);
        expect(label + " encodes to its bytes", Arrays.equals(message.toBytes(), bytes));
        if (select != null) {
            M chosen = create.get();
            select.accept(chosen);
            M again = create.get();
            again.parseFrom(chosen.toBytes(), 0);
            expect(label + " when chosen", selected.apply(again) == expected);
        }
    }

    private static void expect(String check, boolean passed) {
        if (!passed) {
            failures++;
            System.out.println("FAIL " + check);
        }
    }
}
