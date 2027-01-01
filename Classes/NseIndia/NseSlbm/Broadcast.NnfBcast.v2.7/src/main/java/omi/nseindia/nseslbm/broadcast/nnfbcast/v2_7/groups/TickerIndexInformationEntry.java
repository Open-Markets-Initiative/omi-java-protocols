package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.FillPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.FillVolumeField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.MarketIndexValueField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.MarketTypeField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.TokenField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Field;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.GroupEntry;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.PrintOptions;

/**
 * One entry of the TickerIndexInformation repeating group.
 *
 * <p>TICKER INDEX INFORMATION</p>
 */
public final class TickerIndexInformationEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "TickerIndexInformation";

    /**
     * Token of the security being updated, unique to a symbol and series
     */
    private final TokenField token = new TokenField();

    /**
     * Type of market
     */
    private final MarketTypeField marketType = new MarketTypeField();

    /**
     * Price at which the order traded
     */
    private final FillPriceField fillPrice = new FillPriceField();

    /**
     * Quantity of the security traded
     */
    private final FillVolumeField fillVolume = new FillVolumeField();

    /**
     * Value of the market index
     */
    private final MarketIndexValueField marketIndexValue = new MarketIndexValueField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, marketType, fillPrice, fillVolume, marketIndexValue);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token of the security being updated, unique to a symbol and series
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Type of market
     *
     * @return the MarketType field
     */
    public MarketTypeField marketType() {
        return marketType;
    }

    /**
     * Price at which the order traded
     *
     * @return the FillPrice field
     */
    public FillPriceField fillPrice() {
        return fillPrice;
    }

    /**
     * Quantity of the security traded
     *
     * @return the FillVolume field
     */
    public FillVolumeField fillVolume() {
        return fillVolume;
    }

    /**
     * Value of the market index
     *
     * @return the MarketIndexValue field
     */
    public MarketIndexValueField marketIndexValue() {
        return marketIndexValue;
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
        return marketIndexValue.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = marketType.encode(data, cursor);
        cursor = fillPrice.encode(data, cursor);
        cursor = fillVolume.encode(data, cursor);
        cursor = marketIndexValue.encode(data, cursor);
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
            case "MarketIndexValue" -> Optional.of(marketIndexValue);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof TickerIndexInformationEntry message)) {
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
        if (!(other instanceof TickerIndexInformationEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
