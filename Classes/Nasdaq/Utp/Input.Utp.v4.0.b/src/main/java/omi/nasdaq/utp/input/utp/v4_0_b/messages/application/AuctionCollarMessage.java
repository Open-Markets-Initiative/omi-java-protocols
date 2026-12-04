package omi.nasdaq.utp.input.utp.v4_0_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.ActionSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CollarDownPriceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CollarExtensionField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CollarReferencePriceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.CollarUpPriceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.FeedSequenceField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.OrigField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.PartTokenField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.SymbolLongField;
import omi.nasdaq.utp.input.utp.v4_0_b.fields.TimestampField;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Field;
import omi.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.nasdaq.utp.input.utp.v4_0_b.types.PrintOptions;

/**
 * Represents the AuctionCollarMessage message from the Input protocol.
 *
 * <p>Auction Collar Message (AE). Listing market provides new Price Protection Limits used during LULD trading pauses (and during extended operational hours).</p>
 */
public final class AuctionCollarMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'E';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Auction Collar Message";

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
     * Trading Action Sequence Number — per-symbol sequence
     */
    private final ActionSequenceField actionSequence = new ActionSequenceField();

    /**
     * Reference price used to set collar
     */
    private final CollarReferencePriceField collarReferencePrice = new CollarReferencePriceField();

    /**
     * Collar Up Price
     */
    private final CollarUpPriceField collarUpPrice = new CollarUpPriceField();

    /**
     * Collar Down Price
     */
    private final CollarDownPriceField collarDownPrice = new CollarDownPriceField();

    /**
     * Collar Extension Indicator
     */
    private final CollarExtensionField collarExtension = new CollarExtensionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orig, timestampField, feedSequence, partToken, symbolLong, actionSequence, collarReferencePrice, collarUpPrice, collarDownPrice, collarExtension);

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
     * Trading Action Sequence Number — per-symbol sequence
     *
     * @return the ActionSequence field
     */
    public ActionSequenceField actionSequence() {
        return actionSequence;
    }

    /**
     * Reference price used to set collar
     *
     * @return the CollarReferencePrice field
     */
    public CollarReferencePriceField collarReferencePrice() {
        return collarReferencePrice;
    }

    /**
     * Collar Up Price
     *
     * @return the CollarUpPrice field
     */
    public CollarUpPriceField collarUpPrice() {
        return collarUpPrice;
    }

    /**
     * Collar Down Price
     *
     * @return the CollarDownPrice field
     */
    public CollarDownPriceField collarDownPrice() {
        return collarDownPrice;
    }

    /**
     * Collar Extension Indicator
     *
     * @return the CollarExtension field
     */
    public CollarExtensionField collarExtension() {
        return collarExtension;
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
        if (!actionSequence.parse(data, cursor)) {
            return false;
        }
        cursor += ActionSequenceField.BYTE_LENGTH;
        if (!collarReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += CollarReferencePriceField.BYTE_LENGTH;
        if (!collarUpPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CollarUpPriceField.BYTE_LENGTH;
        if (!collarDownPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CollarDownPriceField.BYTE_LENGTH;
        return collarExtension.parse(data, cursor);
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
        cursor = actionSequence.encode(data, cursor);
        cursor = collarReferencePrice.encode(data, cursor);
        cursor = collarUpPrice.encode(data, cursor);
        cursor = collarDownPrice.encode(data, cursor);
        cursor = collarExtension.encode(data, cursor);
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
            case "ActionSequence" -> Optional.of(actionSequence);
            case "CollarReferencePrice" -> Optional.of(collarReferencePrice);
            case "CollarUpPrice" -> Optional.of(collarUpPrice);
            case "CollarDownPrice" -> Optional.of(collarDownPrice);
            case "CollarExtension" -> Optional.of(collarExtension);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AuctionCollarMessage message)) {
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
        if (!(other instanceof AuctionCollarMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
