package omi.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.BuySellField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.FillerStringField3;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.OrderBookPositionField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.OrderIdField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.PriceField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.T1Field;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.T2Field;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.T3Field;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.TimeOfEventField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.TradableInstrumentIdField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.TradingVenueField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.fields.VolumeField;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.types.Field;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.types.Message;
import omi.lme.lmeselect.level3retransmission.lmesource.v4_18.types.PrintOptions;

/**
 * Represents the OrderAddMessage message from the Level3Retransmission protocol.
 *
 * <p>Generated when an order is placed in the order book. An incoming, aggressing order that matches against one or more resting orders is not published as an Order Add unless it has residual volume after matching. For orders submitted during Pre-Open and reloaded GTC and GTD orders the TimeOfEvent reflects the uncrossing event time at market open.</p>
 */
public final class OrderAddMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Add Message";

    /**
     * Trading venue.
     */
    private final TradingVenueField tradingVenue = new TradingVenueField();

    /**
     * Time of event.
     */
    private final TimeOfEventField timeOfEvent = new TimeOfEventField();

    /**
     * The time of the order request from the LMEselect gateway. Null for reloaded GTC and GTD, stop loss and speedbump orders.
     */
    private final T1Field t1 = new T1Field();

    /**
     * The time when LMEselect captured the order request. Null for reloaded GTC and GTD, stop loss and speedbump orders.
     */
    private final T2Field t2 = new T2Field();

    /**
     * The time when LMEselect published this order request to LMEsource. Null for reloaded GTC and GTD, stop loss and speedbump orders. The specification types this field Unit64, a typo for Uint64; the stated length of eight bytes agrees.
     */
    private final T3Field t3 = new T3Field();

    /**
     * Tradable Instrument ID.
     */
    private final TradableInstrumentIdField tradableInstrumentId = new TradableInstrumentIdField();

    /**
     * Order ID assigned by LMEselect.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Side of order. Null for a two sided quote.
     */
    private final BuySellField buySell = new BuySellField();

    /**
     * Amended delta quantity.
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Price of order, in implicit six decimal place format.
     */
    private final PriceField price = new PriceField();

    /**
     * Relative order position within this side of the order book based upon price and time priority.
     */
    private final OrderBookPositionField orderBookPosition = new OrderBookPositionField();

    /**
     * Filler.
     */
    private final FillerStringField3 fillerString = new FillerStringField3();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(tradingVenue, timeOfEvent, t1, t2, t3, tradableInstrumentId, orderId, buySell, volume, price, orderBookPosition, fillerString);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Trading venue.
     *
     * @return the TradingVenue field
     */
    public TradingVenueField tradingVenue() {
        return tradingVenue;
    }

    /**
     * Time of event.
     *
     * @return the TimeOfEvent field
     */
    public TimeOfEventField timeOfEvent() {
        return timeOfEvent;
    }

    /**
     * The time of the order request from the LMEselect gateway. Null for reloaded GTC and GTD, stop loss and speedbump orders.
     *
     * @return the T1 field
     */
    public T1Field t1() {
        return t1;
    }

    /**
     * The time when LMEselect captured the order request. Null for reloaded GTC and GTD, stop loss and speedbump orders.
     *
     * @return the T2 field
     */
    public T2Field t2() {
        return t2;
    }

    /**
     * The time when LMEselect published this order request to LMEsource. Null for reloaded GTC and GTD, stop loss and speedbump orders. The specification types this field Unit64, a typo for Uint64; the stated length of eight bytes agrees.
     *
     * @return the T3 field
     */
    public T3Field t3() {
        return t3;
    }

    /**
     * Tradable Instrument ID.
     *
     * @return the TradableInstrumentId field
     */
    public TradableInstrumentIdField tradableInstrumentId() {
        return tradableInstrumentId;
    }

    /**
     * Order ID assigned by LMEselect.
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Side of order. Null for a two sided quote.
     *
     * @return the BuySell field
     */
    public BuySellField buySell() {
        return buySell;
    }

    /**
     * Amended delta quantity.
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Price of order, in implicit six decimal place format.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Relative order position within this side of the order book based upon price and time priority.
     *
     * @return the OrderBookPosition field
     */
    public OrderBookPositionField orderBookPosition() {
        return orderBookPosition;
    }

    /**
     * Filler.
     *
     * @return the FillerString field
     */
    public FillerStringField3 fillerString() {
        return fillerString;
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
        return Optional.ofNullable(timeOfEvent.value());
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
        if (!tradingVenue.parse(data, cursor)) {
            return false;
        }
        cursor += TradingVenueField.BYTE_LENGTH;
        if (!timeOfEvent.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOfEventField.BYTE_LENGTH;
        if (!t1.parse(data, cursor)) {
            return false;
        }
        cursor += T1Field.BYTE_LENGTH;
        if (!t2.parse(data, cursor)) {
            return false;
        }
        cursor += T2Field.BYTE_LENGTH;
        if (!t3.parse(data, cursor)) {
            return false;
        }
        cursor += T3Field.BYTE_LENGTH;
        if (!tradableInstrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += TradableInstrumentIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!buySell.parse(data, cursor)) {
            return false;
        }
        cursor += BuySellField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderBookPosition.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookPositionField.BYTE_LENGTH;
        return fillerString.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = tradingVenue.encode(data, cursor);
        cursor = timeOfEvent.encode(data, cursor);
        cursor = t1.encode(data, cursor);
        cursor = t2.encode(data, cursor);
        cursor = t3.encode(data, cursor);
        cursor = tradableInstrumentId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = buySell.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderBookPosition.encode(data, cursor);
        cursor = fillerString.encode(data, cursor);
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
            case "TradingVenue" -> Optional.of(tradingVenue);
            case "TimeOfEvent" -> Optional.of(timeOfEvent);
            case "T1" -> Optional.of(t1);
            case "T2" -> Optional.of(t2);
            case "T3" -> Optional.of(t3);
            case "TradableInstrumentId" -> Optional.of(tradableInstrumentId);
            case "OrderId" -> Optional.of(orderId);
            case "BuySell" -> Optional.of(buySell);
            case "Volume" -> Optional.of(volume);
            case "Price" -> Optional.of(price);
            case "OrderBookPosition" -> Optional.of(orderBookPosition);
            case "FillerString" -> Optional.of(fillerString);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAddMessage message)) {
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
        if (!(other instanceof OrderAddMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
