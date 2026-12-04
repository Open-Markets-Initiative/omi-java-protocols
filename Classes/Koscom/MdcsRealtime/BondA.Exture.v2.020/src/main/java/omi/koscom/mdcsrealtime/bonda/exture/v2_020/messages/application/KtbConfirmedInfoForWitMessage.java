package omi.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AccumulatedTradingValueLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.AccumulatedTradingVolumeLongField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.BidClosingDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.CancellationField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.fields.TradingDateField;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.bonda.exture.v2_020.types.PrintOptions;

/**
 * Represents the KtbConfirmedInfoForWitMessage message from the BondA protocol.
 *
 * <p>KTB Confirmed info for WIT (When-Issued Trading).</p>
 */
public final class KtbConfirmedInfoForWitMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Ktb Confirmed Info For Wit Message";

    /**
     * ISIN Code
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Trading date
     */
    private final TradingDateField tradingDate = new TradingDateField();

    /**
     * Bid Closing Date.
     */
    private final BidClosingDateField bidClosingDate = new BidClosingDateField();

    /**
     * Accumulated Trading Volume
     */
    private final AccumulatedTradingVolumeLongField accumulatedTradingVolumeLong = new AccumulatedTradingVolumeLongField();

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     */
    private final AccumulatedTradingValueLongField accumulatedTradingValueLong = new AccumulatedTradingValueLongField();

    /**
     * Y/N to Cancellation.
     */
    private final CancellationField cancellation = new CancellationField();

    /**
     * A keyword indicating the end of a message. (%HFF)
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, tradingDate, bidClosingDate, accumulatedTradingVolumeLong, accumulatedTradingValueLong, cancellation, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ISIN Code
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Trading date
     *
     * @return the TradingDate field
     */
    public TradingDateField tradingDate() {
        return tradingDate;
    }

    /**
     * Bid Closing Date.
     *
     * @return the BidClosingDate field
     */
    public BidClosingDateField bidClosingDate() {
        return bidClosingDate;
    }

    /**
     * Accumulated Trading Volume
     *
     * @return the AccumulatedTradingVolumeLong field
     */
    public AccumulatedTradingVolumeLongField accumulatedTradingVolumeLong() {
        return accumulatedTradingVolumeLong;
    }

    /**
     * Accumulated trading value Trading value=trading amount*trading price
     *
     * @return the AccumulatedTradingValueLong field
     */
    public AccumulatedTradingValueLongField accumulatedTradingValueLong() {
        return accumulatedTradingValueLong;
    }

    /**
     * Y/N to Cancellation.
     *
     * @return the Cancellation field
     */
    public CancellationField cancellation() {
        return cancellation;
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!tradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateField.BYTE_LENGTH;
        if (!bidClosingDate.parse(data, cursor)) {
            return false;
        }
        cursor += BidClosingDateField.BYTE_LENGTH;
        if (!accumulatedTradingVolumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingVolumeLongField.BYTE_LENGTH;
        if (!accumulatedTradingValueLong.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueLongField.BYTE_LENGTH;
        if (!cancellation.parse(data, cursor)) {
            return false;
        }
        cursor += CancellationField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = tradingDate.encode(data, cursor);
        cursor = bidClosingDate.encode(data, cursor);
        cursor = accumulatedTradingVolumeLong.encode(data, cursor);
        cursor = accumulatedTradingValueLong.encode(data, cursor);
        cursor = cancellation.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "IsinCode" -> Optional.of(isinCode);
            case "TradingDate" -> Optional.of(tradingDate);
            case "BidClosingDate" -> Optional.of(bidClosingDate);
            case "AccumulatedTradingVolumeLong" -> Optional.of(accumulatedTradingVolumeLong);
            case "AccumulatedTradingValueLong" -> Optional.of(accumulatedTradingValueLong);
            case "Cancellation" -> Optional.of(cancellation);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof KtbConfirmedInfoForWitMessage message)) {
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
        if (!(other instanceof KtbConfirmedInfoForWitMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
