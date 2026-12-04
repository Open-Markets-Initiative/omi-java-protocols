package omi.finra.trace.btds144a.dfi.v2_1.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.finra.trace.btds144a.dfi.v2_1.fields.ChangeIndicatorField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.HighPriceField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.HighYieldDirectionField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.HighYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.LastSalePriceField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.LastSaleYieldDirectionField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.LastSaleYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.LowPriceField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.LowYieldDirectionField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.LowYieldField;
import omi.finra.trace.btds144a.dfi.v2_1.types.Field;
import omi.finra.trace.btds144a.dfi.v2_1.types.GroupEntry;
import omi.finra.trace.btds144a.dfi.v2_1.types.PrintOptions;

/**
 * The TradeSummaryInformation record a message holds.
 *
 * <p>Trade Summary Information</p>
 */
public final class TradeSummaryInformation implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 76;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "TradeSummaryInformation";

    /**
     * The current highest price for which the specified bond issue was traded for the current day
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Indicates the yield direction for the High Price Yield field
     */
    private final HighYieldDirectionField highYieldDirection = new HighYieldDirectionField();

    /**
     * The yield associated with the high price of the day
     */
    private final HighYieldField highYield = new HighYieldField();

    /**
     * The current low price for which the specified bond issue was traded for the day
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Indicates the yield direction for the Low Price field
     */
    private final LowYieldDirectionField lowYieldDirection = new LowYieldDirectionField();

    /**
     * The yield associated with the low price of the day
     */
    private final LowYieldField lowYield = new LowYieldField();

    /**
     * The last sale price reported for the specific bond for the day
     */
    private final LastSalePriceField lastSalePrice = new LastSalePriceField();

    /**
     * Indicates the yield direction for the Last Sale Yield field
     */
    private final LastSaleYieldDirectionField lastSaleYieldDirection = new LastSaleYieldDirectionField();

    /**
     * The yield associated with the last price of the day
     */
    private final LastSaleYieldField lastSaleYield = new LastSaleYieldField();

    /**
     * Describes the price change(s) that the transaction caused for the issue traded
     */
    private final ChangeIndicatorField changeIndicator = new ChangeIndicatorField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(highPrice, highYieldDirection, highYield, lowPrice, lowYieldDirection, lowYield, lastSalePrice, lastSaleYieldDirection, lastSaleYield, changeIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The current highest price for which the specified bond issue was traded for the current day
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Indicates the yield direction for the High Price Yield field
     *
     * @return the HighYieldDirection field
     */
    public HighYieldDirectionField highYieldDirection() {
        return highYieldDirection;
    }

    /**
     * The yield associated with the high price of the day
     *
     * @return the HighYield field
     */
    public HighYieldField highYield() {
        return highYield;
    }

    /**
     * The current low price for which the specified bond issue was traded for the day
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Indicates the yield direction for the Low Price field
     *
     * @return the LowYieldDirection field
     */
    public LowYieldDirectionField lowYieldDirection() {
        return lowYieldDirection;
    }

    /**
     * The yield associated with the low price of the day
     *
     * @return the LowYield field
     */
    public LowYieldField lowYield() {
        return lowYield;
    }

    /**
     * The last sale price reported for the specific bond for the day
     *
     * @return the LastSalePrice field
     */
    public LastSalePriceField lastSalePrice() {
        return lastSalePrice;
    }

    /**
     * Indicates the yield direction for the Last Sale Yield field
     *
     * @return the LastSaleYieldDirection field
     */
    public LastSaleYieldDirectionField lastSaleYieldDirection() {
        return lastSaleYieldDirection;
    }

    /**
     * The yield associated with the last price of the day
     *
     * @return the LastSaleYield field
     */
    public LastSaleYieldField lastSaleYield() {
        return lastSaleYield;
    }

    /**
     * Describes the price change(s) that the transaction caused for the issue traded
     *
     * @return the ChangeIndicator field
     */
    public ChangeIndicatorField changeIndicator() {
        return changeIndicator;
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
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!highYieldDirection.parse(data, cursor)) {
            return false;
        }
        cursor += HighYieldDirectionField.BYTE_LENGTH;
        if (!highYield.parse(data, cursor)) {
            return false;
        }
        cursor += HighYieldField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        if (!lowYieldDirection.parse(data, cursor)) {
            return false;
        }
        cursor += LowYieldDirectionField.BYTE_LENGTH;
        if (!lowYield.parse(data, cursor)) {
            return false;
        }
        cursor += LowYieldField.BYTE_LENGTH;
        if (!lastSalePrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastSalePriceField.BYTE_LENGTH;
        if (!lastSaleYieldDirection.parse(data, cursor)) {
            return false;
        }
        cursor += LastSaleYieldDirectionField.BYTE_LENGTH;
        if (!lastSaleYield.parse(data, cursor)) {
            return false;
        }
        cursor += LastSaleYieldField.BYTE_LENGTH;
        return changeIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = highPrice.encode(data, cursor);
        cursor = highYieldDirection.encode(data, cursor);
        cursor = highYield.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = lowYieldDirection.encode(data, cursor);
        cursor = lowYield.encode(data, cursor);
        cursor = lastSalePrice.encode(data, cursor);
        cursor = lastSaleYieldDirection.encode(data, cursor);
        cursor = lastSaleYield.encode(data, cursor);
        cursor = changeIndicator.encode(data, cursor);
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
            case "HighPrice" -> Optional.of(highPrice);
            case "HighYieldDirection" -> Optional.of(highYieldDirection);
            case "HighYield" -> Optional.of(highYield);
            case "LowPrice" -> Optional.of(lowPrice);
            case "LowYieldDirection" -> Optional.of(lowYieldDirection);
            case "LowYield" -> Optional.of(lowYield);
            case "LastSalePrice" -> Optional.of(lastSalePrice);
            case "LastSaleYieldDirection" -> Optional.of(lastSaleYieldDirection);
            case "LastSaleYield" -> Optional.of(lastSaleYield);
            case "ChangeIndicator" -> Optional.of(changeIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof TradeSummaryInformation message)) {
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
        if (!(other instanceof TradeSummaryInformation message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
