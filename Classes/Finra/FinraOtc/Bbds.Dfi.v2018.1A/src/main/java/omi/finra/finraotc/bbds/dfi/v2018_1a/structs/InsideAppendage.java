package omi.finra.finraotc.bbds.dfi.v2018_1a.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideAskPriceDenominatorField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideAskPriceField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideAskSizeField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideBidPriceDenominatorField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideBidPriceField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideBidSizeField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.fields.InsideQuoteConditionField;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.Field;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.GroupEntry;
import omi.finra.finraotc.bbds.dfi.v2018_1a.types.PrintOptions;

/**
 * The InsideAppendage record a message holds.
 *
 * <p>Inside Appendage</p>
 */
public final class InsideAppendage implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "InsideAppendage";

    /**
     * This Function field denotes if the original trade report is being cancelled or was reported in error
     */
    private final InsideQuoteConditionField insideQuoteCondition = new InsideQuoteConditionField();

    /**
     * The Inside Bid Price Denominator field denotes the whole dollar and decimal digit composition of the Inside Bid Price field
     */
    private final InsideBidPriceDenominatorField insideBidPriceDenominator = new InsideBidPriceDenominatorField();

    /**
     * The Inside Bid Price indicates the best (highest) bid price available in the OTCBB system for the issue
     */
    private final InsideBidPriceField insideBidPrice = new InsideBidPriceField();

    /**
     * This Inside Bid Size field indicates the largest size (in round lots) quoted by an OTCBB market participant at the Inside Price in the issue.
     */
    private final InsideBidSizeField insideBidSize = new InsideBidSizeField();

    /**
     * The Inside Ask Price Denominator field denotes the whole dollar and decimal digit composition of the Inside Ask Price field
     */
    private final InsideAskPriceDenominatorField insideAskPriceDenominator = new InsideAskPriceDenominatorField();

    /**
     * The Inside Ask Price indicates the best ask price available in the OTCBB system for the issue
     */
    private final InsideAskPriceField insideAskPrice = new InsideAskPriceField();

    /**
     * This Inside Ask Size field indicates the largest size (in round lots) quoted by an OTCBB market participant at the Inside Price in the issue.
     */
    private final InsideAskSizeField insideAskSize = new InsideAskSizeField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(insideQuoteCondition, insideBidPriceDenominator, insideBidPrice, insideBidSize, insideAskPriceDenominator, insideAskPrice, insideAskSize);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This Function field denotes if the original trade report is being cancelled or was reported in error
     *
     * @return the InsideQuoteCondition field
     */
    public InsideQuoteConditionField insideQuoteCondition() {
        return insideQuoteCondition;
    }

    /**
     * The Inside Bid Price Denominator field denotes the whole dollar and decimal digit composition of the Inside Bid Price field
     *
     * @return the InsideBidPriceDenominator field
     */
    public InsideBidPriceDenominatorField insideBidPriceDenominator() {
        return insideBidPriceDenominator;
    }

    /**
     * The Inside Bid Price indicates the best (highest) bid price available in the OTCBB system for the issue
     *
     * @return the InsideBidPrice field
     */
    public InsideBidPriceField insideBidPrice() {
        return insideBidPrice;
    }

    /**
     * This Inside Bid Size field indicates the largest size (in round lots) quoted by an OTCBB market participant at the Inside Price in the issue.
     *
     * @return the InsideBidSize field
     */
    public InsideBidSizeField insideBidSize() {
        return insideBidSize;
    }

    /**
     * The Inside Ask Price Denominator field denotes the whole dollar and decimal digit composition of the Inside Ask Price field
     *
     * @return the InsideAskPriceDenominator field
     */
    public InsideAskPriceDenominatorField insideAskPriceDenominator() {
        return insideAskPriceDenominator;
    }

    /**
     * The Inside Ask Price indicates the best ask price available in the OTCBB system for the issue
     *
     * @return the InsideAskPrice field
     */
    public InsideAskPriceField insideAskPrice() {
        return insideAskPrice;
    }

    /**
     * This Inside Ask Size field indicates the largest size (in round lots) quoted by an OTCBB market participant at the Inside Price in the issue.
     *
     * @return the InsideAskSize field
     */
    public InsideAskSizeField insideAskSize() {
        return insideAskSize;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!insideQuoteCondition.parse(data, cursor)) {
            return false;
        }
        cursor += InsideQuoteConditionField.BYTE_LENGTH;
        if (!insideBidPriceDenominator.parse(data, cursor)) {
            return false;
        }
        cursor += InsideBidPriceDenominatorField.BYTE_LENGTH;
        if (!insideBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += InsideBidPriceField.BYTE_LENGTH;
        if (!insideBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += InsideBidSizeField.BYTE_LENGTH;
        if (!insideAskPriceDenominator.parse(data, cursor)) {
            return false;
        }
        cursor += InsideAskPriceDenominatorField.BYTE_LENGTH;
        if (!insideAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += InsideAskPriceField.BYTE_LENGTH;
        return insideAskSize.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = insideQuoteCondition.encode(data, cursor);
        cursor = insideBidPriceDenominator.encode(data, cursor);
        cursor = insideBidPrice.encode(data, cursor);
        cursor = insideBidSize.encode(data, cursor);
        cursor = insideAskPriceDenominator.encode(data, cursor);
        cursor = insideAskPrice.encode(data, cursor);
        cursor = insideAskSize.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "InsideQuoteCondition" -> Optional.of(insideQuoteCondition);
            case "InsideBidPriceDenominator" -> Optional.of(insideBidPriceDenominator);
            case "InsideBidPrice" -> Optional.of(insideBidPrice);
            case "InsideBidSize" -> Optional.of(insideBidSize);
            case "InsideAskPriceDenominator" -> Optional.of(insideAskPriceDenominator);
            case "InsideAskPrice" -> Optional.of(insideAskPrice);
            case "InsideAskSize" -> Optional.of(insideAskSize);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof InsideAppendage message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof InsideAppendage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
