package omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.AverageTradePriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.BbTotalBuyFlagField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.BbTotalSellFlagField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.BookTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.ClosingPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.HighPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.ImbalanceQtyAtIopField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastTradeQuantityField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastTradeTimeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastTradedPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LowPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.NetChangeIndicatorField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.NetPriceChangeFromClosingPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.OpenPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.StIndicatorField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TokenField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TotalBuyQuantityLongField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TotalSellQuantityLongField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TradingStatusField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.VolumeTradedTodayLongField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.EnhncdMbpInformationEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.EnhncdMbpInformationList;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.GroupEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.PrintOptions;

/**
 * One entry of the EnhncdInteractiveOnlyMbpData repeating group.
 *
 * <p>ENHNCD_INTERACTIVE_ONLY_MBP_DATA</p>
 */
public final class EnhncdInteractiveOnlyMbpDataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 258;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "EnhncdInteractiveOnlyMbpData";

    /**
     * The number of entries that EnhncdMbpInformation carries on the wire.
     */
    public static final int ENHNCD_MBP_INFORMATION_COUNT = 10;

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 21, 1, 38, 14 };

    /**
     * Token number of the security
     */
    private final TokenField token = new TokenField();

    /**
     * Book the orders belong to
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Trading status of the contract
     */
    private final TradingStatusField tradingStatus = new TradingStatusField();

    /**
     * Quantity traded today
     */
    private final VolumeTradedTodayLongField volumeTradedTodayLong = new VolumeTradedTodayLongField();

    /**
     * Price of the last trade
     */
    private final LastTradedPriceField lastTradedPrice = new LastTradedPriceField();

    /**
     * Direction of the net price change
     */
    private final NetChangeIndicatorField netChangeIndicator = new NetChangeIndicatorField();

    /**
     * Net price change from the closing price
     */
    private final NetPriceChangeFromClosingPriceField netPriceChangeFromClosingPrice = new NetPriceChangeFromClosingPriceField();

    /**
     * Quantity of the last trade
     */
    private final LastTradeQuantityField lastTradeQuantity = new LastTradeQuantityField();

    /**
     * Time of the last trade
     */
    private final LastTradeTimeField lastTradeTime = new LastTradeTimeField();

    /**
     * Average trade price
     */
    private final AverageTradePriceField averageTradePrice = new AverageTradePriceField();

    /**
     * Imbalance quantity at the indicative open price
     */
    private final ImbalanceQtyAtIopField imbalanceQtyAtIop = new ImbalanceQtyAtIopField();

    /**
     * Buy side best price flag
     */
    private final BbTotalBuyFlagField bbTotalBuyFlag = new BbTotalBuyFlagField();

    /**
     * Sell side best price flag
     */
    private final BbTotalSellFlagField bbTotalSellFlag = new BbTotalSellFlagField();

    /**
     * Total quantity on the buy side
     */
    private final TotalBuyQuantityLongField totalBuyQuantityLong = new TotalBuyQuantityLongField();

    /**
     * Total quantity on the sell side
     */
    private final TotalSellQuantityLongField totalSellQuantityLong = new TotalSellQuantityLongField();

    /**
     * Side and last trade direction indicators
     */
    private final StIndicatorField stIndicator = new StIndicatorField();

    /**
     * Closing price
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Opening price
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Highest price
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest price
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * ENHNCD_MBP_INFORMATION
     */
    private final EnhncdMbpInformationList enhncdMbpInformation = new EnhncdMbpInformationList(ENHNCD_MBP_INFORMATION_COUNT);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, bookType, tradingStatus, volumeTradedTodayLong, lastTradedPrice, netChangeIndicator, netPriceChangeFromClosingPrice, lastTradeQuantity, lastTradeTime, averageTradePrice, imbalanceQtyAtIop, bbTotalBuyFlag, bbTotalSellFlag, totalBuyQuantityLong, totalSellQuantityLong, stIndicator, closingPrice, openPrice, highPrice, lowPrice);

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
     * Book the orders belong to
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Trading status of the contract
     *
     * @return the TradingStatus field
     */
    public TradingStatusField tradingStatus() {
        return tradingStatus;
    }

    /**
     * Quantity traded today
     *
     * @return the VolumeTradedTodayLong field
     */
    public VolumeTradedTodayLongField volumeTradedTodayLong() {
        return volumeTradedTodayLong;
    }

    /**
     * Price of the last trade
     *
     * @return the LastTradedPrice field
     */
    public LastTradedPriceField lastTradedPrice() {
        return lastTradedPrice;
    }

    /**
     * Direction of the net price change
     *
     * @return the NetChangeIndicator field
     */
    public NetChangeIndicatorField netChangeIndicator() {
        return netChangeIndicator;
    }

    /**
     * Net price change from the closing price
     *
     * @return the NetPriceChangeFromClosingPrice field
     */
    public NetPriceChangeFromClosingPriceField netPriceChangeFromClosingPrice() {
        return netPriceChangeFromClosingPrice;
    }

    /**
     * Quantity of the last trade
     *
     * @return the LastTradeQuantity field
     */
    public LastTradeQuantityField lastTradeQuantity() {
        return lastTradeQuantity;
    }

    /**
     * Time of the last trade
     *
     * @return the LastTradeTime field
     */
    public LastTradeTimeField lastTradeTime() {
        return lastTradeTime;
    }

    /**
     * Average trade price
     *
     * @return the AverageTradePrice field
     */
    public AverageTradePriceField averageTradePrice() {
        return averageTradePrice;
    }

    /**
     * Imbalance quantity at the indicative open price
     *
     * @return the ImbalanceQtyAtIop field
     */
    public ImbalanceQtyAtIopField imbalanceQtyAtIop() {
        return imbalanceQtyAtIop;
    }

    /**
     * Buy side best price flag
     *
     * @return the BbTotalBuyFlag field
     */
    public BbTotalBuyFlagField bbTotalBuyFlag() {
        return bbTotalBuyFlag;
    }

    /**
     * Sell side best price flag
     *
     * @return the BbTotalSellFlag field
     */
    public BbTotalSellFlagField bbTotalSellFlag() {
        return bbTotalSellFlag;
    }

    /**
     * Total quantity on the buy side
     *
     * @return the TotalBuyQuantityLong field
     */
    public TotalBuyQuantityLongField totalBuyQuantityLong() {
        return totalBuyQuantityLong;
    }

    /**
     * Total quantity on the sell side
     *
     * @return the TotalSellQuantityLong field
     */
    public TotalSellQuantityLongField totalSellQuantityLong() {
        return totalSellQuantityLong;
    }

    /**
     * Side and last trade direction indicators
     *
     * @return the StIndicator field
     */
    public StIndicatorField stIndicator() {
        return stIndicator;
    }

    /**
     * Closing price
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Opening price
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Highest price
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest price
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * ENHNCD_MBP_INFORMATION
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the EnhncdMbpInformation entries
     */
    public EnhncdMbpInformationList enhncdMbpInformation() {
        return enhncdMbpInformation;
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
        return PADDING.clone();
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
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!tradingStatus.parse(data, cursor)) {
            return false;
        }
        cursor += TradingStatusField.BYTE_LENGTH;
        if (!volumeTradedTodayLong.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeTradedTodayLongField.BYTE_LENGTH;
        if (!lastTradedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradedPriceField.BYTE_LENGTH;
        if (!netChangeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += NetChangeIndicatorField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!netPriceChangeFromClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NetPriceChangeFromClosingPriceField.BYTE_LENGTH;
        if (!lastTradeQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradeQuantityField.BYTE_LENGTH;
        if (!lastTradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradeTimeField.BYTE_LENGTH;
        if (!averageTradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += AverageTradePriceField.BYTE_LENGTH;
        cursor += 14; // padding
        if (!imbalanceQtyAtIop.parse(data, cursor)) {
            return false;
        }
        cursor += ImbalanceQtyAtIopField.BYTE_LENGTH;
        if (!enhncdMbpInformation.parse(data, cursor, end - 38, ENHNCD_MBP_INFORMATION_COUNT)) {
            return false;
        }
        cursor += enhncdMbpInformation.byteLength();
        if (!bbTotalBuyFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BbTotalBuyFlagField.BYTE_LENGTH;
        if (!bbTotalSellFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BbTotalSellFlagField.BYTE_LENGTH;
        if (!totalBuyQuantityLong.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyQuantityLongField.BYTE_LENGTH;
        if (!totalSellQuantityLong.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellQuantityLongField.BYTE_LENGTH;
        if (!stIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StIndicatorField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!openPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        return lowPrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = tradingStatus.encode(data, cursor);
        cursor = volumeTradedTodayLong.encode(data, cursor);
        cursor = lastTradedPrice.encode(data, cursor);
        cursor = netChangeIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 22) {
            System.arraycopy(buffer, 21, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = netPriceChangeFromClosingPrice.encode(data, cursor);
        cursor = lastTradeQuantity.encode(data, cursor);
        cursor = lastTradeTime.encode(data, cursor);
        cursor = averageTradePrice.encode(data, cursor);
        if (buffer != null && buffer.length >= 52) {
            System.arraycopy(buffer, 38, data, cursor, 14); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 14, (byte) 0); // padding
        }
        cursor += 14;
        cursor = imbalanceQtyAtIop.encode(data, cursor);
        cursor = enhncdMbpInformation.encode(data, cursor);
        cursor = bbTotalBuyFlag.encode(data, cursor);
        cursor = bbTotalSellFlag.encode(data, cursor);
        cursor = totalBuyQuantityLong.encode(data, cursor);
        cursor = totalSellQuantityLong.encode(data, cursor);
        cursor = stIndicator.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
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
        enhncdMbpInformation.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return enhncdMbpInformation.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!enhncdMbpInformation.isValid()) {
            return false;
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
        if (!token.isDecoded()) {
            return Optional.of(token);
        }
        if (!bookType.isDecoded()) {
            return Optional.of(bookType);
        }
        if (!tradingStatus.isDecoded()) {
            return Optional.of(tradingStatus);
        }
        if (!volumeTradedTodayLong.isDecoded()) {
            return Optional.of(volumeTradedTodayLong);
        }
        if (!lastTradedPrice.isDecoded()) {
            return Optional.of(lastTradedPrice);
        }
        if (!netChangeIndicator.isDecoded()) {
            return Optional.of(netChangeIndicator);
        }
        if (!netPriceChangeFromClosingPrice.isDecoded()) {
            return Optional.of(netPriceChangeFromClosingPrice);
        }
        if (!lastTradeQuantity.isDecoded()) {
            return Optional.of(lastTradeQuantity);
        }
        if (!lastTradeTime.isDecoded()) {
            return Optional.of(lastTradeTime);
        }
        if (!averageTradePrice.isDecoded()) {
            return Optional.of(averageTradePrice);
        }
        if (!imbalanceQtyAtIop.isDecoded()) {
            return Optional.of(imbalanceQtyAtIop);
        }
        if (!enhncdMbpInformation.isDecoded()) {
            return enhncdMbpInformation.failedEntry().flatMap(EnhncdMbpInformationEntry::failedAt);
        }
        if (!bbTotalBuyFlag.isDecoded()) {
            return Optional.of(bbTotalBuyFlag);
        }
        if (!bbTotalSellFlag.isDecoded()) {
            return Optional.of(bbTotalSellFlag);
        }
        if (!totalBuyQuantityLong.isDecoded()) {
            return Optional.of(totalBuyQuantityLong);
        }
        if (!totalSellQuantityLong.isDecoded()) {
            return Optional.of(totalSellQuantityLong);
        }
        if (!stIndicator.isDecoded()) {
            return Optional.of(stIndicator);
        }
        if (!closingPrice.isDecoded()) {
            return Optional.of(closingPrice);
        }
        if (!openPrice.isDecoded()) {
            return Optional.of(openPrice);
        }
        if (!highPrice.isDecoded()) {
            return Optional.of(highPrice);
        }
        if (!lowPrice.isDecoded()) {
            return Optional.of(lowPrice);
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
            case "BookType" -> Optional.of(bookType);
            case "TradingStatus" -> Optional.of(tradingStatus);
            case "VolumeTradedTodayLong" -> Optional.of(volumeTradedTodayLong);
            case "LastTradedPrice" -> Optional.of(lastTradedPrice);
            case "NetChangeIndicator" -> Optional.of(netChangeIndicator);
            case "NetPriceChangeFromClosingPrice" -> Optional.of(netPriceChangeFromClosingPrice);
            case "LastTradeQuantity" -> Optional.of(lastTradeQuantity);
            case "LastTradeTime" -> Optional.of(lastTradeTime);
            case "AverageTradePrice" -> Optional.of(averageTradePrice);
            case "ImbalanceQtyAtIop" -> Optional.of(imbalanceQtyAtIop);
            case "BbTotalBuyFlag" -> Optional.of(bbTotalBuyFlag);
            case "BbTotalSellFlag" -> Optional.of(bbTotalSellFlag);
            case "TotalBuyQuantityLong" -> Optional.of(totalBuyQuantityLong);
            case "TotalSellQuantityLong" -> Optional.of(totalSellQuantityLong);
            case "StIndicator" -> Optional.of(stIndicator);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "OpenPrice" -> Optional.of(openPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof EnhncdInteractiveOnlyMbpDataEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(enhncdMbpInformation.diffFields(message.enhncdMbpInformation));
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
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            enhncdMbpInformation.toFormattedString(builder, options);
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
        enhncdMbpInformation.toFormattedString(builder, nested);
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
        if (!(other instanceof EnhncdInteractiveOnlyMbpDataEntry message)) {
            return false;
        }
        return fields.equals(message.fields) && enhncdMbpInformation.equals(message.enhncdMbpInformation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, enhncdMbpInformation);
    }
}
