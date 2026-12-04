package omi.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.BoardIdField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.BuyAlgoFlagField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.BuyOrderDateField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.BuyOrderNumberField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.BuyOrderTypeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.BuyWaiverIndicatorField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.CancelledTradePriceField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.CancelledVolumeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.DuplFlagField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.NotionalAmountField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SdivFlagField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SellAlgoFlagField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SellOrderDateField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SellOrderNumberField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SellOrderTypeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SellWaiverIndicatorField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SymbolField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TimeStampField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TotalVolumeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TradeNumberField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TradeSourceField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TradeTypeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;

/**
 * Represents the CancelledTradeMessage message from the RealTime protocol.
 *
 * <p>Transmitted when an instrument trade cancellation occurs in the trading platform or clearing system</p>
 */
public final class CancelledTradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'I';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 147;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Cancelled Trade Message";

    /**
     * The Instrument's fifteen character symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * The trading board under which the instrument is being traded
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * Unique for the trading day
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * The sequence number of the buy side order being matched
     */
    private final BuyOrderNumberField buyOrderNumber = new BuyOrderNumberField();

    /**
     * The date the buy side order was entered into the trading system
     */
    private final BuyOrderDateField buyOrderDate = new BuyOrderDateField();

    /**
     * The sequence number of the sell side order being matched
     */
    private final SellOrderNumberField sellOrderNumber = new SellOrderNumberField();

    /**
     * The date the sell side order was entered into the trading system
     */
    private final SellOrderDateField sellOrderDate = new SellOrderDateField();

    /**
     * The price of the cancelled trade
     */
    private final CancelledTradePriceField cancelledTradePrice = new CancelledTradePriceField();

    /**
     * The volume of the cancelled trade
     */
    private final CancelledVolumeField cancelledVolume = new CancelledVolumeField();

    /**
     * The total number of stocks or contracts traded up to that point
     */
    private final TotalVolumeField totalVolume = new TotalVolumeField();

    /**
     * Whether the trade is new or an edit of one already reported
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * The system the trade came from
     */
    private final TradeSourceField tradeSource = new TradeSourceField();

    /**
     * The type of the buy side order
     */
    private final BuyOrderTypeField buyOrderType = new BuyOrderTypeField();

    /**
     * The type of the sell side order
     */
    private final SellOrderTypeField sellOrderType = new SellOrderTypeField();

    /**
     * Waiver flags for the buy side, a bit mask spelled as four numeric characters
     */
    private final BuyWaiverIndicatorField buyWaiverIndicator = new BuyWaiverIndicatorField();

    /**
     * Waiver flags for the sell side, a bit mask spelled as four numeric characters
     */
    private final SellWaiverIndicatorField sellWaiverIndicator = new SellWaiverIndicatorField();

    /**
     * Trade value
     */
    private final NotionalAmountField notionalAmount = new NotionalAmountField();

    /**
     * Algorithmic transaction flag of the buy side. Y is flag on and any other value is flag off
     */
    private final BuyAlgoFlagField buyAlgoFlag = new BuyAlgoFlagField();

    /**
     * Algorithmic transaction flag of the sell side. Y is flag on and any other value is flag off
     */
    private final SellAlgoFlagField sellAlgoFlag = new SellAlgoFlagField();

    /**
     * Special Dividend transaction flag. Y is flag on and any other value is flag off
     */
    private final SdivFlagField sdivFlag = new SdivFlagField();

    /**
     * Duplicative Trade reports flag. Y is flag on and any other value is flag off
     */
    private final DuplFlagField duplFlag = new DuplFlagField();

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, boardId, tradeNumber, buyOrderNumber, buyOrderDate, sellOrderNumber, sellOrderDate, cancelledTradePrice, cancelledVolume, totalVolume, tradeType, tradeSource, buyOrderType, sellOrderType, buyWaiverIndicator, sellWaiverIndicator, notionalAmount, buyAlgoFlag, sellAlgoFlag, sdivFlag, duplFlag, timeStamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The Instrument's fifteen character symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * The trading board under which the instrument is being traded
     *
     * @return the BoardId field
     */
    public BoardIdField boardId() {
        return boardId;
    }

    /**
     * Unique for the trading day
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * The sequence number of the buy side order being matched
     *
     * @return the BuyOrderNumber field
     */
    public BuyOrderNumberField buyOrderNumber() {
        return buyOrderNumber;
    }

    /**
     * The date the buy side order was entered into the trading system
     *
     * @return the BuyOrderDate field
     */
    public BuyOrderDateField buyOrderDate() {
        return buyOrderDate;
    }

    /**
     * The sequence number of the sell side order being matched
     *
     * @return the SellOrderNumber field
     */
    public SellOrderNumberField sellOrderNumber() {
        return sellOrderNumber;
    }

    /**
     * The date the sell side order was entered into the trading system
     *
     * @return the SellOrderDate field
     */
    public SellOrderDateField sellOrderDate() {
        return sellOrderDate;
    }

    /**
     * The price of the cancelled trade
     *
     * @return the CancelledTradePrice field
     */
    public CancelledTradePriceField cancelledTradePrice() {
        return cancelledTradePrice;
    }

    /**
     * The volume of the cancelled trade
     *
     * @return the CancelledVolume field
     */
    public CancelledVolumeField cancelledVolume() {
        return cancelledVolume;
    }

    /**
     * The total number of stocks or contracts traded up to that point
     *
     * @return the TotalVolume field
     */
    public TotalVolumeField totalVolume() {
        return totalVolume;
    }

    /**
     * Whether the trade is new or an edit of one already reported
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * The system the trade came from
     *
     * @return the TradeSource field
     */
    public TradeSourceField tradeSource() {
        return tradeSource;
    }

    /**
     * The type of the buy side order
     *
     * @return the BuyOrderType field
     */
    public BuyOrderTypeField buyOrderType() {
        return buyOrderType;
    }

    /**
     * The type of the sell side order
     *
     * @return the SellOrderType field
     */
    public SellOrderTypeField sellOrderType() {
        return sellOrderType;
    }

    /**
     * Waiver flags for the buy side, a bit mask spelled as four numeric characters
     *
     * @return the BuyWaiverIndicator field
     */
    public BuyWaiverIndicatorField buyWaiverIndicator() {
        return buyWaiverIndicator;
    }

    /**
     * Waiver flags for the sell side, a bit mask spelled as four numeric characters
     *
     * @return the SellWaiverIndicator field
     */
    public SellWaiverIndicatorField sellWaiverIndicator() {
        return sellWaiverIndicator;
    }

    /**
     * Trade value
     *
     * @return the NotionalAmount field
     */
    public NotionalAmountField notionalAmount() {
        return notionalAmount;
    }

    /**
     * Algorithmic transaction flag of the buy side. Y is flag on and any other value is flag off
     *
     * @return the BuyAlgoFlag field
     */
    public BuyAlgoFlagField buyAlgoFlag() {
        return buyAlgoFlag;
    }

    /**
     * Algorithmic transaction flag of the sell side. Y is flag on and any other value is flag off
     *
     * @return the SellAlgoFlag field
     */
    public SellAlgoFlagField sellAlgoFlag() {
        return sellAlgoFlag;
    }

    /**
     * Special Dividend transaction flag. Y is flag on and any other value is flag off
     *
     * @return the SdivFlag field
     */
    public SdivFlagField sdivFlag() {
        return sdivFlag;
    }

    /**
     * Duplicative Trade reports flag. Y is flag on and any other value is flag off
     *
     * @return the DuplFlag field
     */
    public DuplFlagField duplFlag() {
        return duplFlag;
    }

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     *
     * @return the TimeStamp field
     */
    public TimeStampField timeStamp() {
        return timeStamp;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!buyOrderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BuyOrderNumberField.BYTE_LENGTH;
        if (!buyOrderDate.parse(data, cursor)) {
            return false;
        }
        cursor += BuyOrderDateField.BYTE_LENGTH;
        if (!sellOrderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SellOrderNumberField.BYTE_LENGTH;
        if (!sellOrderDate.parse(data, cursor)) {
            return false;
        }
        cursor += SellOrderDateField.BYTE_LENGTH;
        if (!cancelledTradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += CancelledTradePriceField.BYTE_LENGTH;
        if (!cancelledVolume.parse(data, cursor)) {
            return false;
        }
        cursor += CancelledVolumeField.BYTE_LENGTH;
        if (!totalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;
        if (!tradeSource.parse(data, cursor)) {
            return false;
        }
        cursor += TradeSourceField.BYTE_LENGTH;
        if (!buyOrderType.parse(data, cursor)) {
            return false;
        }
        cursor += BuyOrderTypeField.BYTE_LENGTH;
        if (!sellOrderType.parse(data, cursor)) {
            return false;
        }
        cursor += SellOrderTypeField.BYTE_LENGTH;
        if (!buyWaiverIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BuyWaiverIndicatorField.BYTE_LENGTH;
        if (!sellWaiverIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SellWaiverIndicatorField.BYTE_LENGTH;
        if (!notionalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalAmountField.BYTE_LENGTH;
        if (!buyAlgoFlag.parse(data, cursor)) {
            return false;
        }
        cursor += BuyAlgoFlagField.BYTE_LENGTH;
        if (!sellAlgoFlag.parse(data, cursor)) {
            return false;
        }
        cursor += SellAlgoFlagField.BYTE_LENGTH;
        if (!sdivFlag.parse(data, cursor)) {
            return false;
        }
        cursor += SdivFlagField.BYTE_LENGTH;
        if (!duplFlag.parse(data, cursor)) {
            return false;
        }
        cursor += DuplFlagField.BYTE_LENGTH;
        return timeStamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = buyOrderNumber.encode(data, cursor);
        cursor = buyOrderDate.encode(data, cursor);
        cursor = sellOrderNumber.encode(data, cursor);
        cursor = sellOrderDate.encode(data, cursor);
        cursor = cancelledTradePrice.encode(data, cursor);
        cursor = cancelledVolume.encode(data, cursor);
        cursor = totalVolume.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = tradeSource.encode(data, cursor);
        cursor = buyOrderType.encode(data, cursor);
        cursor = sellOrderType.encode(data, cursor);
        cursor = buyWaiverIndicator.encode(data, cursor);
        cursor = sellWaiverIndicator.encode(data, cursor);
        cursor = notionalAmount.encode(data, cursor);
        cursor = buyAlgoFlag.encode(data, cursor);
        cursor = sellAlgoFlag.encode(data, cursor);
        cursor = sdivFlag.encode(data, cursor);
        cursor = duplFlag.encode(data, cursor);
        cursor = timeStamp.encode(data, cursor);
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
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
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
            case "Symbol" -> Optional.of(symbol);
            case "BoardId" -> Optional.of(boardId);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "BuyOrderNumber" -> Optional.of(buyOrderNumber);
            case "BuyOrderDate" -> Optional.of(buyOrderDate);
            case "SellOrderNumber" -> Optional.of(sellOrderNumber);
            case "SellOrderDate" -> Optional.of(sellOrderDate);
            case "CancelledTradePrice" -> Optional.of(cancelledTradePrice);
            case "CancelledVolume" -> Optional.of(cancelledVolume);
            case "TotalVolume" -> Optional.of(totalVolume);
            case "TradeType" -> Optional.of(tradeType);
            case "TradeSource" -> Optional.of(tradeSource);
            case "BuyOrderType" -> Optional.of(buyOrderType);
            case "SellOrderType" -> Optional.of(sellOrderType);
            case "BuyWaiverIndicator" -> Optional.of(buyWaiverIndicator);
            case "SellWaiverIndicator" -> Optional.of(sellWaiverIndicator);
            case "NotionalAmount" -> Optional.of(notionalAmount);
            case "BuyAlgoFlag" -> Optional.of(buyAlgoFlag);
            case "SellAlgoFlag" -> Optional.of(sellAlgoFlag);
            case "SdivFlag" -> Optional.of(sdivFlag);
            case "DuplFlag" -> Optional.of(duplFlag);
            case "TimeStamp" -> Optional.of(timeStamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CancelledTradeMessage message)) {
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
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof CancelledTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
