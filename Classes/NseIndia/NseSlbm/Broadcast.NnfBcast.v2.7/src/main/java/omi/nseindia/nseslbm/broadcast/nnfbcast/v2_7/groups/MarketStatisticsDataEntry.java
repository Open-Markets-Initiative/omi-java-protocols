package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.ClosingPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.CorporateActionIndicatorField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.HighPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.LIfeTimeLowField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.LifeTimeHighField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.LowPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.MarketTypeField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.OpenPriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.PreviousClosePriceField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.ReverseLegSettlDateField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.TotalQuantityTradedField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.fields.TotalValueTradedField;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.structs.SecInfo;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Field;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.GroupEntry;
import omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.PrintOptions;

/**
 * One entry of the MarketStatisticsData repeating group.
 *
 * <p>MARKET STATISTICS DATA</p>
 */
public final class MarketStatisticsDataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketStatisticsData";

    /**
     * Reverse leg settlement date of the contract
     */
    private final ReverseLegSettlDateField reverseLegSettlDate = new ReverseLegSettlDateField();

    /**
     * Type of market
     */
    private final MarketTypeField marketType = new MarketTypeField();

    /**
     * Open price of the security
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Highest trade price
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest trade price
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Closing price of the security
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Total quantity of the security traded today
     */
    private final TotalQuantityTradedField totalQuantityTraded = new TotalQuantityTradedField();

    /**
     * Total value of the securities traded
     */
    private final TotalValueTradedField totalValueTraded = new TotalValueTradedField();

    /**
     * Previous day's closing price of the security
     */
    private final PreviousClosePriceField previousClosePrice = new PreviousClosePriceField();

    /**
     * Highest trade price in the security
     */
    private final LifeTimeHighField lifeTimeHigh = new LifeTimeHighField();

    /**
     * Lowest trade price in the security
     */
    private final LIfeTimeLowField lIfeTimeLow = new LIfeTimeLowField();

    /**
     * Corporate action
     */
    private final CorporateActionIndicatorField corporateActionIndicator = new CorporateActionIndicatorField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(secInfo.fields(), List.<Field>of(reverseLegSettlDate), List.<Field>of(marketType), List.<Field>of(openPrice), List.<Field>of(highPrice), List.<Field>of(lowPrice), List.<Field>of(closingPrice), List.<Field>of(totalQuantityTraded), List.<Field>of(totalValueTraded), List.<Field>of(previousClosePrice), List.<Field>of(lifeTimeHigh), List.<Field>of(lIfeTimeLow), List.<Field>of(corporateActionIndicator)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reverse leg settlement date of the contract
     *
     * @return the ReverseLegSettlDate field
     */
    public ReverseLegSettlDateField reverseLegSettlDate() {
        return reverseLegSettlDate;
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
     * Open price of the security
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Highest trade price
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest trade price
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Closing price of the security
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Total quantity of the security traded today
     *
     * @return the TotalQuantityTraded field
     */
    public TotalQuantityTradedField totalQuantityTraded() {
        return totalQuantityTraded;
    }

    /**
     * Total value of the securities traded
     *
     * @return the TotalValueTraded field
     */
    public TotalValueTradedField totalValueTraded() {
        return totalValueTraded;
    }

    /**
     * Previous day's closing price of the security
     *
     * @return the PreviousClosePrice field
     */
    public PreviousClosePriceField previousClosePrice() {
        return previousClosePrice;
    }

    /**
     * Highest trade price in the security
     *
     * @return the LifeTimeHigh field
     */
    public LifeTimeHighField lifeTimeHigh() {
        return lifeTimeHigh;
    }

    /**
     * Lowest trade price in the security
     *
     * @return the LIfeTimeLow field
     */
    public LIfeTimeLowField lIfeTimeLow() {
        return lIfeTimeLow;
    }

    /**
     * Corporate action
     *
     * @return the CorporateActionIndicator field
     */
    public CorporateActionIndicatorField corporateActionIndicator() {
        return corporateActionIndicator;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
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
        if (!secInfo.parseFrom(data, cursor, end - 50)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!reverseLegSettlDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReverseLegSettlDateField.BYTE_LENGTH;
        if (!marketType.parse(data, cursor)) {
            return false;
        }
        cursor += MarketTypeField.BYTE_LENGTH;
        if (!openPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!totalQuantityTraded.parse(data, cursor)) {
            return false;
        }
        cursor += TotalQuantityTradedField.BYTE_LENGTH;
        if (!totalValueTraded.parse(data, cursor)) {
            return false;
        }
        cursor += TotalValueTradedField.BYTE_LENGTH;
        if (!previousClosePrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousClosePriceField.BYTE_LENGTH;
        if (!lifeTimeHigh.parse(data, cursor)) {
            return false;
        }
        cursor += LifeTimeHighField.BYTE_LENGTH;
        if (!lIfeTimeLow.parse(data, cursor)) {
            return false;
        }
        cursor += LIfeTimeLowField.BYTE_LENGTH;
        return corporateActionIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = secInfo.encode(data, cursor);
        cursor = reverseLegSettlDate.encode(data, cursor);
        cursor = marketType.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = totalQuantityTraded.encode(data, cursor);
        cursor = totalValueTraded.encode(data, cursor);
        cursor = previousClosePrice.encode(data, cursor);
        cursor = lifeTimeHigh.encode(data, cursor);
        cursor = lIfeTimeLow.encode(data, cursor);
        cursor = corporateActionIndicator.encode(data, cursor);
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
        secInfo.clear();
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
            case "ReverseLegSettlDate" -> Optional.of(reverseLegSettlDate);
            case "MarketType" -> Optional.of(marketType);
            case "OpenPrice" -> Optional.of(openPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "TotalQuantityTraded" -> Optional.of(totalQuantityTraded);
            case "TotalValueTraded" -> Optional.of(totalValueTraded);
            case "PreviousClosePrice" -> Optional.of(previousClosePrice);
            case "LifeTimeHigh" -> Optional.of(lifeTimeHigh);
            case "LIfeTimeLow" -> Optional.of(lIfeTimeLow);
            case "CorporateActionIndicator" -> Optional.of(corporateActionIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketStatisticsDataEntry message)) {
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
        if (!(other instanceof MarketStatisticsDataEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
