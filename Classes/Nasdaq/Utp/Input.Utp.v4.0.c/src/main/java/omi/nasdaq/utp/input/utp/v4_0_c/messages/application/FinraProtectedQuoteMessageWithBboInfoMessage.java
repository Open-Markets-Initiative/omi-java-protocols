package omi.nasdaq.utp.input.utp.v4_0_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.AskLongField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.AskSizeLongField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BboAskField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BboAskMpidField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BboAskSizeField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BboBidField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BboBidMpidField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BboBidSizeField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BboCondField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BidLongField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.BidSizeLongField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.CondField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.FeedSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.MpidField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.OrigField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.PartTokenField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.SymbolLongField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.Timestamp1Field;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.Timestamp2Field;
import omi.nasdaq.utp.input.utp.v4_0_c.types.Field;
import omi.nasdaq.utp.input.utp.v4_0_c.types.Message;
import omi.nasdaq.utp.input.utp.v4_0_c.types.PrintOptions;

/**
 * Represents the FinraProtectedQuoteMessageWithBboInfoMessage message from the Input protocol.
 *
 * <p>FINRA BBO Quote Message w BBO Info (QG).</p>
 */
public final class FinraProtectedQuoteMessageWithBboInfoMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'G';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 107;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Finra Protected Quote Message With Bbo Info Message";

    /**
     * Originating Participant
     */
    private final OrigField orig = new OrigField();

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     */
    private final Timestamp1Field timestamp1 = new Timestamp1Field();

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     */
    private final FeedSequenceField feedSequence = new FeedSequenceField();

    /**
     * Participant Token, pass-through value
     */
    private final PartTokenField partToken = new PartTokenField();

    /**
     * FINRA-provided timestamp
     */
    private final Timestamp2Field timestamp2 = new Timestamp2Field();

    /**
     * Security Identifier (long form)
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Bid Price (long form, implied 6 decimal precision)
     */
    private final BidLongField bidLong = new BidLongField();

    /**
     * Bid Size (long form)
     */
    private final BidSizeLongField bidSizeLong = new BidSizeLongField();

    /**
     * Ask Price (long form, implied 6 decimal precision)
     */
    private final AskLongField askLong = new AskLongField();

    /**
     * Ask Size (long form)
     */
    private final AskSizeLongField askSizeLong = new AskSizeLongField();

    /**
     * Quote Condition code
     */
    private final CondField cond = new CondField();

    /**
     * FINRA Market Participant identifier
     */
    private final MpidField mpid = new MpidField();

    /**
     * Best Bid Price
     */
    private final BboBidField bboBid = new BboBidField();

    /**
     * Best Bid Size
     */
    private final BboBidSizeField bboBidSize = new BboBidSizeField();

    /**
     * Best Bid Market Participant
     */
    private final BboBidMpidField bboBidMpid = new BboBidMpidField();

    /**
     * Best Ask Price
     */
    private final BboAskField bboAsk = new BboAskField();

    /**
     * Best Ask Size
     */
    private final BboAskSizeField bboAskSize = new BboAskSizeField();

    /**
     * Best Ask Market Participant
     */
    private final BboAskMpidField bboAskMpid = new BboAskMpidField();

    /**
     * BBO Quote Condition
     */
    private final BboCondField bboCond = new BboCondField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orig, timestamp1, feedSequence, partToken, timestamp2, symbolLong, bidLong, bidSizeLong, askLong, askSizeLong, cond, mpid, bboBid, bboBidSize, bboBidMpid, bboAsk, bboAskSize, bboAskMpid, bboCond);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Originating Participant
     *
     * @return the Orig field
     */
    public OrigField orig() {
        return orig;
    }

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     *
     * @return the Timestamp1 field
     */
    public Timestamp1Field timestamp1() {
        return timestamp1;
    }

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     *
     * @return the FeedSequence field
     */
    public FeedSequenceField feedSequence() {
        return feedSequence;
    }

    /**
     * Participant Token, pass-through value
     *
     * @return the PartToken field
     */
    public PartTokenField partToken() {
        return partToken;
    }

    /**
     * FINRA-provided timestamp
     *
     * @return the Timestamp2 field
     */
    public Timestamp2Field timestamp2() {
        return timestamp2;
    }

    /**
     * Security Identifier (long form)
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Bid Price (long form, implied 6 decimal precision)
     *
     * @return the BidLong field
     */
    public BidLongField bidLong() {
        return bidLong;
    }

    /**
     * Bid Size (long form)
     *
     * @return the BidSizeLong field
     */
    public BidSizeLongField bidSizeLong() {
        return bidSizeLong;
    }

    /**
     * Ask Price (long form, implied 6 decimal precision)
     *
     * @return the AskLong field
     */
    public AskLongField askLong() {
        return askLong;
    }

    /**
     * Ask Size (long form)
     *
     * @return the AskSizeLong field
     */
    public AskSizeLongField askSizeLong() {
        return askSizeLong;
    }

    /**
     * Quote Condition code
     *
     * @return the Cond field
     */
    public CondField cond() {
        return cond;
    }

    /**
     * FINRA Market Participant identifier
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Best Bid Price
     *
     * @return the BboBid field
     */
    public BboBidField bboBid() {
        return bboBid;
    }

    /**
     * Best Bid Size
     *
     * @return the BboBidSize field
     */
    public BboBidSizeField bboBidSize() {
        return bboBidSize;
    }

    /**
     * Best Bid Market Participant
     *
     * @return the BboBidMpid field
     */
    public BboBidMpidField bboBidMpid() {
        return bboBidMpid;
    }

    /**
     * Best Ask Price
     *
     * @return the BboAsk field
     */
    public BboAskField bboAsk() {
        return bboAsk;
    }

    /**
     * Best Ask Size
     *
     * @return the BboAskSize field
     */
    public BboAskSizeField bboAskSize() {
        return bboAskSize;
    }

    /**
     * Best Ask Market Participant
     *
     * @return the BboAskMpid field
     */
    public BboAskMpidField bboAskMpid() {
        return bboAskMpid;
    }

    /**
     * BBO Quote Condition
     *
     * @return the BboCond field
     */
    public BboCondField bboCond() {
        return bboCond;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(timestamp1.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!orig.parse(data, cursor)) {
            return false;
        }
        cursor += OrigField.BYTE_LENGTH;
        if (!timestamp1.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp1Field.BYTE_LENGTH;
        if (!feedSequence.parse(data, cursor)) {
            return false;
        }
        cursor += FeedSequenceField.BYTE_LENGTH;
        if (!partToken.parse(data, cursor)) {
            return false;
        }
        cursor += PartTokenField.BYTE_LENGTH;
        if (!timestamp2.parse(data, cursor)) {
            return false;
        }
        cursor += Timestamp2Field.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!bidLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidLongField.BYTE_LENGTH;
        if (!bidSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeLongField.BYTE_LENGTH;
        if (!askLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskLongField.BYTE_LENGTH;
        if (!askSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeLongField.BYTE_LENGTH;
        if (!cond.parse(data, cursor)) {
            return false;
        }
        cursor += CondField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!bboBid.parse(data, cursor)) {
            return false;
        }
        cursor += BboBidField.BYTE_LENGTH;
        if (!bboBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += BboBidSizeField.BYTE_LENGTH;
        if (!bboBidMpid.parse(data, cursor)) {
            return false;
        }
        cursor += BboBidMpidField.BYTE_LENGTH;
        if (!bboAsk.parse(data, cursor)) {
            return false;
        }
        cursor += BboAskField.BYTE_LENGTH;
        if (!bboAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += BboAskSizeField.BYTE_LENGTH;
        if (!bboAskMpid.parse(data, cursor)) {
            return false;
        }
        cursor += BboAskMpidField.BYTE_LENGTH;
        return bboCond.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orig.encode(data, cursor);
        cursor = timestamp1.encode(data, cursor);
        cursor = feedSequence.encode(data, cursor);
        cursor = partToken.encode(data, cursor);
        cursor = timestamp2.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = bidLong.encode(data, cursor);
        cursor = bidSizeLong.encode(data, cursor);
        cursor = askLong.encode(data, cursor);
        cursor = askSizeLong.encode(data, cursor);
        cursor = cond.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = bboBid.encode(data, cursor);
        cursor = bboBidSize.encode(data, cursor);
        cursor = bboBidMpid.encode(data, cursor);
        cursor = bboAsk.encode(data, cursor);
        cursor = bboAskSize.encode(data, cursor);
        cursor = bboAskMpid.encode(data, cursor);
        cursor = bboCond.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "Orig" -> Optional.of(orig);
            case "Timestamp1" -> Optional.of(timestamp1);
            case "FeedSequence" -> Optional.of(feedSequence);
            case "PartToken" -> Optional.of(partToken);
            case "Timestamp2" -> Optional.of(timestamp2);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "BidLong" -> Optional.of(bidLong);
            case "BidSizeLong" -> Optional.of(bidSizeLong);
            case "AskLong" -> Optional.of(askLong);
            case "AskSizeLong" -> Optional.of(askSizeLong);
            case "Cond" -> Optional.of(cond);
            case "Mpid" -> Optional.of(mpid);
            case "BboBid" -> Optional.of(bboBid);
            case "BboBidSize" -> Optional.of(bboBidSize);
            case "BboBidMpid" -> Optional.of(bboBidMpid);
            case "BboAsk" -> Optional.of(bboAsk);
            case "BboAskSize" -> Optional.of(bboAskSize);
            case "BboAskMpid" -> Optional.of(bboAskMpid);
            case "BboCond" -> Optional.of(bboCond);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FinraProtectedQuoteMessageWithBboInfoMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinraProtectedQuoteMessageWithBboInfoMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
