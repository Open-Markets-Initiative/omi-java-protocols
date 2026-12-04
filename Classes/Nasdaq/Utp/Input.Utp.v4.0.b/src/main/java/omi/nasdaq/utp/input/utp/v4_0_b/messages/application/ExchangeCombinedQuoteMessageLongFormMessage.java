package omi.nasdaq.utp.input.utp.v4_0_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.AskLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.AskSizeLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BidLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.BidSizeLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CondField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.FeedSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OlAskLevelCountField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OlBidLevelCountField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.PartTokenField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.RiiField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.SymbolLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.TimestampField;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotAskLongFormAttachmentEntry;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotAskLongFormAttachmentList;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotBidLongFormAttachmentEntry;
import omi.nasdaq.utp.input.utp.v4_0_b.groups.OddLotBidLongFormAttachmentList;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Field;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.nasdaq.utp.input.utp.v4_0_b.types.PrintOptions;

/**
 * Represents the ExchangeCombinedQuoteMessageLongFormMessage message from the Input protocol.
 *
 * <p>Long-format Exchange Combined Quotation Message (QK).</p>
 */
public final class ExchangeCombinedQuoteMessageLongFormMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'K';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 67;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Exchange Combined Quote Message Long Form Message";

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
     * Retail Interest Indicator code
     */
    private final RiiField rii = new RiiField();

    /**
     * Number of Odd Lot Bid Levels Attached
     */
    private final OlBidLevelCountField olBidLevelCount = new OlBidLevelCountField();

    /**
     * Number of Odd Lot Ask Levels Attached
     */
    private final OlAskLevelCountField olAskLevelCount = new OlAskLevelCountField();

    /**
     * Long-form Odd Lot Quote Attachment for the bid side. Repeats olBidLevelCount times.
     */
    private final OddLotBidLongFormAttachmentList oddLotBidLongFormAttachment = new OddLotBidLongFormAttachmentList();

    /**
     * Long-form Odd Lot Quote Attachment for the ask side. Repeats olAskLevelCount times.
     */
    private final OddLotAskLongFormAttachmentList oddLotAskLongFormAttachment = new OddLotAskLongFormAttachmentList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orig, timestampField, feedSequence, partToken, symbolLong, bidLong, bidSizeLong, askLong, askSizeLong, cond, rii, olBidLevelCount, olAskLevelCount);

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
     * Retail Interest Indicator code
     *
     * @return the Rii field
     */
    public RiiField rii() {
        return rii;
    }

    /**
     * Number of Odd Lot Bid Levels Attached
     *
     * @return the OlBidLevelCount field
     */
    public OlBidLevelCountField olBidLevelCount() {
        return olBidLevelCount;
    }

    /**
     * Number of Odd Lot Ask Levels Attached
     *
     * @return the OlAskLevelCount field
     */
    public OlAskLevelCountField olAskLevelCount() {
        return olAskLevelCount;
    }

    /**
     * Long-form Odd Lot Quote Attachment for the bid side. Repeats olBidLevelCount times.
     *
     * <p>Encode writes this list's size to the OlBidLevelCount field.</p>
     *
     * @return the OddLotBidLongFormAttachment entries
     */
    public OddLotBidLongFormAttachmentList oddLotBidLongFormAttachment() {
        return oddLotBidLongFormAttachment;
    }

    /**
     * Long-form Odd Lot Quote Attachment for the ask side. Repeats olAskLevelCount times.
     *
     * <p>Encode writes this list's size to the OlAskLevelCount field.</p>
     *
     * @return the OddLotAskLongFormAttachment entries
     */
    public OddLotAskLongFormAttachmentList oddLotAskLongFormAttachment() {
        return oddLotAskLongFormAttachment;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + oddLotBidLongFormAttachment.byteLength() + oddLotAskLongFormAttachment.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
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
        if (!rii.parse(data, cursor)) {
            return false;
        }
        cursor += RiiField.BYTE_LENGTH;
        if (!olBidLevelCount.parse(data, cursor)) {
            return false;
        }
        cursor += OlBidLevelCountField.BYTE_LENGTH;
        if (!olAskLevelCount.parse(data, cursor)) {
            return false;
        }
        cursor += OlAskLevelCountField.BYTE_LENGTH;
        if (!oddLotBidLongFormAttachment.parse(data, cursor, end, olBidLevelCount.value())) {
            return false;
        }
        cursor += oddLotBidLongFormAttachment.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotAskLongFormAttachment.parse(data, cursor, end, olAskLevelCount.value())) {
            return false;
        }
        cursor += oddLotAskLongFormAttachment.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (oddLotBidLongFormAttachment.size() > 65535) {
            throw new IllegalStateException("oddLotBidLongFormAttachment holds " + oddLotBidLongFormAttachment.size() + " entries, more than its count field can state");
        }
        if (oddLotAskLongFormAttachment.size() > 65535) {
            throw new IllegalStateException("oddLotAskLongFormAttachment holds " + oddLotAskLongFormAttachment.size() + " entries, more than its count field can state");
        }
        olBidLevelCount.value(oddLotBidLongFormAttachment.size());
        olAskLevelCount.value(oddLotAskLongFormAttachment.size());
        int cursor = offset;
        cursor = orig.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = feedSequence.encode(data, cursor);
        cursor = partToken.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = bidLong.encode(data, cursor);
        cursor = bidSizeLong.encode(data, cursor);
        cursor = askLong.encode(data, cursor);
        cursor = askSizeLong.encode(data, cursor);
        cursor = cond.encode(data, cursor);
        cursor = rii.encode(data, cursor);
        cursor = olBidLevelCount.encode(data, cursor);
        cursor = olAskLevelCount.encode(data, cursor);
        cursor = oddLotBidLongFormAttachment.encode(data, cursor);
        cursor = oddLotAskLongFormAttachment.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        oddLotBidLongFormAttachment.clear();
        oddLotAskLongFormAttachment.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != olBidLevelCount && field != olAskLevelCount && !field.isRecognized()) {
                return false;
            }
        }
        if (!oddLotBidLongFormAttachment.isRecognized()) {
            return false;
        }
        return oddLotAskLongFormAttachment.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != olBidLevelCount && field != olAskLevelCount && !field.isValid()) {
                return false;
            }
        }
        if (!oddLotBidLongFormAttachment.isValid()) {
            return false;
        }
        if (!oddLotAskLongFormAttachment.isValid()) {
            return false;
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
        if (!orig.isDecoded()) {
            return Optional.of(orig);
        }
        if (!timestampField.isDecoded()) {
            return Optional.of(timestampField);
        }
        if (!feedSequence.isDecoded()) {
            return Optional.of(feedSequence);
        }
        if (!partToken.isDecoded()) {
            return Optional.of(partToken);
        }
        if (!symbolLong.isDecoded()) {
            return Optional.of(symbolLong);
        }
        if (!bidLong.isDecoded()) {
            return Optional.of(bidLong);
        }
        if (!bidSizeLong.isDecoded()) {
            return Optional.of(bidSizeLong);
        }
        if (!askLong.isDecoded()) {
            return Optional.of(askLong);
        }
        if (!askSizeLong.isDecoded()) {
            return Optional.of(askSizeLong);
        }
        if (!cond.isDecoded()) {
            return Optional.of(cond);
        }
        if (!rii.isDecoded()) {
            return Optional.of(rii);
        }
        if (!olBidLevelCount.isDecoded()) {
            return Optional.of(olBidLevelCount);
        }
        if (!olAskLevelCount.isDecoded()) {
            return Optional.of(olAskLevelCount);
        }
        if (!oddLotBidLongFormAttachment.isDecoded()) {
            return Optional.of(oddLotBidLongFormAttachment.failedEntry().flatMap(OddLotBidLongFormAttachmentEntry::failedAt).orElse(olBidLevelCount));
        }
        if (!oddLotAskLongFormAttachment.isDecoded()) {
            return Optional.of(oddLotAskLongFormAttachment.failedEntry().flatMap(OddLotAskLongFormAttachmentEntry::failedAt).orElse(olAskLevelCount));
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
            case "SymbolLong" -> Optional.of(symbolLong);
            case "BidLong" -> Optional.of(bidLong);
            case "BidSizeLong" -> Optional.of(bidSizeLong);
            case "AskLong" -> Optional.of(askLong);
            case "AskSizeLong" -> Optional.of(askSizeLong);
            case "Cond" -> Optional.of(cond);
            case "Rii" -> Optional.of(rii);
            case "OlBidLevelCount" -> Optional.of(olBidLevelCount);
            case "OlAskLevelCount" -> Optional.of(olAskLevelCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExchangeCombinedQuoteMessageLongFormMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(oddLotBidLongFormAttachment.diffFields(message.oddLotBidLongFormAttachment));
        changed.addAll(oddLotAskLongFormAttachment.diffFields(message.oddLotAskLongFormAttachment));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            oddLotBidLongFormAttachment.toFormattedString(builder, options);
            builder.append(", ");
            oddLotAskLongFormAttachment.toFormattedString(builder, options);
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
        oddLotBidLongFormAttachment.toFormattedString(builder, nested);
        oddLotAskLongFormAttachment.toFormattedString(builder, nested);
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
        if (!(other instanceof ExchangeCombinedQuoteMessageLongFormMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && oddLotBidLongFormAttachment.equals(message.oddLotBidLongFormAttachment) && oddLotAskLongFormAttachment.equals(message.oddLotAskLongFormAttachment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, oddLotBidLongFormAttachment, oddLotAskLongFormAttachment);
    }
}
