package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.AuctionNumberField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.AuctionPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.AuctionQuantityField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.AuctionStatusField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.AverageTradePriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.BbTotalBuyFlagField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.BbTotalSellFlagField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.BookTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.ClosingPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.HighPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.InitiatorPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.InitiatorQuantityField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.InitiatorTypeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.LastTradeQuantityField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.LastTradeTimeField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.LastTradedPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.LowPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.NetChangeIndicatorField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.NetPriceChangeFromClosingPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.OpenPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.StIndicatorField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TokenField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TotalBuyQuantityDoubleField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TotalSellQuantityDoubleField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TradingStatusField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.VolTrdTodayExcdIndcField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.VolumeTradedTodayShortField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups.MbpInformationEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups.MbpInformationList;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.GroupEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.PrintOptions;

/**
 * One entry of the InteractiveOnlyMbpData repeating group.
 *
 * <p>INTERACTIVE_ONLY_MBP_DATA</p>
 */
public final class InteractiveOnlyMbpDataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 214;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "InteractiveOnlyMbpData";

    /**
     * The number of entries that MbpInformation carries on the wire.
     */
    public static final int MBP_INFORMATION_COUNT = 10;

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
     * Whether the traded volume exceeded the field width
     */
    private final VolTrdTodayExcdIndcField volTrdTodayExcdIndc = new VolTrdTodayExcdIndcField();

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
    private final TotalBuyQuantityDoubleField totalBuyQuantityDouble = new TotalBuyQuantityDoubleField();

    /**
     * Total quantity on the sell side
     */
    private final TotalSellQuantityDoubleField totalSellQuantityDouble = new TotalSellQuantityDoubleField();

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
     * MBP_INFORMATION
     */
    private final MbpInformationList mbpInformation = new MbpInformationList(MBP_INFORMATION_COUNT);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, bookType, tradingStatus, volumeTradedTodayShort, lastTradedPrice, netChangeIndicator, volTrdTodayExcdIndc, netPriceChangeFromClosingPrice, lastTradeQuantity, lastTradeTime, averageTradePrice, auctionNumber, auctionStatus, initiatorType, initiatorPrice, initiatorQuantity, auctionPrice, auctionQuantity, bbTotalBuyFlag, bbTotalSellFlag, totalBuyQuantityDouble, totalSellQuantityDouble, stIndicator, closingPrice, openPrice, highPrice, lowPrice);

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
     * Whether the traded volume exceeded the field width
     *
     * @return the VolTrdTodayExcdIndc field
     */
    public VolTrdTodayExcdIndcField volTrdTodayExcdIndc() {
        return volTrdTodayExcdIndc;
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
     * @return the TotalBuyQuantityDouble field
     */
    public TotalBuyQuantityDoubleField totalBuyQuantityDouble() {
        return totalBuyQuantityDouble;
    }

    /**
     * Total quantity on the sell side
     *
     * @return the TotalSellQuantityDouble field
     */
    public TotalSellQuantityDoubleField totalSellQuantityDouble() {
        return totalSellQuantityDouble;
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
     * MBP_INFORMATION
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
        if (!volTrdTodayExcdIndc.parse(data, cursor)) {
            return false;
        }
        cursor += VolTrdTodayExcdIndcField.BYTE_LENGTH;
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
        if (!mbpInformation.parse(data, cursor, end - 38, MBP_INFORMATION_COUNT)) {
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
        if (!totalBuyQuantityDouble.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyQuantityDoubleField.BYTE_LENGTH;
        if (!totalSellQuantityDouble.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellQuantityDoubleField.BYTE_LENGTH;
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
        cursor = volumeTradedTodayShort.encode(data, cursor);
        cursor = lastTradedPrice.encode(data, cursor);
        cursor = netChangeIndicator.encode(data, cursor);
        cursor = volTrdTodayExcdIndc.encode(data, cursor);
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
        cursor = totalBuyQuantityDouble.encode(data, cursor);
        cursor = totalSellQuantityDouble.encode(data, cursor);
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
        if (!volumeTradedTodayShort.isDecoded()) {
            return Optional.of(volumeTradedTodayShort);
        }
        if (!lastTradedPrice.isDecoded()) {
            return Optional.of(lastTradedPrice);
        }
        if (!netChangeIndicator.isDecoded()) {
            return Optional.of(netChangeIndicator);
        }
        if (!volTrdTodayExcdIndc.isDecoded()) {
            return Optional.of(volTrdTodayExcdIndc);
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
        if (!totalBuyQuantityDouble.isDecoded()) {
            return Optional.of(totalBuyQuantityDouble);
        }
        if (!totalSellQuantityDouble.isDecoded()) {
            return Optional.of(totalSellQuantityDouble);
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
            case "VolumeTradedTodayShort" -> Optional.of(volumeTradedTodayShort);
            case "LastTradedPrice" -> Optional.of(lastTradedPrice);
            case "NetChangeIndicator" -> Optional.of(netChangeIndicator);
            case "VolTrdTodayExcdIndc" -> Optional.of(volTrdTodayExcdIndc);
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
            case "TotalBuyQuantityDouble" -> Optional.of(totalBuyQuantityDouble);
            case "TotalSellQuantityDouble" -> Optional.of(totalSellQuantityDouble);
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
