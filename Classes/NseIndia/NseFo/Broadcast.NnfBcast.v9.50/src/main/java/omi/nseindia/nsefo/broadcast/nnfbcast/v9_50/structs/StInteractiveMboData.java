package omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.AuctionNumberField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.AuctionPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.AuctionQuantityField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.AuctionStatusField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.AverageTradePriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.BookTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.InitiatorPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.InitiatorQuantityField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.InitiatorTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastTradeQuantityField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastTradeTimeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.LastTradedPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.NetChangeIndicatorField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.NetPriceChangeFromClosingPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TokenField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.TradingStatusField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.fields.VolumeTradedTodayShortField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.StMboInfoEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.groups.StMboInfoList;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.GroupEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_50.types.PrintOptions;

/**
 * The StInteractiveMboData record a message holds.
 *
 * <p>ST_INTERACTIVE_MBO_DATA</p>
 */
public final class StInteractiveMboData implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 235;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "StInteractiveMboData";

    /**
     * The number of entries that StMboInfo carries on the wire.
     */
    public static final int ST_MBO_INFO_COUNT = 10;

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
    private final VolumeTradedTodayShortField volumeTradedTodayShort = new VolumeTradedTodayShortField();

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
     * Auction number
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * Status of the auction
     */
    private final AuctionStatusField auctionStatus = new AuctionStatusField();

    /**
     * Type of the auction initiator
     */
    private final InitiatorTypeField initiatorType = new InitiatorTypeField();

    /**
     * Price offered by the initiator
     */
    private final InitiatorPriceField initiatorPrice = new InitiatorPriceField();

    /**
     * Quantity offered by the initiator
     */
    private final InitiatorQuantityField initiatorQuantity = new InitiatorQuantityField();

    /**
     * Price of the auction
     */
    private final AuctionPriceField auctionPrice = new AuctionPriceField();

    /**
     * Quantity of the auction
     */
    private final AuctionQuantityField auctionQuantity = new AuctionQuantityField();

    /**
     * ST_MBO_INFO
     */
    private final StMboInfoList stMboInfo = new StMboInfoList(ST_MBO_INFO_COUNT);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, bookType, tradingStatus, volumeTradedTodayShort, lastTradedPrice, netChangeIndicator, netPriceChangeFromClosingPrice, lastTradeQuantity, lastTradeTime, averageTradePrice, auctionNumber, auctionStatus, initiatorType, initiatorPrice, initiatorQuantity, auctionPrice, auctionQuantity);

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
     * @return the VolumeTradedTodayShort field
     */
    public VolumeTradedTodayShortField volumeTradedTodayShort() {
        return volumeTradedTodayShort;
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
     * Auction number
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * Status of the auction
     *
     * @return the AuctionStatus field
     */
    public AuctionStatusField auctionStatus() {
        return auctionStatus;
    }

    /**
     * Type of the auction initiator
     *
     * @return the InitiatorType field
     */
    public InitiatorTypeField initiatorType() {
        return initiatorType;
    }

    /**
     * Price offered by the initiator
     *
     * @return the InitiatorPrice field
     */
    public InitiatorPriceField initiatorPrice() {
        return initiatorPrice;
    }

    /**
     * Quantity offered by the initiator
     *
     * @return the InitiatorQuantity field
     */
    public InitiatorQuantityField initiatorQuantity() {
        return initiatorQuantity;
    }

    /**
     * Price of the auction
     *
     * @return the AuctionPrice field
     */
    public AuctionPriceField auctionPrice() {
        return auctionPrice;
    }

    /**
     * Quantity of the auction
     *
     * @return the AuctionQuantity field
     */
    public AuctionQuantityField auctionQuantity() {
        return auctionQuantity;
    }

    /**
     * ST_MBO_INFO
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the StMboInfo entries
     */
    public StMboInfoList stMboInfo() {
        return stMboInfo;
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
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        if (!tradingStatus.parse(data, cursor)) {
            return false;
        }
        cursor += TradingStatusField.BYTE_LENGTH;
        if (!volumeTradedTodayShort.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeTradedTodayShortField.BYTE_LENGTH;
        if (!lastTradedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradedPriceField.BYTE_LENGTH;
        if (!netChangeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += NetChangeIndicatorField.BYTE_LENGTH;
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
        if (!auctionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionNumberField.BYTE_LENGTH;
        if (!auctionStatus.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionStatusField.BYTE_LENGTH;
        if (!initiatorType.parse(data, cursor)) {
            return false;
        }
        cursor += InitiatorTypeField.BYTE_LENGTH;
        if (!initiatorPrice.parse(data, cursor)) {
            return false;
        }
        cursor += InitiatorPriceField.BYTE_LENGTH;
        if (!initiatorQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += InitiatorQuantityField.BYTE_LENGTH;
        if (!auctionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionPriceField.BYTE_LENGTH;
        if (!auctionQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionQuantityField.BYTE_LENGTH;
        if (!stMboInfo.parse(data, cursor, end, ST_MBO_INFO_COUNT)) {
            return false;
        }
        cursor += stMboInfo.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = tradingStatus.encode(data, cursor);
        cursor = volumeTradedTodayShort.encode(data, cursor);
        cursor = lastTradedPrice.encode(data, cursor);
        cursor = netChangeIndicator.encode(data, cursor);
        cursor = netPriceChangeFromClosingPrice.encode(data, cursor);
        cursor = lastTradeQuantity.encode(data, cursor);
        cursor = lastTradeTime.encode(data, cursor);
        cursor = averageTradePrice.encode(data, cursor);
        cursor = auctionNumber.encode(data, cursor);
        cursor = auctionStatus.encode(data, cursor);
        cursor = initiatorType.encode(data, cursor);
        cursor = initiatorPrice.encode(data, cursor);
        cursor = initiatorQuantity.encode(data, cursor);
        cursor = auctionPrice.encode(data, cursor);
        cursor = auctionQuantity.encode(data, cursor);
        cursor = stMboInfo.encode(data, cursor);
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
        stMboInfo.clear();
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
        return stMboInfo.isRecognized();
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
        if (!stMboInfo.isValid()) {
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
        if (!volumeTradedTodayShort.isDecoded()) {
            return Optional.of(volumeTradedTodayShort);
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
        if (!auctionNumber.isDecoded()) {
            return Optional.of(auctionNumber);
        }
        if (!auctionStatus.isDecoded()) {
            return Optional.of(auctionStatus);
        }
        if (!initiatorType.isDecoded()) {
            return Optional.of(initiatorType);
        }
        if (!initiatorPrice.isDecoded()) {
            return Optional.of(initiatorPrice);
        }
        if (!initiatorQuantity.isDecoded()) {
            return Optional.of(initiatorQuantity);
        }
        if (!auctionPrice.isDecoded()) {
            return Optional.of(auctionPrice);
        }
        if (!auctionQuantity.isDecoded()) {
            return Optional.of(auctionQuantity);
        }
        if (!stMboInfo.isDecoded()) {
            return stMboInfo.failedEntry().flatMap(StMboInfoEntry::failedAt);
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
            case "VolumeTradedTodayShort" -> Optional.of(volumeTradedTodayShort);
            case "LastTradedPrice" -> Optional.of(lastTradedPrice);
            case "NetChangeIndicator" -> Optional.of(netChangeIndicator);
            case "NetPriceChangeFromClosingPrice" -> Optional.of(netPriceChangeFromClosingPrice);
            case "LastTradeQuantity" -> Optional.of(lastTradeQuantity);
            case "LastTradeTime" -> Optional.of(lastTradeTime);
            case "AverageTradePrice" -> Optional.of(averageTradePrice);
            case "AuctionNumber" -> Optional.of(auctionNumber);
            case "AuctionStatus" -> Optional.of(auctionStatus);
            case "InitiatorType" -> Optional.of(initiatorType);
            case "InitiatorPrice" -> Optional.of(initiatorPrice);
            case "InitiatorQuantity" -> Optional.of(initiatorQuantity);
            case "AuctionPrice" -> Optional.of(auctionPrice);
            case "AuctionQuantity" -> Optional.of(auctionQuantity);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof StInteractiveMboData message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(stMboInfo.diffFields(message.stMboInfo));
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
            stMboInfo.toFormattedString(builder, options);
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
        stMboInfo.toFormattedString(builder, nested);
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
        if (!(other instanceof StInteractiveMboData message)) {
            return false;
        }
        return fields.equals(message.fields) && stMboInfo.equals(message.stMboInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, stMboInfo);
    }
}
