package omi.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.BoardIdField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.ConditionVolumeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.LastOrderUpdateDateField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.MatchedVolumeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OrderEntryDateField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OrderLifetimeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OrderNumberField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OrderReleaseDateField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OrderReleaseTimeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OrderStatusField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OrderTypeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OriginalPriceTypeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.PriceField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SideField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SpecialConditionsField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SymbolField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TimeStampField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.VolumeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;

/**
 * Represents the OrderMessage message from the RealTime protocol.
 *
 * <p>Transmitted at the beginning of the trading session for an order whose lifetime spans multiple days, when a new order is entered in the trading platform, and when an already placed order is changed. It is not transmitted for Combinations</p>
 */
public final class OrderMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Q';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 147;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Message";

    /**
     * The Instrument's fifteen character symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * The trading board under which the instrument is being traded
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * The order's sequence number
     */
    private final OrderNumberField orderNumber = new OrderNumberField();

    /**
     * The date the order entered the trading system
     */
    private final OrderEntryDateField orderEntryDate = new OrderEntryDateField();

    /**
     * The status of the order
     */
    private final OrderStatusField orderStatus = new OrderStatusField();

    /**
     * The order's side
     */
    private final SideField side = new SideField();

    /**
     * The trade's volume
     */
    private final VolumeField volume = new VolumeField();

    /**
     * The portion of the order's Volume that has been matched thus far
     */
    private final MatchedVolumeField matchedVolume = new MatchedVolumeField();

    /**
     * The trade's price
     */
    private final PriceField price = new PriceField();

    /**
     * The original price type
     */
    private final OriginalPriceTypeField originalPriceType = new OriginalPriceTypeField();

    /**
     * The order's lifetime
     */
    private final OrderLifetimeField orderLifetime = new OrderLifetimeField();

    /**
     * The condition of the order if available
     */
    private final SpecialConditionsField specialConditions = new SpecialConditionsField();

    /**
     * The volume pertinent to a special condition of type M or O
     */
    private final ConditionVolumeField conditionVolume = new ConditionVolumeField();

    /**
     * The date the order was released to the Order Book, or for orders that undergo time priority changes the date when that change occurs
     */
    private final OrderReleaseDateField orderReleaseDate = new OrderReleaseDateField();

    /**
     * The time the order was released to the Order Book, or for orders that undergo time priority changes the time at which that change occurs
     */
    private final OrderReleaseTimeField orderReleaseTime = new OrderReleaseTimeField();

    /**
     * The date of the last order update or modification
     */
    private final LastOrderUpdateDateField lastOrderUpdateDate = new LastOrderUpdateDateField();

    /**
     * The type of the order
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, boardId, orderNumber, orderEntryDate, orderStatus, side, volume, matchedVolume, price, originalPriceType, orderLifetime, specialConditions, conditionVolume, orderReleaseDate, orderReleaseTime, lastOrderUpdateDate, orderType, timeStamp);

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
     * The order's sequence number
     *
     * @return the OrderNumber field
     */
    public OrderNumberField orderNumber() {
        return orderNumber;
    }

    /**
     * The date the order entered the trading system
     *
     * @return the OrderEntryDate field
     */
    public OrderEntryDateField orderEntryDate() {
        return orderEntryDate;
    }

    /**
     * The status of the order
     *
     * @return the OrderStatus field
     */
    public OrderStatusField orderStatus() {
        return orderStatus;
    }

    /**
     * The order's side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * The trade's volume
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * The portion of the order's Volume that has been matched thus far
     *
     * @return the MatchedVolume field
     */
    public MatchedVolumeField matchedVolume() {
        return matchedVolume;
    }

    /**
     * The trade's price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * The original price type
     *
     * @return the OriginalPriceType field
     */
    public OriginalPriceTypeField originalPriceType() {
        return originalPriceType;
    }

    /**
     * The order's lifetime
     *
     * @return the OrderLifetime field
     */
    public OrderLifetimeField orderLifetime() {
        return orderLifetime;
    }

    /**
     * The condition of the order if available
     *
     * @return the SpecialConditions field
     */
    public SpecialConditionsField specialConditions() {
        return specialConditions;
    }

    /**
     * The volume pertinent to a special condition of type M or O
     *
     * @return the ConditionVolume field
     */
    public ConditionVolumeField conditionVolume() {
        return conditionVolume;
    }

    /**
     * The date the order was released to the Order Book, or for orders that undergo time priority changes the date when that change occurs
     *
     * @return the OrderReleaseDate field
     */
    public OrderReleaseDateField orderReleaseDate() {
        return orderReleaseDate;
    }

    /**
     * The time the order was released to the Order Book, or for orders that undergo time priority changes the time at which that change occurs
     *
     * @return the OrderReleaseTime field
     */
    public OrderReleaseTimeField orderReleaseTime() {
        return orderReleaseTime;
    }

    /**
     * The date of the last order update or modification
     *
     * @return the LastOrderUpdateDate field
     */
    public LastOrderUpdateDateField lastOrderUpdateDate() {
        return lastOrderUpdateDate;
    }

    /**
     * The type of the order
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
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
        if (!orderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNumberField.BYTE_LENGTH;
        if (!orderEntryDate.parse(data, cursor)) {
            return false;
        }
        cursor += OrderEntryDateField.BYTE_LENGTH;
        if (!orderStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrderStatusField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!matchedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MatchedVolumeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!originalPriceType.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalPriceTypeField.BYTE_LENGTH;
        if (!orderLifetime.parse(data, cursor)) {
            return false;
        }
        cursor += OrderLifetimeField.BYTE_LENGTH;
        if (!specialConditions.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialConditionsField.BYTE_LENGTH;
        if (!conditionVolume.parse(data, cursor)) {
            return false;
        }
        cursor += ConditionVolumeField.BYTE_LENGTH;
        if (!orderReleaseDate.parse(data, cursor)) {
            return false;
        }
        cursor += OrderReleaseDateField.BYTE_LENGTH;
        if (!orderReleaseTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrderReleaseTimeField.BYTE_LENGTH;
        if (!lastOrderUpdateDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastOrderUpdateDateField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        return timeStamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = orderNumber.encode(data, cursor);
        cursor = orderEntryDate.encode(data, cursor);
        cursor = orderStatus.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = matchedVolume.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = originalPriceType.encode(data, cursor);
        cursor = orderLifetime.encode(data, cursor);
        cursor = specialConditions.encode(data, cursor);
        cursor = conditionVolume.encode(data, cursor);
        cursor = orderReleaseDate.encode(data, cursor);
        cursor = orderReleaseTime.encode(data, cursor);
        cursor = lastOrderUpdateDate.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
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
            case "OrderNumber" -> Optional.of(orderNumber);
            case "OrderEntryDate" -> Optional.of(orderEntryDate);
            case "OrderStatus" -> Optional.of(orderStatus);
            case "Side" -> Optional.of(side);
            case "Volume" -> Optional.of(volume);
            case "MatchedVolume" -> Optional.of(matchedVolume);
            case "Price" -> Optional.of(price);
            case "OriginalPriceType" -> Optional.of(originalPriceType);
            case "OrderLifetime" -> Optional.of(orderLifetime);
            case "SpecialConditions" -> Optional.of(specialConditions);
            case "ConditionVolume" -> Optional.of(conditionVolume);
            case "OrderReleaseDate" -> Optional.of(orderReleaseDate);
            case "OrderReleaseTime" -> Optional.of(orderReleaseTime);
            case "LastOrderUpdateDate" -> Optional.of(lastOrderUpdateDate);
            case "OrderType" -> Optional.of(orderType);
            case "TimeStamp" -> Optional.of(timeStamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderMessage message)) {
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
        if (!(other instanceof OrderMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
