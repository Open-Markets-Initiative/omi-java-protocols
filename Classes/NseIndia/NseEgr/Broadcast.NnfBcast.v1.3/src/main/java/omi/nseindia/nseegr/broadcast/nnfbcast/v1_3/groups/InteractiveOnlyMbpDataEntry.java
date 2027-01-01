package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionNumberField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionQuantityField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionStatusField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AverageTradePriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BbTotalBuyFlagField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BbTotalSellFlagField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BookTypeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.ClosingPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.HighPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.IndicativeClosePriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.InitiatorPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.InitiatorQuantityField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.InitiatorTypeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.LastTradeQuantityField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.LastTradeTimeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.LastTradedPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.LowPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.MbpIndicatorField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.NetChangeIndicatorField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.NetPriceChangeFromClosingPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.OpenPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TokenField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TotalBuyQuantityField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TotalSellQuantityField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TradingStatusField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.VolumeTradedTodayField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.groups.MbpInformationEntry;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.groups.MbpInformationList;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Field;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.GroupEntry;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.PrintOptions;

/**
 * One entry of the InteractiveOnlyMbpData repeating group.
 *
 * <p>INTERACTIVE ONLY MBP DATA</p>
 */
public final class InteractiveOnlyMbpDataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 262;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "InteractiveOnlyMbpData";

    /**
     * The number of entries that MbpInformation carries on the wire.
     */
    public static final int MBP_INFORMATION_COUNT = 10;

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 21, 1 };

    /**
     * Token number of the security being updated.
     */
    private final TokenField token = new TokenField();

    /**
     * Book type of the security.
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Trading status of the security.
     */
    private final TradingStatusField tradingStatus = new TradingStatusField();

    /**
     * Total quantity of the security traded on the current day.
     */
    private final VolumeTradedTodayField volumeTradedToday = new VolumeTradedTodayField();

    /**
     * Price at which the latest trade in the security has taken place.
     */
    private final LastTradedPriceField lastTradedPrice = new LastTradedPriceField();

    /**
     * Direction of the change of the order price from the last traded price.
     */
    private final NetChangeIndicatorField netChangeIndicator = new NetChangeIndicatorField();

    /**
     * Net change between the order price and the last traded price.
     */
    private final NetPriceChangeFromClosingPriceField netPriceChangeFromClosingPrice = new NetPriceChangeFromClosingPriceField();

    /**
     * Quantity at which the last trade took place in the security.
     */
    private final LastTradeQuantityField lastTradeQuantity = new LastTradeQuantityField();

    /**
     * Time when the last trade took place in the security.
     */
    private final LastTradeTimeField lastTradeTime = new LastTradeTimeField();

    /**
     * Average price of all the trades in the security.
     */
    private final AverageTradePriceField averageTradePrice = new AverageTradePriceField();

    /**
     * Auction number.
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * Status of the auction.
     */
    private final AuctionStatusField auctionStatus = new AuctionStatusField();

    /**
     * Whether the auction is initiated by trader or control.
     */
    private final InitiatorTypeField initiatorType = new InitiatorTypeField();

    /**
     * Price of the security of the initiator auction order, otherwise zero.
     */
    private final InitiatorPriceField initiatorPrice = new InitiatorPriceField();

    /**
     * Quantity of the security of the initiator auction order, otherwise zero.
     */
    private final InitiatorQuantityField initiatorQuantity = new InitiatorQuantityField();

    /**
     * Price at which the auction trade has taken place.
     */
    private final AuctionPriceField auctionPrice = new AuctionPriceField();

    /**
     * Quantity at which the auction in the security takes place, otherwise zero.
     */
    private final AuctionQuantityField auctionQuantity = new AuctionQuantityField();

    /**
     * Currently set to zero.
     */
    private final BbTotalBuyFlagField bbTotalBuyFlag = new BbTotalBuyFlagField();

    /**
     * Currently set to zero.
     */
    private final BbTotalSellFlagField bbTotalSellFlag = new BbTotalSellFlagField();

    /**
     * Total quantity of buy orders in the security.
     */
    private final TotalBuyQuantityField totalBuyQuantity = new TotalBuyQuantityField();

    /**
     * Total quantity of sell orders in the security.
     */
    private final TotalSellQuantityField totalSellQuantity = new TotalSellQuantityField();

    /**
     * Flags indicating buy, sell and whether the latest trade is less or greater than the previous one
     */
    private final MbpIndicatorField mbpIndicator = new MbpIndicatorField();

    /**
     * Closing price of the security.
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Open price of the security.
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Highest trade price.
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest trade price.
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Indicative close price.
     */
    private final IndicativeClosePriceField indicativeClosePrice = new IndicativeClosePriceField();

    /**
     * MBP INFORMATION
     */
    private final MbpInformationList mbpInformation = new MbpInformationList(MBP_INFORMATION_COUNT);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, bookType, tradingStatus, volumeTradedToday, lastTradedPrice, netChangeIndicator, netPriceChangeFromClosingPrice, lastTradeQuantity, lastTradeTime, averageTradePrice, auctionNumber, auctionStatus, initiatorType, initiatorPrice, initiatorQuantity, auctionPrice, auctionQuantity, bbTotalBuyFlag, bbTotalSellFlag, totalBuyQuantity, totalSellQuantity, mbpIndicator, closingPrice, openPrice, highPrice, lowPrice, indicativeClosePrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security being updated.
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Book type of the security.
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Trading status of the security.
     *
     * @return the TradingStatus field
     */
    public TradingStatusField tradingStatus() {
        return tradingStatus;
    }

    /**
     * Total quantity of the security traded on the current day.
     *
     * @return the VolumeTradedToday field
     */
    public VolumeTradedTodayField volumeTradedToday() {
        return volumeTradedToday;
    }

    /**
     * Price at which the latest trade in the security has taken place.
     *
     * @return the LastTradedPrice field
     */
    public LastTradedPriceField lastTradedPrice() {
        return lastTradedPrice;
    }

    /**
     * Direction of the change of the order price from the last traded price.
     *
     * @return the NetChangeIndicator field
     */
    public NetChangeIndicatorField netChangeIndicator() {
        return netChangeIndicator;
    }

    /**
     * Net change between the order price and the last traded price.
     *
     * @return the NetPriceChangeFromClosingPrice field
     */
    public NetPriceChangeFromClosingPriceField netPriceChangeFromClosingPrice() {
        return netPriceChangeFromClosingPrice;
    }

    /**
     * Quantity at which the last trade took place in the security.
     *
     * @return the LastTradeQuantity field
     */
    public LastTradeQuantityField lastTradeQuantity() {
        return lastTradeQuantity;
    }

    /**
     * Time when the last trade took place in the security.
     *
     * @return the LastTradeTime field
     */
    public LastTradeTimeField lastTradeTime() {
        return lastTradeTime;
    }

    /**
     * Average price of all the trades in the security.
     *
     * @return the AverageTradePrice field
     */
    public AverageTradePriceField averageTradePrice() {
        return averageTradePrice;
    }

    /**
     * Auction number.
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * Status of the auction.
     *
     * @return the AuctionStatus field
     */
    public AuctionStatusField auctionStatus() {
        return auctionStatus;
    }

    /**
     * Whether the auction is initiated by trader or control.
     *
     * @return the InitiatorType field
     */
    public InitiatorTypeField initiatorType() {
        return initiatorType;
    }

    /**
     * Price of the security of the initiator auction order, otherwise zero.
     *
     * @return the InitiatorPrice field
     */
    public InitiatorPriceField initiatorPrice() {
        return initiatorPrice;
    }

    /**
     * Quantity of the security of the initiator auction order, otherwise zero.
     *
     * @return the InitiatorQuantity field
     */
    public InitiatorQuantityField initiatorQuantity() {
        return initiatorQuantity;
    }

    /**
     * Price at which the auction trade has taken place.
     *
     * @return the AuctionPrice field
     */
    public AuctionPriceField auctionPrice() {
        return auctionPrice;
    }

    /**
     * Quantity at which the auction in the security takes place, otherwise zero.
     *
     * @return the AuctionQuantity field
     */
    public AuctionQuantityField auctionQuantity() {
        return auctionQuantity;
    }

    /**
     * Currently set to zero.
     *
     * @return the BbTotalBuyFlag field
     */
    public BbTotalBuyFlagField bbTotalBuyFlag() {
        return bbTotalBuyFlag;
    }

    /**
     * Currently set to zero.
     *
     * @return the BbTotalSellFlag field
     */
    public BbTotalSellFlagField bbTotalSellFlag() {
        return bbTotalSellFlag;
    }

    /**
     * Total quantity of buy orders in the security.
     *
     * @return the TotalBuyQuantity field
     */
    public TotalBuyQuantityField totalBuyQuantity() {
        return totalBuyQuantity;
    }

    /**
     * Total quantity of sell orders in the security.
     *
     * @return the TotalSellQuantity field
     */
    public TotalSellQuantityField totalSellQuantity() {
        return totalSellQuantity;
    }

    /**
     * Flags indicating buy, sell and whether the latest trade is less or greater than the previous one
     *
     * @return the MbpIndicator field
     */
    public MbpIndicatorField mbpIndicator() {
        return mbpIndicator;
    }

    /**
     * Closing price of the security.
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Open price of the security.
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Highest trade price.
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest trade price.
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Indicative close price.
     *
     * @return the IndicativeClosePrice field
     */
    public IndicativeClosePriceField indicativeClosePrice() {
        return indicativeClosePrice;
    }

    /**
     * MBP INFORMATION
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MbpInformation entries
     */
    public MbpInformationList mbpInformation() {
        return mbpInformation;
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
        if (!volumeTradedToday.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeTradedTodayField.BYTE_LENGTH;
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
        if (!mbpInformation.parse(data, cursor, end - 42, MBP_INFORMATION_COUNT)) {
            return false;
        }
        cursor += mbpInformation.byteLength();
        if (!bbTotalBuyFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BbTotalBuyFlagField.BYTE_LENGTH;
        if (!bbTotalSellFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BbTotalSellFlagField.BYTE_LENGTH;
        if (!totalBuyQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyQuantityField.BYTE_LENGTH;
        if (!totalSellQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellQuantityField.BYTE_LENGTH;
        if (!mbpIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MbpIndicatorField.BYTE_LENGTH;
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
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        return indicativeClosePrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = tradingStatus.encode(data, cursor);
        cursor = volumeTradedToday.encode(data, cursor);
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
        cursor = auctionNumber.encode(data, cursor);
        cursor = auctionStatus.encode(data, cursor);
        cursor = initiatorType.encode(data, cursor);
        cursor = initiatorPrice.encode(data, cursor);
        cursor = initiatorQuantity.encode(data, cursor);
        cursor = auctionPrice.encode(data, cursor);
        cursor = auctionQuantity.encode(data, cursor);
        cursor = mbpInformation.encode(data, cursor);
        cursor = bbTotalBuyFlag.encode(data, cursor);
        cursor = bbTotalSellFlag.encode(data, cursor);
        cursor = totalBuyQuantity.encode(data, cursor);
        cursor = totalSellQuantity.encode(data, cursor);
        cursor = mbpIndicator.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = indicativeClosePrice.encode(data, cursor);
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
        mbpInformation.clear();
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
        return mbpInformation.isRecognized();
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
        if (!mbpInformation.isValid()) {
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
        if (!volumeTradedToday.isDecoded()) {
            return Optional.of(volumeTradedToday);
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
        if (!mbpInformation.isDecoded()) {
            return mbpInformation.failedEntry().flatMap(MbpInformationEntry::failedAt);
        }
        if (!bbTotalBuyFlag.isDecoded()) {
            return Optional.of(bbTotalBuyFlag);
        }
        if (!bbTotalSellFlag.isDecoded()) {
            return Optional.of(bbTotalSellFlag);
        }
        if (!totalBuyQuantity.isDecoded()) {
            return Optional.of(totalBuyQuantity);
        }
        if (!totalSellQuantity.isDecoded()) {
            return Optional.of(totalSellQuantity);
        }
        if (!mbpIndicator.isDecoded()) {
            return Optional.of(mbpIndicator);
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
        if (!indicativeClosePrice.isDecoded()) {
            return Optional.of(indicativeClosePrice);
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
            case "VolumeTradedToday" -> Optional.of(volumeTradedToday);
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
            case "BbTotalBuyFlag" -> Optional.of(bbTotalBuyFlag);
            case "BbTotalSellFlag" -> Optional.of(bbTotalSellFlag);
            case "TotalBuyQuantity" -> Optional.of(totalBuyQuantity);
            case "TotalSellQuantity" -> Optional.of(totalSellQuantity);
            case "MbpIndicator" -> Optional.of(mbpIndicator);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "OpenPrice" -> Optional.of(openPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "IndicativeClosePrice" -> Optional.of(indicativeClosePrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof InteractiveOnlyMbpDataEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mbpInformation.diffFields(message.mbpInformation));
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
            mbpInformation.toFormattedString(builder, options);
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
        mbpInformation.toFormattedString(builder, nested);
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
        if (!(other instanceof InteractiveOnlyMbpDataEntry message)) {
            return false;
        }
        return fields.equals(message.fields) && mbpInformation.equals(message.mbpInformation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mbpInformation);
    }
}
