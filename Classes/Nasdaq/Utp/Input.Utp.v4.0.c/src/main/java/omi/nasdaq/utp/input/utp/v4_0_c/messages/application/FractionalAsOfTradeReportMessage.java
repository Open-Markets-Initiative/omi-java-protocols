package omi.nasdaq.utp.input.utp.v4_0_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.FeedSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.OrigField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.PartTokenField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.PriceField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.ReversalField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.SideField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.SsdayField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.SymbolLongField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.TimestampField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.TradeIdField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.TradeTimeField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.TrcondField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.TtExemptField;
import omi.nasdaq.utp.input.utp.v4_0_c.fields.VolumeFractionalField;
import omi.nasdaq.utp.input.utp.v4_0_c.types.Field;
import omi.nasdaq.utp.input.utp.v4_0_c.types.Message;
import omi.nasdaq.utp.input.utp.v4_0_c.types.PrintOptions;

/**
 * Represents the FractionalAsOfTradeReportMessage message from the Input protocol.
 *
 * <p>Fractional As/Of Trade Report Message (TQ).</p>
 */
public final class FractionalAsOfTradeReportMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Q';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional As Of Trade Report Message";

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
     * Trade Identifier — per-symbol sequence starting at 1
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Trade Through Exempt Flag
     */
    private final TtExemptField ttExempt = new TtExemptField();

    /**
     * Sale Condition (4-byte positional)
     */
    private final TrcondField trcond = new TrcondField();

    /**
     * Seller Sales Day
     */
    private final SsdayField ssday = new SsdayField();

    /**
     * Side of execution
     */
    private final SideField side = new SideField();

    /**
     * Trade Price
     */
    private final PriceField price = new PriceField();

    /**
     * Trade Volume (implied 6 decimals)
     */
    private final VolumeFractionalField volumeFractional = new VolumeFractionalField();

    /**
     * Time of trade (may be prior day, nanoseconds since Epoch)
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * Reversal Indicator (Y/N)
     */
    private final ReversalField reversal = new ReversalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orig, timestampField, feedSequence, partToken, symbolLong, tradeId, ttExempt, trcond, ssday, side, price, volumeFractional, tradeTime, reversal);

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
     * Trade Identifier — per-symbol sequence starting at 1
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Trade Through Exempt Flag
     *
     * @return the TtExempt field
     */
    public TtExemptField ttExempt() {
        return ttExempt;
    }

    /**
     * Sale Condition (4-byte positional)
     *
     * @return the Trcond field
     */
    public TrcondField trcond() {
        return trcond;
    }

    /**
     * Seller Sales Day
     *
     * @return the Ssday field
     */
    public SsdayField ssday() {
        return ssday;
    }

    /**
     * Side of execution
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Trade Price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Trade Volume (implied 6 decimals)
     *
     * @return the VolumeFractional field
     */
    public VolumeFractionalField volumeFractional() {
        return volumeFractional;
    }

    /**
     * Time of trade (may be prior day, nanoseconds since Epoch)
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
    }

    /**
     * Reversal Indicator (Y/N)
     *
     * @return the Reversal field
     */
    public ReversalField reversal() {
        return reversal;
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
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!ttExempt.parse(data, cursor)) {
            return false;
        }
        cursor += TtExemptField.BYTE_LENGTH;
        if (!trcond.parse(data, cursor)) {
            return false;
        }
        cursor += TrcondField.BYTE_LENGTH;
        if (!ssday.parse(data, cursor)) {
            return false;
        }
        cursor += SsdayField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!volumeFractional.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeFractionalField.BYTE_LENGTH;
        if (!tradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeField.BYTE_LENGTH;
        return reversal.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orig.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = feedSequence.encode(data, cursor);
        cursor = partToken.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = ttExempt.encode(data, cursor);
        cursor = trcond.encode(data, cursor);
        cursor = ssday.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = volumeFractional.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
        cursor = reversal.encode(data, cursor);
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
            case "SymbolLong" -> Optional.of(symbolLong);
            case "TradeId" -> Optional.of(tradeId);
            case "TtExempt" -> Optional.of(ttExempt);
            case "Trcond" -> Optional.of(trcond);
            case "Ssday" -> Optional.of(ssday);
            case "Side" -> Optional.of(side);
            case "Price" -> Optional.of(price);
            case "VolumeFractional" -> Optional.of(volumeFractional);
            case "TradeTime" -> Optional.of(tradeTime);
            case "Reversal" -> Optional.of(reversal);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalAsOfTradeReportMessage message)) {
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
        if (!(other instanceof FractionalAsOfTradeReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
