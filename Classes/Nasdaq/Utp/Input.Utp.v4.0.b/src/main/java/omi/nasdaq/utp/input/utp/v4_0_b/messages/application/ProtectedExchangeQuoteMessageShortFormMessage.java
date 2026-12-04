package omi.nasdaq.utp.input.utp.v4_0_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.AskShortField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.AskSizeShortField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BidShortField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BidSizeShortField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CondField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.FeedSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.PartTokenField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.RiiField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.SymbolShortField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.TimestampField;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Field;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.nasdaq.utp.input.utp.v4_0_b.types.PrintOptions;

/**
 * Represents the ProtectedExchangeQuoteMessageShortFormMessage message from the Input protocol.
 *
 * <p>Short-format Exchange Quotation Message (QQ). Transmits Bid and Ask price and size from an Exchange to the SIP.</p>
 */
public final class ProtectedExchangeQuoteMessageShortFormMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Q';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Protected Exchange Quote Message Short Form Message";

    /**
     * Originating Participant
     */
    private final OrigField orig = new OrigField();

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     */
    private final FeedSequenceField feedSequence = new FeedSequenceField();

    /**
     * Participant Token, pass-through value
     */
    private final PartTokenField partToken = new PartTokenField();

    /**
     * Security Identifier (short form, 5 chars)
     */
    private final SymbolShortField symbolShort = new SymbolShortField();

    /**
     * Bid Price (short form, implied 2 decimal precision)
     */
    private final BidShortField bidShort = new BidShortField();

    /**
     * Bid Size (short form)
     */
    private final BidSizeShortField bidSizeShort = new BidSizeShortField();

    /**
     * Ask Price (short form, implied 2 decimal precision)
     */
    private final AskShortField askShort = new AskShortField();

    /**
     * Ask Size (short form)
     */
    private final AskSizeShortField askSizeShort = new AskSizeShortField();

    /**
     * Quote Condition code
     */
    private final CondField cond = new CondField();

    /**
     * Retail Interest Indicator code
     */
    private final RiiField rii = new RiiField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orig, timestampField, feedSequence, partToken, symbolShort, bidShort, bidSizeShort, askShort, askSizeShort, cond, rii);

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
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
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
     * Security Identifier (short form, 5 chars)
     *
     * @return the SymbolShort field
     */
    public SymbolShortField symbolShort() {
        return symbolShort;
    }

    /**
     * Bid Price (short form, implied 2 decimal precision)
     *
     * @return the BidShort field
     */
    public BidShortField bidShort() {
        return bidShort;
    }

    /**
     * Bid Size (short form)
     *
     * @return the BidSizeShort field
     */
    public BidSizeShortField bidSizeShort() {
        return bidSizeShort;
    }

    /**
     * Ask Price (short form, implied 2 decimal precision)
     *
     * @return the AskShort field
     */
    public AskShortField askShort() {
        return askShort;
    }

    /**
     * Ask Size (short form)
     *
     * @return the AskSizeShort field
     */
    public AskSizeShortField askSizeShort() {
        return askSizeShort;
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
     * Retail Interest Indicator code
     *
     * @return the Rii field
     */
    public RiiField rii() {
        return rii;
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
        return Optional.ofNullable(timestampField.value());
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!feedSequence.parse(data, cursor)) {
            return false;
        }
        cursor += FeedSequenceField.BYTE_LENGTH;
        if (!partToken.parse(data, cursor)) {
            return false;
        }
        cursor += PartTokenField.BYTE_LENGTH;
        if (!symbolShort.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolShortField.BYTE_LENGTH;
        if (!bidShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidShortField.BYTE_LENGTH;
        if (!bidSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeShortField.BYTE_LENGTH;
        if (!askShort.parse(data, cursor)) {
            return false;
        }
        cursor += AskShortField.BYTE_LENGTH;
        if (!askSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeShortField.BYTE_LENGTH;
        if (!cond.parse(data, cursor)) {
            return false;
        }
        cursor += CondField.BYTE_LENGTH;
        return rii.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orig.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = feedSequence.encode(data, cursor);
        cursor = partToken.encode(data, cursor);
        cursor = symbolShort.encode(data, cursor);
        cursor = bidShort.encode(data, cursor);
        cursor = bidSizeShort.encode(data, cursor);
        cursor = askShort.encode(data, cursor);
        cursor = askSizeShort.encode(data, cursor);
        cursor = cond.encode(data, cursor);
        cursor = rii.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "FeedSequence" -> Optional.of(feedSequence);
            case "PartToken" -> Optional.of(partToken);
            case "SymbolShort" -> Optional.of(symbolShort);
            case "BidShort" -> Optional.of(bidShort);
            case "BidSizeShort" -> Optional.of(bidSizeShort);
            case "AskShort" -> Optional.of(askShort);
            case "AskSizeShort" -> Optional.of(askSizeShort);
            case "Cond" -> Optional.of(cond);
            case "Rii" -> Optional.of(rii);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ProtectedExchangeQuoteMessageShortFormMessage message)) {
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
        if (!(other instanceof ProtectedExchangeQuoteMessageShortFormMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
