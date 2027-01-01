package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.DayHighPriceDiffRangeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.DayLowPriceDiffRangeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.DeleteFlagField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.OpHighPriceDiffRangeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.OpLowPriceDiffRangeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.ReferencePriceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.StSpdEligibilityField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.Token1Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.Token2Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.structs.SecInfo1;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.structs.SecInfo2;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.PrintOptions;

/**
 * Represents the SpreadCombinationMasterChangeMessage message from the Broadcast protocol.
 *
 * <p>Broadcasts a change to the spread combination master, and periodically the combinations changed during the day</p>
 */
public final class SpreadCombinationMasterChangeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Spread Combination Master Change Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 89, 1, 91, 1 };

    /**
     * Token number of the security with the earlier expiry
     */
    private final Token1Field token1 = new Token1Field();

    /**
     * Token number of the security with the later expiry
     */
    private final Token2Field token2 = new Token2Field();

    /**
     * Settlement price of the first leg, the base of the price difference ranges
     */
    private final ReferencePriceField referencePrice = new ReferencePriceField();

    /**
     * Day low price difference range
     */
    private final DayLowPriceDiffRangeField dayLowPriceDiffRange = new DayLowPriceDiffRangeField();

    /**
     * Day high price difference range
     */
    private final DayHighPriceDiffRangeField dayHighPriceDiffRange = new DayHighPriceDiffRangeField();

    /**
     * Operating low price difference range
     */
    private final OpLowPriceDiffRangeField opLowPriceDiffRange = new OpLowPriceDiffRangeField();

    /**
     * Operating high price difference range
     */
    private final OpHighPriceDiffRangeField opHighPriceDiffRange = new OpHighPriceDiffRangeField();

    /**
     * Whether the spread combination is allowed to trade
     */
    private final StSpdEligibilityField stSpdEligibility = new StSpdEligibilityField();

    /**
     * Whether the security is deleted
     */
    private final DeleteFlagField deleteFlag = new DeleteFlagField();

    /**
     * SecInfo1
     */
    private final SecInfo1 secInfo1 = new SecInfo1();

    /**
     * SecInfo2
     */
    private final SecInfo2 secInfo2 = new SecInfo2();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(token1), List.<Field>of(token2), secInfo1.fields(), secInfo2.fields(), List.<Field>of(referencePrice), List.<Field>of(dayLowPriceDiffRange), List.<Field>of(dayHighPriceDiffRange), List.<Field>of(opLowPriceDiffRange), List.<Field>of(opHighPriceDiffRange), List.<Field>of(stSpdEligibility), List.<Field>of(deleteFlag)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security with the earlier expiry
     *
     * @return the Token1 field
     */
    public Token1Field token1() {
        return token1;
    }

    /**
     * Token number of the security with the later expiry
     *
     * @return the Token2 field
     */
    public Token2Field token2() {
        return token2;
    }

    /**
     * Settlement price of the first leg, the base of the price difference ranges
     *
     * @return the ReferencePrice field
     */
    public ReferencePriceField referencePrice() {
        return referencePrice;
    }

    /**
     * Day low price difference range
     *
     * @return the DayLowPriceDiffRange field
     */
    public DayLowPriceDiffRangeField dayLowPriceDiffRange() {
        return dayLowPriceDiffRange;
    }

    /**
     * Day high price difference range
     *
     * @return the DayHighPriceDiffRange field
     */
    public DayHighPriceDiffRangeField dayHighPriceDiffRange() {
        return dayHighPriceDiffRange;
    }

    /**
     * Operating low price difference range
     *
     * @return the OpLowPriceDiffRange field
     */
    public OpLowPriceDiffRangeField opLowPriceDiffRange() {
        return opLowPriceDiffRange;
    }

    /**
     * Operating high price difference range
     *
     * @return the OpHighPriceDiffRange field
     */
    public OpHighPriceDiffRangeField opHighPriceDiffRange() {
        return opHighPriceDiffRange;
    }

    /**
     * Whether the spread combination is allowed to trade
     *
     * @return the StSpdEligibility field
     */
    public StSpdEligibilityField stSpdEligibility() {
        return stSpdEligibility;
    }

    /**
     * Whether the security is deleted
     *
     * @return the DeleteFlag field
     */
    public DeleteFlagField deleteFlag() {
        return deleteFlag;
    }

    /**
     * SecInfo1
     *
     * @return the SecInfo1 record
     */
    public SecInfo1 secInfo1() {
        return secInfo1;
    }

    /**
     * SecInfo2
     *
     * @return the SecInfo2 record
     */
    public SecInfo2 secInfo2() {
        return secInfo2;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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
        return PADDING.clone();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!token1.parse(data, cursor)) {
            return false;
        }
        cursor += Token1Field.BYTE_LENGTH;
        if (!token2.parse(data, cursor)) {
            return false;
        }
        cursor += Token2Field.BYTE_LENGTH;
        if (!secInfo1.parseFrom(data, cursor, end - 54)) {
            return false;
        }
        cursor += secInfo1.byteLength();
        if (!secInfo2.parseFrom(data, cursor, end - 24)) {
            return false;
        }
        cursor += secInfo2.byteLength();
        if (!referencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ReferencePriceField.BYTE_LENGTH;
        if (!dayLowPriceDiffRange.parse(data, cursor)) {
            return false;
        }
        cursor += DayLowPriceDiffRangeField.BYTE_LENGTH;
        if (!dayHighPriceDiffRange.parse(data, cursor)) {
            return false;
        }
        cursor += DayHighPriceDiffRangeField.BYTE_LENGTH;
        if (!opLowPriceDiffRange.parse(data, cursor)) {
            return false;
        }
        cursor += OpLowPriceDiffRangeField.BYTE_LENGTH;
        if (!opHighPriceDiffRange.parse(data, cursor)) {
            return false;
        }
        cursor += OpHighPriceDiffRangeField.BYTE_LENGTH;
        if (!stSpdEligibility.parse(data, cursor)) {
            return false;
        }
        cursor += StSpdEligibilityField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!deleteFlag.parse(data, cursor)) {
            return false;
        }
        cursor += DeleteFlagField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token1.encode(data, cursor);
        cursor = token2.encode(data, cursor);
        cursor = secInfo1.encode(data, cursor);
        cursor = secInfo2.encode(data, cursor);
        cursor = referencePrice.encode(data, cursor);
        cursor = dayLowPriceDiffRange.encode(data, cursor);
        cursor = dayHighPriceDiffRange.encode(data, cursor);
        cursor = opLowPriceDiffRange.encode(data, cursor);
        cursor = opHighPriceDiffRange.encode(data, cursor);
        cursor = stSpdEligibility.encode(data, cursor);
        if (buffer != null && buffer.length >= 90) {
            System.arraycopy(buffer, 89, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = deleteFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 92) {
            System.arraycopy(buffer, 91, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
        secInfo1.clear();
        secInfo2.clear();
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
            case "Token1" -> Optional.of(token1);
            case "Token2" -> Optional.of(token2);
            case "ReferencePrice" -> Optional.of(referencePrice);
            case "DayLowPriceDiffRange" -> Optional.of(dayLowPriceDiffRange);
            case "DayHighPriceDiffRange" -> Optional.of(dayHighPriceDiffRange);
            case "OpLowPriceDiffRange" -> Optional.of(opLowPriceDiffRange);
            case "OpHighPriceDiffRange" -> Optional.of(opHighPriceDiffRange);
            case "StSpdEligibility" -> Optional.of(stSpdEligibility);
            case "DeleteFlag" -> Optional.of(deleteFlag);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SpreadCombinationMasterChangeMessage message)) {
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
        if (!(other instanceof SpreadCombinationMasterChangeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
