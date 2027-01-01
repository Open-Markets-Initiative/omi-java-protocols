package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.structs;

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
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BookTypeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.InitiatorPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.InitiatorQuantityField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.InitiatorTypeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.LastTradeQuantityField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.LastTradeTimeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.LastTradedPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.NetChangeIndicatorField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.NetPriceChangeFromClosingPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TokenField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TradingStatusField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.VolumeTradedTodayField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.groups.MboInformationEntry;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.groups.MboInformationList;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Field;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.GroupEntry;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.PrintOptions;

/**
 * The InteractiveMboData record a message holds.
 *
 * <p>INTERACTIVE MBO DATA</p>
 */
public final class InteractiveMboData implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 240;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "InteractiveMboData";

    /**
     * The number of entries that MboInformation carries on the wire.
     */
    public static final int MBO_INFORMATION_COUNT = 10;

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
     * MBO INFORMATION
     */
    private final MboInformationList mboInformation = new MboInformationList(MBO_INFORMATION_COUNT);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, bookType, tradingStatus, volumeTradedToday, lastTradedPrice, netChangeIndicator, netPriceChangeFromClosingPrice, lastTradeQuantity, lastTradeTime, averageTradePrice, auctionNumber, auctionStatus, initiatorType, initiatorPrice, initiatorQuantity, auctionPrice, auctionQuantity);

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
     * MBO INFORMATION
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MboInformation entries
     */
    public MboInformationList mboInformation() {
        return mboInformation;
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
        if (!mboInformation.parse(data, cursor, end, MBO_INFORMATION_COUNT)) {
            return false;
        }
        cursor += mboInformation.byteLength();

        return true;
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
        cursor = mboInformation.encode(data, cursor);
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
        mboInformation.clear();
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
        return mboInformation.isRecognized();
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
        if (!mboInformation.isValid()) {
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
        if (!mboInformation.isDecoded()) {
            return mboInformation.failedEntry().flatMap(MboInformationEntry::failedAt);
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
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof InteractiveMboData message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mboInformation.diffFields(message.mboInformation));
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
            mboInformation.toFormattedString(builder, options);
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
        mboInformation.toFormattedString(builder, nested);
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
        if (!(other instanceof InteractiveMboData message)) {
            return false;
        }
        return fields.equals(message.fields) && mboInformation.equals(message.mboInformation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mboInformation);
    }
}
