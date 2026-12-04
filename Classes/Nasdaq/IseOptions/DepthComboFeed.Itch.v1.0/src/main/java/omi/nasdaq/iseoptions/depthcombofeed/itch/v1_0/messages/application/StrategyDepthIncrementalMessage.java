package omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.AskMarketSizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.AskNttMarketSizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.BidMarketSizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.BidNttMarketSizeField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.NumberOfDepthIncrementalsField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.QuoteConditionField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.StrategyIdField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.fields.TimestampField;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.groups.DepthIncrementalsEntry;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.groups.DepthIncrementalsList;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.Field;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.Message;
import omi.nasdaq.iseoptions.depthcombofeed.itch.v1_0.types.PrintOptions;

/**
 * Represents the StrategyDepthIncrementalMessage message from the DepthComboFeed protocol.
 *
 * <p>This message is used to send information regarding any of the top five price levels of an option’s order book. The message may contain multiple repeating items, each of which updates one side of one price level. All repeating items within the message relate to the same option.</p>
 */
public final class StrategyDepthIncrementalMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'K';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 28;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Strategy Depth Incremental Message";

    /**
     * The time, expressed as the number of nanoseconds after midnight.
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * ISE’s Strategy ID assigned daily, valid while there are any open complex orders for the day
     */
    private final StrategyIdField strategyId = new StrategyIdField();

    /**
     * Whether the strategy is quoting regularly or is pre-open or halted
     */
    private final QuoteConditionField quoteCondition = new QuoteConditionField();

    /**
     * The aggregate market size on Bid side.
     */
    private final BidMarketSizeField bidMarketSize = new BidMarketSizeField();

    /**
     * The aggregate market size on Ask side.
     */
    private final AskMarketSizeField askMarketSize = new AskMarketSizeField();

    /**
     * The aggregate market size on Bid side.
     */
    private final BidNttMarketSizeField bidNttMarketSize = new BidNttMarketSizeField();

    /**
     * The aggregate market size on Ask side.
     */
    private final AskNttMarketSizeField askNttMarketSize = new AskNttMarketSizeField();

    /**
     * Number of times the following 7 fields repeat. If the number of incrementals is N (the value of this field), then the offsets are evaluated “N” times, with values 0 to N-1 inclusive.
     */
    private final NumberOfDepthIncrementalsField numberOfDepthIncrementals = new NumberOfDepthIncrementalsField();

    /**
     * One update of one side of one price level. The Price, Size, Cust Size, ProCust Size and NTTSize fields are present for New and Change Update Actions only; if Update Action is Delete or Delete From they are absent, so the entry is 23 or 3 bytes long.
     */
    private final DepthIncrementalsList depthIncrementals = new DepthIncrementalsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, strategyId, quoteCondition, bidMarketSize, askMarketSize, bidNttMarketSize, askNttMarketSize, numberOfDepthIncrementals);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The time, expressed as the number of nanoseconds after midnight.
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * ISE’s Strategy ID assigned daily, valid while there are any open complex orders for the day
     *
     * @return the StrategyId field
     */
    public StrategyIdField strategyId() {
        return strategyId;
    }

    /**
     * Whether the strategy is quoting regularly or is pre-open or halted
     *
     * @return the QuoteCondition field
     */
    public QuoteConditionField quoteCondition() {
        return quoteCondition;
    }

    /**
     * The aggregate market size on Bid side.
     *
     * @return the BidMarketSize field
     */
    public BidMarketSizeField bidMarketSize() {
        return bidMarketSize;
    }

    /**
     * The aggregate market size on Ask side.
     *
     * @return the AskMarketSize field
     */
    public AskMarketSizeField askMarketSize() {
        return askMarketSize;
    }

    /**
     * The aggregate market size on Bid side.
     *
     * @return the BidNttMarketSize field
     */
    public BidNttMarketSizeField bidNttMarketSize() {
        return bidNttMarketSize;
    }

    /**
     * The aggregate market size on Ask side.
     *
     * @return the AskNttMarketSize field
     */
    public AskNttMarketSizeField askNttMarketSize() {
        return askNttMarketSize;
    }

    /**
     * Number of times the following 7 fields repeat. If the number of incrementals is N (the value of this field), then the offsets are evaluated “N” times, with values 0 to N-1 inclusive.
     *
     * @return the NumberOfDepthIncrementals field
     */
    public NumberOfDepthIncrementalsField numberOfDepthIncrementals() {
        return numberOfDepthIncrementals;
    }

    /**
     * One update of one side of one price level. The Price, Size, Cust Size, ProCust Size and NTTSize fields are present for New and Change Update Actions only; if Update Action is Delete or Delete From they are absent, so the entry is 23 or 3 bytes long.
     *
     * <p>Encode writes this list's size to the NumberOfDepthIncrementals field.</p>
     *
     * @return the DepthIncrementals entries
     */
    public DepthIncrementalsList depthIncrementals() {
        return depthIncrementals;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + depthIncrementals.byteLength();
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
        return Optional.empty();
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!strategyId.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyIdField.BYTE_LENGTH;
        if (!quoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteConditionField.BYTE_LENGTH;
        if (!bidMarketSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidMarketSizeField.BYTE_LENGTH;
        if (!askMarketSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskMarketSizeField.BYTE_LENGTH;
        if (!bidNttMarketSize.parse(data, cursor)) {
            return false;
        }
        cursor += BidNttMarketSizeField.BYTE_LENGTH;
        if (!askNttMarketSize.parse(data, cursor)) {
            return false;
        }
        cursor += AskNttMarketSizeField.BYTE_LENGTH;
        if (!numberOfDepthIncrementals.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfDepthIncrementalsField.BYTE_LENGTH;
        if (!depthIncrementals.parse(data, cursor, end, numberOfDepthIncrementals.value())) {
            return false;
        }
        cursor += depthIncrementals.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (depthIncrementals.size() > 255) {
            throw new IllegalStateException("depthIncrementals holds " + depthIncrementals.size() + " entries, more than its count field can state");
        }
        numberOfDepthIncrementals.value((short) depthIncrementals.size());
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = strategyId.encode(data, cursor);
        cursor = quoteCondition.encode(data, cursor);
        cursor = bidMarketSize.encode(data, cursor);
        cursor = askMarketSize.encode(data, cursor);
        cursor = bidNttMarketSize.encode(data, cursor);
        cursor = askNttMarketSize.encode(data, cursor);
        cursor = numberOfDepthIncrementals.encode(data, cursor);
        cursor = depthIncrementals.encode(data, cursor);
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
        depthIncrementals.clear();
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
            if (field != numberOfDepthIncrementals && !field.isRecognized()) {
                return false;
            }
        }
        return depthIncrementals.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfDepthIncrementals && !field.isValid()) {
                return false;
            }
        }
        if (!depthIncrementals.isValid()) {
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
        if (!timestampField.isDecoded()) {
            return Optional.of(timestampField);
        }
        if (!strategyId.isDecoded()) {
            return Optional.of(strategyId);
        }
        if (!quoteCondition.isDecoded()) {
            return Optional.of(quoteCondition);
        }
        if (!bidMarketSize.isDecoded()) {
            return Optional.of(bidMarketSize);
        }
        if (!askMarketSize.isDecoded()) {
            return Optional.of(askMarketSize);
        }
        if (!bidNttMarketSize.isDecoded()) {
            return Optional.of(bidNttMarketSize);
        }
        if (!askNttMarketSize.isDecoded()) {
            return Optional.of(askNttMarketSize);
        }
        if (!numberOfDepthIncrementals.isDecoded()) {
            return Optional.of(numberOfDepthIncrementals);
        }
        if (!depthIncrementals.isDecoded()) {
            return Optional.of(depthIncrementals.failedEntry().flatMap(DepthIncrementalsEntry::failedAt).orElse(numberOfDepthIncrementals));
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
            case "Timestamp" -> Optional.of(timestampField);
            case "StrategyId" -> Optional.of(strategyId);
            case "QuoteCondition" -> Optional.of(quoteCondition);
            case "BidMarketSize" -> Optional.of(bidMarketSize);
            case "AskMarketSize" -> Optional.of(askMarketSize);
            case "BidNttMarketSize" -> Optional.of(bidNttMarketSize);
            case "AskNttMarketSize" -> Optional.of(askNttMarketSize);
            case "NumberOfDepthIncrementals" -> Optional.of(numberOfDepthIncrementals);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StrategyDepthIncrementalMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(depthIncrementals.diffFields(message.depthIncrementals));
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
            depthIncrementals.toFormattedString(builder, options);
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
        depthIncrementals.toFormattedString(builder, nested);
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
        if (!(other instanceof StrategyDepthIncrementalMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && depthIncrementals.equals(message.depthIncrementals);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, depthIncrementals);
    }
}
