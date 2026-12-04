package omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.AnObligatoryTimeIntervalToPlaceAnOrderField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.BidAskSpreadUnitCodeField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.BoardIdField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.EndKeywordField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.ExtendedMarketBidAskSpreadValueField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.IsinCodeField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.LpEndDateField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.LpStartDateField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MainMarketBidAskSpreadValueField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MarketMakingLpTypeCodeField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MarketParticipantNumberField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MaximumBidPriceField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MaximumOrderPriceField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MaximumVolumeOfMultipleOrderField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MessageSequenceNumberField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MinimumAskPriceField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MinimumOrderPriceField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.MinimumOrderVolumeField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields.SpreadMultipleForMarketHolidaysField;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.Field;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.Message;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.PrintOptions;

/**
 * Represents the MmLpInformationMessage message from the EtpCommon protocol.
 *
 * <p>Details.</p>
 */
public final class MmLpInformationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 169;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mm Lp Information Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Market Participant Number.
     */
    private final MarketParticipantNumberField marketParticipantNumber = new MarketParticipantNumberField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * M: Market making L: Liquidity provider.
     */
    private final MarketMakingLpTypeCodeField marketMakingLpTypeCode = new MarketMakingLpTypeCodeField();

    /**
     * Start date of Liquidity Provide.
     */
    private final LpStartDateField lpStartDate = new LpStartDateField();

    /**
     * End date of Liquidity Provide.
     */
    private final LpEndDateField lpEndDate = new LpEndDateField();

    /**
     * Minimum number of trading unit for LP/MM placing an order Eg) If the value is 10 and trading_x000D_ unit is 10 shares, LP/MM Quote should be_x000D_ more than 100 shares (Contract).
     */
    private final MinimumOrderVolumeField minimumOrderVolume = new MinimumOrderVolumeField();

    /**
     * Maximum number of trading unit for LP/MM placing an order.
     */
    private final MaximumVolumeOfMultipleOrderField maximumVolumeOfMultipleOrder = new MaximumVolumeOfMultipleOrderField();

    /**
     * R: Price Ratio Y: Yield Ratio T: Tick.
     */
    private final BidAskSpreadUnitCodeField bidAskSpreadUnitCode = new BidAskSpreadUnitCodeField();

    /**
     * The bid-ask spread interval or ratio at which MM/LP quoting obligations apply in the main market.
     */
    private final MainMarketBidAskSpreadValueField mainMarketBidAskSpreadValue = new MainMarketBidAskSpreadValueField();

    /**
     * In case the underlying assets for Derivatives, ELW, ETF are indices or issues of foreign market, when the present value of tracking assets is unable to be judged because of the holiday, pre-hours sess.
     */
    private final SpreadMultipleForMarketHolidaysField spreadMultipleForMarketHolidays = new SpreadMultipleForMarketHolidaysField();

    /**
     * A time interval that a market maker should obey between placing an bid/ask order. Unit: Sec.
     */
    private final AnObligatoryTimeIntervalToPlaceAnOrderField anObligatoryTimeIntervalToPlaceAnOrder = new AnObligatoryTimeIntervalToPlaceAnOrderField();

    /**
     * LP_Minimum ask price.
     */
    private final MinimumAskPriceField minimumAskPrice = new MinimumAskPriceField();

    /**
     * LP_Maximum bid price.
     */
    private final MaximumBidPriceField maximumBidPrice = new MaximumBidPriceField();

    /**
     * A minimum order price for Block/Basket Trading. (Block: 100 million KRW, Basket: more than 1 billion KRW).
     */
    private final MinimumOrderPriceField minimumOrderPrice = new MinimumOrderPriceField();

    /**
     * Maximum Order Price.
     */
    private final MaximumOrderPriceField maximumOrderPrice = new MaximumOrderPriceField();

    /**
     * The bid-ask spread interval or ratio at which LP/MM quoting obligations apply in extended markets (Pre-Market/After-Market).
     */
    private final ExtendedMarketBidAskSpreadValueField extendedMarketBidAskSpreadValue = new ExtendedMarketBidAskSpreadValueField();

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, marketParticipantNumber, boardId, marketMakingLpTypeCode, lpStartDate, lpEndDate, minimumOrderVolume, maximumVolumeOfMultipleOrder, bidAskSpreadUnitCode, mainMarketBidAskSpreadValue, spreadMultipleForMarketHolidays, anObligatoryTimeIntervalToPlaceAnOrder, minimumAskPrice, maximumBidPrice, minimumOrderPrice, maximumOrderPrice, extendedMarketBidAskSpreadValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Market Participant Number.
     *
     * @return the MarketParticipantNumber field
     */
    public MarketParticipantNumberField marketParticipantNumber() {
        return marketParticipantNumber;
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * @return the BoardId field
     */
    public BoardIdField boardId() {
        return boardId;
    }

    /**
     * M: Market making L: Liquidity provider.
     *
     * @return the MarketMakingLpTypeCode field
     */
    public MarketMakingLpTypeCodeField marketMakingLpTypeCode() {
        return marketMakingLpTypeCode;
    }

    /**
     * Start date of Liquidity Provide.
     *
     * @return the LpStartDate field
     */
    public LpStartDateField lpStartDate() {
        return lpStartDate;
    }

    /**
     * End date of Liquidity Provide.
     *
     * @return the LpEndDate field
     */
    public LpEndDateField lpEndDate() {
        return lpEndDate;
    }

    /**
     * Minimum number of trading unit for LP/MM placing an order Eg) If the value is 10 and trading_x000D_ unit is 10 shares, LP/MM Quote should be_x000D_ more than 100 shares (Contract).
     *
     * @return the MinimumOrderVolume field
     */
    public MinimumOrderVolumeField minimumOrderVolume() {
        return minimumOrderVolume;
    }

    /**
     * Maximum number of trading unit for LP/MM placing an order.
     *
     * @return the MaximumVolumeOfMultipleOrder field
     */
    public MaximumVolumeOfMultipleOrderField maximumVolumeOfMultipleOrder() {
        return maximumVolumeOfMultipleOrder;
    }

    /**
     * R: Price Ratio Y: Yield Ratio T: Tick.
     *
     * @return the BidAskSpreadUnitCode field
     */
    public BidAskSpreadUnitCodeField bidAskSpreadUnitCode() {
        return bidAskSpreadUnitCode;
    }

    /**
     * The bid-ask spread interval or ratio at which MM/LP quoting obligations apply in the main market.
     *
     * @return the MainMarketBidAskSpreadValue field
     */
    public MainMarketBidAskSpreadValueField mainMarketBidAskSpreadValue() {
        return mainMarketBidAskSpreadValue;
    }

    /**
     * In case the underlying assets for Derivatives, ELW, ETF are indices or issues of foreign market, when the present value of tracking assets is unable to be judged because of the holiday, pre-hours sess.
     *
     * @return the SpreadMultipleForMarketHolidays field
     */
    public SpreadMultipleForMarketHolidaysField spreadMultipleForMarketHolidays() {
        return spreadMultipleForMarketHolidays;
    }

    /**
     * A time interval that a market maker should obey between placing an bid/ask order. Unit: Sec.
     *
     * @return the AnObligatoryTimeIntervalToPlaceAnOrder field
     */
    public AnObligatoryTimeIntervalToPlaceAnOrderField anObligatoryTimeIntervalToPlaceAnOrder() {
        return anObligatoryTimeIntervalToPlaceAnOrder;
    }

    /**
     * LP_Minimum ask price.
     *
     * @return the MinimumAskPrice field
     */
    public MinimumAskPriceField minimumAskPrice() {
        return minimumAskPrice;
    }

    /**
     * LP_Maximum bid price.
     *
     * @return the MaximumBidPrice field
     */
    public MaximumBidPriceField maximumBidPrice() {
        return maximumBidPrice;
    }

    /**
     * A minimum order price for Block/Basket Trading. (Block: 100 million KRW, Basket: more than 1 billion KRW).
     *
     * @return the MinimumOrderPrice field
     */
    public MinimumOrderPriceField minimumOrderPrice() {
        return minimumOrderPrice;
    }

    /**
     * Maximum Order Price.
     *
     * @return the MaximumOrderPrice field
     */
    public MaximumOrderPriceField maximumOrderPrice() {
        return maximumOrderPrice;
    }

    /**
     * The bid-ask spread interval or ratio at which LP/MM quoting obligations apply in extended markets (Pre-Market/After-Market).
     *
     * @return the ExtendedMarketBidAskSpreadValue field
     */
    public ExtendedMarketBidAskSpreadValueField extendedMarketBidAskSpreadValue() {
        return extendedMarketBidAskSpreadValue;
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!marketParticipantNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MarketParticipantNumberField.BYTE_LENGTH;
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
        if (!marketMakingLpTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakingLpTypeCodeField.BYTE_LENGTH;
        if (!lpStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += LpStartDateField.BYTE_LENGTH;
        if (!lpEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += LpEndDateField.BYTE_LENGTH;
        if (!minimumOrderVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumOrderVolumeField.BYTE_LENGTH;
        if (!maximumVolumeOfMultipleOrder.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumVolumeOfMultipleOrderField.BYTE_LENGTH;
        if (!bidAskSpreadUnitCode.parse(data, cursor)) {
            return false;
        }
        cursor += BidAskSpreadUnitCodeField.BYTE_LENGTH;
        if (!mainMarketBidAskSpreadValue.parse(data, cursor)) {
            return false;
        }
        cursor += MainMarketBidAskSpreadValueField.BYTE_LENGTH;
        if (!spreadMultipleForMarketHolidays.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadMultipleForMarketHolidaysField.BYTE_LENGTH;
        if (!anObligatoryTimeIntervalToPlaceAnOrder.parse(data, cursor)) {
            return false;
        }
        cursor += AnObligatoryTimeIntervalToPlaceAnOrderField.BYTE_LENGTH;
        if (!minimumAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumAskPriceField.BYTE_LENGTH;
        if (!maximumBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumBidPriceField.BYTE_LENGTH;
        if (!minimumOrderPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumOrderPriceField.BYTE_LENGTH;
        if (!maximumOrderPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumOrderPriceField.BYTE_LENGTH;
        if (!extendedMarketBidAskSpreadValue.parse(data, cursor)) {
            return false;
        }
        cursor += ExtendedMarketBidAskSpreadValueField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = marketParticipantNumber.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = marketMakingLpTypeCode.encode(data, cursor);
        cursor = lpStartDate.encode(data, cursor);
        cursor = lpEndDate.encode(data, cursor);
        cursor = minimumOrderVolume.encode(data, cursor);
        cursor = maximumVolumeOfMultipleOrder.encode(data, cursor);
        cursor = bidAskSpreadUnitCode.encode(data, cursor);
        cursor = mainMarketBidAskSpreadValue.encode(data, cursor);
        cursor = spreadMultipleForMarketHolidays.encode(data, cursor);
        cursor = anObligatoryTimeIntervalToPlaceAnOrder.encode(data, cursor);
        cursor = minimumAskPrice.encode(data, cursor);
        cursor = maximumBidPrice.encode(data, cursor);
        cursor = minimumOrderPrice.encode(data, cursor);
        cursor = maximumOrderPrice.encode(data, cursor);
        cursor = extendedMarketBidAskSpreadValue.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "IsinCode" -> Optional.of(isinCode);
            case "MarketParticipantNumber" -> Optional.of(marketParticipantNumber);
            case "BoardId" -> Optional.of(boardId);
            case "MarketMakingLpTypeCode" -> Optional.of(marketMakingLpTypeCode);
            case "LpStartDate" -> Optional.of(lpStartDate);
            case "LpEndDate" -> Optional.of(lpEndDate);
            case "MinimumOrderVolume" -> Optional.of(minimumOrderVolume);
            case "MaximumVolumeOfMultipleOrder" -> Optional.of(maximumVolumeOfMultipleOrder);
            case "BidAskSpreadUnitCode" -> Optional.of(bidAskSpreadUnitCode);
            case "MainMarketBidAskSpreadValue" -> Optional.of(mainMarketBidAskSpreadValue);
            case "SpreadMultipleForMarketHolidays" -> Optional.of(spreadMultipleForMarketHolidays);
            case "AnObligatoryTimeIntervalToPlaceAnOrder" -> Optional.of(anObligatoryTimeIntervalToPlaceAnOrder);
            case "MinimumAskPrice" -> Optional.of(minimumAskPrice);
            case "MaximumBidPrice" -> Optional.of(maximumBidPrice);
            case "MinimumOrderPrice" -> Optional.of(minimumOrderPrice);
            case "MaximumOrderPrice" -> Optional.of(maximumOrderPrice);
            case "ExtendedMarketBidAskSpreadValue" -> Optional.of(extendedMarketBidAskSpreadValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MmLpInformationMessage message)) {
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
        if (!(other instanceof MmLpInformationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
