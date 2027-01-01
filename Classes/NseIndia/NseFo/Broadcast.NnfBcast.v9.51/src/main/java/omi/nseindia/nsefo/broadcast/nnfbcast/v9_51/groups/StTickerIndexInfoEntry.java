package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.DayHiOiShortField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.DayLoOiShortField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.FillPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.FillVolumeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.MarketTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.OpenInterestShortField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TokenField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.GroupEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.PrintOptions;

/**
 * One entry of the StTickerIndexInfo repeating group.
 *
 * <p>ST_TICKER_INDEX_INFO</p>
 */
public final class StTickerIndexInfoEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "StTickerIndexInfo";

    /**
     * Token number of the security
     */
    private final TokenField token = new TokenField();

    /**
     * Market the contract trades in
     */
    private final MarketTypeField marketType = new MarketTypeField();

    /**
     * Price the trade occurred at
     */
    private final FillPriceField fillPrice = new FillPriceField();

    /**
     * Quantity traded
     */
    private final FillVolumeField fillVolume = new FillVolumeField();

    /**
     * Open interest
     */
    private final OpenInterestShortField openInterestShort = new OpenInterestShortField();

    /**
     * Highest open interest of the day
     */
    private final DayHiOiShortField dayHiOiShort = new DayHiOiShortField();

    /**
     * Lowest open interest of the day
     */
    private final DayLoOiShortField dayLoOiShort = new DayLoOiShortField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, marketType, fillPrice, fillVolume, openInterestShort, dayHiOiShort, dayLoOiShort);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Market the contract trades in
     *
     * @return the MarketType field
     */
    public MarketTypeField marketType() {
        return marketType;
    }

    /**
     * Price the trade occurred at
     *
     * @return the FillPrice field
     */
    public FillPriceField fillPrice() {
        return fillPrice;
    }

    /**
     * Quantity traded
     *
     * @return the FillVolume field
     */
    public FillVolumeField fillVolume() {
        return fillVolume;
    }

    /**
     * Open interest
     *
     * @return the OpenInterestShort field
     */
    public OpenInterestShortField openInterestShort() {
        return openInterestShort;
    }

    /**
     * Highest open interest of the day
     *
     * @return the DayHiOiShort field
     */
    public DayHiOiShortField dayHiOiShort() {
        return dayHiOiShort;
    }

    /**
     * Lowest open interest of the day
     *
     * @return the DayLoOiShort field
     */
    public DayLoOiShortField dayLoOiShort() {
        return dayLoOiShort;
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
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!marketType.parse(data, cursor)) {
            return false;
        }
        cursor += MarketTypeField.BYTE_LENGTH;
        if (!fillPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FillPriceField.BYTE_LENGTH;
        if (!fillVolume.parse(data, cursor)) {
            return false;
        }
        cursor += FillVolumeField.BYTE_LENGTH;
        if (!openInterestShort.parse(data, cursor)) {
            return false;
        }
        cursor += OpenInterestShortField.BYTE_LENGTH;
        if (!dayHiOiShort.parse(data, cursor)) {
            return false;
        }
        cursor += DayHiOiShortField.BYTE_LENGTH;
        return dayLoOiShort.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = marketType.encode(data, cursor);
        cursor = fillPrice.encode(data, cursor);
        cursor = fillVolume.encode(data, cursor);
        cursor = openInterestShort.encode(data, cursor);
        cursor = dayHiOiShort.encode(data, cursor);
        cursor = dayLoOiShort.encode(data, cursor);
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
            case "Token" -> Optional.of(token);
            case "MarketType" -> Optional.of(marketType);
            case "FillPrice" -> Optional.of(fillPrice);
            case "FillVolume" -> Optional.of(fillVolume);
            case "OpenInterestShort" -> Optional.of(openInterestShort);
            case "DayHiOiShort" -> Optional.of(dayHiOiShort);
            case "DayLoOiShort" -> Optional.of(dayLoOiShort);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof StTickerIndexInfoEntry message)) {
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
        if (!(other instanceof StTickerIndexInfoEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
