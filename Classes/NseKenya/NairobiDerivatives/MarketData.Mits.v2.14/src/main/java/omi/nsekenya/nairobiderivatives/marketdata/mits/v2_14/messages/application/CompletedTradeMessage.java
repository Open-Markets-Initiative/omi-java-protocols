package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.ChangeField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.ClosingPriceField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.DayVolumeField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.HighField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.LowField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.OpenInterestField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.OpenPriceField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.PreviousClosingPriceField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.PriceField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.QuantityDField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.SequenceNumberField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.TradeTypeField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.fields.VwapField;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.OrderContract;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.structs.TradeDate;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Field;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.Message;
import omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.types.PrintOptions;

/**
 * Represents the CompletedTradeMessage message from the MarketData protocol.
 *
 * <p>Sent when an order has been matched or trading has occurred between two parties.</p>
 */
public final class CompletedTradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = ':';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 156;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Completed Trade Message";

    /**
     * Sequence number
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Price of on the traded order.
     */
    private final PriceField price = new PriceField();

    /**
     * The quantity on the traded order.
     */
    private final QuantityDField quantityD = new QuantityDField();

    /**
     * Trade price when the market opens.
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Previous day closing price.
     */
    private final PreviousClosingPriceField previousClosingPrice = new PreviousClosingPriceField();

    /**
     * Last traded price at the end of day when the market closes.
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Change In Percentage From Previous day Closing Price.
     */
    private final ChangeField change = new ChangeField();

    /**
     * Market capitalization per security.
     */
    private final OpenInterestField openInterest = new OpenInterestField();

    /**
     * Low price for a security.
     */
    private final LowField low = new LowField();

    /**
     * High price for security.
     */
    private final HighField high = new HighField();

    /**
     * Total trades that have occurred.
     */
    private final DayVolumeField dayVolume = new DayVolumeField();

    /**
     * Total price divided by total volume.
     */
    private final VwapField vwap = new VwapField();

    /**
     * Specifies the type of trade that took place.
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * Order Contract
     */
    private final OrderContract orderContract = new OrderContract();

    /**
     * Trade Date
     */
    private final TradeDate tradeDate = new TradeDate();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(orderContract.fields(), List.<Field>of(sequenceNumber), List.<Field>of(price), List.<Field>of(quantityD), List.<Field>of(openPrice), List.<Field>of(previousClosingPrice), List.<Field>of(closingPrice), List.<Field>of(change), List.<Field>of(openInterest), List.<Field>of(low), List.<Field>of(high), List.<Field>of(dayVolume), List.<Field>of(vwap), List.<Field>of(tradeType), tradeDate.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sequence number
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Price of on the traded order.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * The quantity on the traded order.
     *
     * @return the QuantityD field
     */
    public QuantityDField quantityD() {
        return quantityD;
    }

    /**
     * Trade price when the market opens.
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Previous day closing price.
     *
     * @return the PreviousClosingPrice field
     */
    public PreviousClosingPriceField previousClosingPrice() {
        return previousClosingPrice;
    }

    /**
     * Last traded price at the end of day when the market closes.
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Change In Percentage From Previous day Closing Price.
     *
     * @return the Change field
     */
    public ChangeField change() {
        return change;
    }

    /**
     * Market capitalization per security.
     *
     * @return the OpenInterest field
     */
    public OpenInterestField openInterest() {
        return openInterest;
    }

    /**
     * Low price for a security.
     *
     * @return the Low field
     */
    public LowField low() {
        return low;
    }

    /**
     * High price for security.
     *
     * @return the High field
     */
    public HighField high() {
        return high;
    }

    /**
     * Total trades that have occurred.
     *
     * @return the DayVolume field
     */
    public DayVolumeField dayVolume() {
        return dayVolume;
    }

    /**
     * Total price divided by total volume.
     *
     * @return the Vwap field
     */
    public VwapField vwap() {
        return vwap;
    }

    /**
     * Specifies the type of trade that took place.
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * Order Contract
     *
     * @return the OrderContract record
     */
    public OrderContract orderContract() {
        return orderContract;
    }

    /**
     * Trade Date
     *
     * @return the TradeDate record
     */
    public TradeDate tradeDate() {
        return tradeDate;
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
        if (!orderContract.parseFrom(data, cursor, end - 108)) {
            return false;
        }
        cursor += orderContract.byteLength();
        if (!sequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!quantityD.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityDField.BYTE_LENGTH;
        if (!openPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceField.BYTE_LENGTH;
        if (!previousClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousClosingPriceField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!change.parse(data, cursor)) {
            return false;
        }
        cursor += ChangeField.BYTE_LENGTH;
        if (!openInterest.parse(data, cursor)) {
            return false;
        }
        cursor += OpenInterestField.BYTE_LENGTH;
        if (!low.parse(data, cursor)) {
            return false;
        }
        cursor += LowField.BYTE_LENGTH;
        if (!high.parse(data, cursor)) {
            return false;
        }
        cursor += HighField.BYTE_LENGTH;
        if (!dayVolume.parse(data, cursor)) {
            return false;
        }
        cursor += DayVolumeField.BYTE_LENGTH;
        if (!vwap.parse(data, cursor)) {
            return false;
        }
        cursor += VwapField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;
        return tradeDate.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderContract.encode(data, cursor);
        cursor = sequenceNumber.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = quantityD.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = previousClosingPrice.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = change.encode(data, cursor);
        cursor = openInterest.encode(data, cursor);
        cursor = low.encode(data, cursor);
        cursor = high.encode(data, cursor);
        cursor = dayVolume.encode(data, cursor);
        cursor = vwap.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        cursor = tradeDate.encode(data, cursor);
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
        orderContract.clear();
        tradeDate.clear();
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
            case "SequenceNumber" -> Optional.of(sequenceNumber);
            case "Price" -> Optional.of(price);
            case "QuantityD" -> Optional.of(quantityD);
            case "OpenPrice" -> Optional.of(openPrice);
            case "PreviousClosingPrice" -> Optional.of(previousClosingPrice);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "Change" -> Optional.of(change);
            case "OpenInterest" -> Optional.of(openInterest);
            case "Low" -> Optional.of(low);
            case "High" -> Optional.of(high);
            case "DayVolume" -> Optional.of(dayVolume);
            case "Vwap" -> Optional.of(vwap);
            case "TradeType" -> Optional.of(tradeType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CompletedTradeMessage message)) {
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
        if (!(other instanceof CompletedTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
