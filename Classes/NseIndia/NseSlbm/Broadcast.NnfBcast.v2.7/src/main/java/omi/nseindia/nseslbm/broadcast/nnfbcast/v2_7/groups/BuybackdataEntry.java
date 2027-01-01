package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.CdayCumVolField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.CdayHighPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.CdayLowPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.CdayWtAvgField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.EndDateField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.PdayCumVolField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.PdayHighPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.PdayLowPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.PdayWtAvgField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.SeriesField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.StartDateField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.SymbolField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.TokenField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Field;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.GroupEntry;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.PrintOptions;

/**
 * One entry of the Buybackdata repeating group.
 *
 * <p>BUYBACKDATA</p>
 */
public final class BuybackdataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "Buybackdata";

    /**
     * Token of the security being updated, unique to a symbol and series
     */
    private final TokenField token = new TokenField();

    /**
     * Symbol of a security
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Series of a security
     */
    private final SeriesField series = new SeriesField();

    /**
     * Previous day cumulative volume
     */
    private final PdayCumVolField pdayCumVol = new PdayCumVolField();

    /**
     * Previous day's high price
     */
    private final PdayHighPriceField pdayHighPrice = new PdayHighPriceField();

    /**
     * Previous day's low price
     */
    private final PdayLowPriceField pdayLowPrice = new PdayLowPriceField();

    /**
     * Previous day's weighted average price
     */
    private final PdayWtAvgField pdayWtAvg = new PdayWtAvgField();

    /**
     * Current day's cumulative volume
     */
    private final CdayCumVolField cdayCumVol = new CdayCumVolField();

    /**
     * Current day's high price
     */
    private final CdayHighPriceField cdayHighPrice = new CdayHighPriceField();

    /**
     * Current day's low price
     */
    private final CdayLowPriceField cdayLowPrice = new CdayLowPriceField();

    /**
     * Current day's weighted average price
     */
    private final CdayWtAvgField cdayWtAvg = new CdayWtAvgField();

    /**
     * Start date of the buy back period
     */
    private final StartDateField startDate = new StartDateField();

    /**
     * End date of the buy back period
     */
    private final EndDateField endDate = new EndDateField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, symbol, series, pdayCumVol, pdayHighPrice, pdayLowPrice, pdayWtAvg, cdayCumVol, cdayHighPrice, cdayLowPrice, cdayWtAvg, startDate, endDate);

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
     * Symbol of a security
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Series of a security
     *
     * @return the Series field
     */
    public SeriesField series() {
        return series;
    }

    /**
     * Previous day cumulative volume
     *
     * @return the PdayCumVol field
     */
    public PdayCumVolField pdayCumVol() {
        return pdayCumVol;
    }

    /**
     * Previous day's high price
     *
     * @return the PdayHighPrice field
     */
    public PdayHighPriceField pdayHighPrice() {
        return pdayHighPrice;
    }

    /**
     * Previous day's low price
     *
     * @return the PdayLowPrice field
     */
    public PdayLowPriceField pdayLowPrice() {
        return pdayLowPrice;
    }

    /**
     * Previous day's weighted average price
     *
     * @return the PdayWtAvg field
     */
    public PdayWtAvgField pdayWtAvg() {
        return pdayWtAvg;
    }

    /**
     * Current day's cumulative volume
     *
     * @return the CdayCumVol field
     */
    public CdayCumVolField cdayCumVol() {
        return cdayCumVol;
    }

    /**
     * Current day's high price
     *
     * @return the CdayHighPrice field
     */
    public CdayHighPriceField cdayHighPrice() {
        return cdayHighPrice;
    }

    /**
     * Current day's low price
     *
     * @return the CdayLowPrice field
     */
    public CdayLowPriceField cdayLowPrice() {
        return cdayLowPrice;
    }

    /**
     * Current day's weighted average price
     *
     * @return the CdayWtAvg field
     */
    public CdayWtAvgField cdayWtAvg() {
        return cdayWtAvg;
    }

    /**
     * Start date of the buy back period
     *
     * @return the StartDate field
     */
    public StartDateField startDate() {
        return startDate;
    }

    /**
     * End date of the buy back period
     *
     * @return the EndDate field
     */
    public EndDateField endDate() {
        return endDate;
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!pdayCumVol.parse(data, cursor)) {
            return false;
        }
        cursor += PdayCumVolField.BYTE_LENGTH;
        if (!pdayHighPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PdayHighPriceField.BYTE_LENGTH;
        if (!pdayLowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PdayLowPriceField.BYTE_LENGTH;
        if (!pdayWtAvg.parse(data, cursor)) {
            return false;
        }
        cursor += PdayWtAvgField.BYTE_LENGTH;
        if (!cdayCumVol.parse(data, cursor)) {
            return false;
        }
        cursor += CdayCumVolField.BYTE_LENGTH;
        if (!cdayHighPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CdayHighPriceField.BYTE_LENGTH;
        if (!cdayLowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CdayLowPriceField.BYTE_LENGTH;
        if (!cdayWtAvg.parse(data, cursor)) {
            return false;
        }
        cursor += CdayWtAvgField.BYTE_LENGTH;
        if (!startDate.parse(data, cursor)) {
            return false;
        }
        cursor += StartDateField.BYTE_LENGTH;
        return endDate.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = pdayCumVol.encode(data, cursor);
        cursor = pdayHighPrice.encode(data, cursor);
        cursor = pdayLowPrice.encode(data, cursor);
        cursor = pdayWtAvg.encode(data, cursor);
        cursor = cdayCumVol.encode(data, cursor);
        cursor = cdayHighPrice.encode(data, cursor);
        cursor = cdayLowPrice.encode(data, cursor);
        cursor = cdayWtAvg.encode(data, cursor);
        cursor = startDate.encode(data, cursor);
        cursor = endDate.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "Series" -> Optional.of(series);
            case "PdayCumVol" -> Optional.of(pdayCumVol);
            case "PdayHighPrice" -> Optional.of(pdayHighPrice);
            case "PdayLowPrice" -> Optional.of(pdayLowPrice);
            case "PdayWtAvg" -> Optional.of(pdayWtAvg);
            case "CdayCumVol" -> Optional.of(cdayCumVol);
            case "CdayHighPrice" -> Optional.of(cdayHighPrice);
            case "CdayLowPrice" -> Optional.of(cdayLowPrice);
            case "CdayWtAvg" -> Optional.of(cdayWtAvg);
            case "StartDate" -> Optional.of(startDate);
            case "EndDate" -> Optional.of(endDate);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof BuybackdataEntry message)) {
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
        if (!(other instanceof BuybackdataEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
