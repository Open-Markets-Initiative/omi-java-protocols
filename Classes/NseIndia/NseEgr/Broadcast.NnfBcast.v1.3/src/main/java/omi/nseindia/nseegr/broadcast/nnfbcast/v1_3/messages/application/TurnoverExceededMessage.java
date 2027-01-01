package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BrokerCodeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.CounterBrokerCodeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.FinalField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TradeNumberField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TradePriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TradeVolumeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.WarningTypeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.structs.SecInfo;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Field;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Message;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.PrintOptions;

/**
 * Represents the TurnoverExceededMessage message from the Broadcast protocol.
 *
 * <p>Sent when a broker turnover is about to exceed or has already exceeded the limit, deactivating the broker</p>
 */
public final class TurnoverExceededMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Turnover Exceeded Message";

    /**
     * Broker code who is about to exceed or has already exceeded the turnover limit.
     */
    private final BrokerCodeField brokerCode = new BrokerCodeField();

    /**
     * Not in use.
     */
    private final CounterBrokerCodeField counterBrokerCode = new CounterBrokerCodeField();

    /**
     * One if the turnover limit is about to be exceeded, two if it is exceeded and the broker is deactivated.
     */
    private final WarningTypeField warningType = new WarningTypeField();

    /**
     * Trade number in which the broker has last traded.
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * Price of the trade.
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Trade quantity of the trade.
     */
    private final TradeVolumeField tradeVolume = new TradeVolumeField();

    /**
     * Whether it is the final auction trade.
     */
    private final FinalField finalValue = new FinalField();

    /**
     * SEC_INFO
     */
    private final SecInfo secInfo = new SecInfo();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(brokerCode), List.<Field>of(counterBrokerCode), List.<Field>of(warningType), secInfo.fields(), List.<Field>of(tradeNumber), List.<Field>of(tradePrice), List.<Field>of(tradeVolume), List.<Field>of(finalValue)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Broker code who is about to exceed or has already exceeded the turnover limit.
     *
     * @return the BrokerCode field
     */
    public BrokerCodeField brokerCode() {
        return brokerCode;
    }

    /**
     * Not in use.
     *
     * @return the CounterBrokerCode field
     */
    public CounterBrokerCodeField counterBrokerCode() {
        return counterBrokerCode;
    }

    /**
     * One if the turnover limit is about to be exceeded, two if it is exceeded and the broker is deactivated.
     *
     * @return the WarningType field
     */
    public WarningTypeField warningType() {
        return warningType;
    }

    /**
     * Trade number in which the broker has last traded.
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * Price of the trade.
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Trade quantity of the trade.
     *
     * @return the TradeVolume field
     */
    public TradeVolumeField tradeVolume() {
        return tradeVolume;
    }

    /**
     * Whether it is the final auction trade.
     *
     * @return the Final field
     */
    public FinalField finalValue() {
        return finalValue;
    }

    /**
     * SEC_INFO
     *
     * @return the SecInfo record
     */
    public SecInfo secInfo() {
        return secInfo;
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
        if (!brokerCode.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerCodeField.BYTE_LENGTH;
        if (!counterBrokerCode.parse(data, cursor)) {
            return false;
        }
        cursor += CounterBrokerCodeField.BYTE_LENGTH;
        if (!warningType.parse(data, cursor)) {
            return false;
        }
        cursor += WarningTypeField.BYTE_LENGTH;
        if (!secInfo.parseFrom(data, cursor, end - 13)) {
            return false;
        }
        cursor += secInfo.byteLength();
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        if (!tradeVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradeVolumeField.BYTE_LENGTH;
        return finalValue.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = brokerCode.encode(data, cursor);
        cursor = counterBrokerCode.encode(data, cursor);
        cursor = warningType.encode(data, cursor);
        cursor = secInfo.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = tradeVolume.encode(data, cursor);
        cursor = finalValue.encode(data, cursor);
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
        secInfo.clear();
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
            case "BrokerCode" -> Optional.of(brokerCode);
            case "CounterBrokerCode" -> Optional.of(counterBrokerCode);
            case "WarningType" -> Optional.of(warningType);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "TradePrice" -> Optional.of(tradePrice);
            case "TradeVolume" -> Optional.of(tradeVolume);
            case "Final" -> Optional.of(finalValue);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TurnoverExceededMessage message)) {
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
        if (!(other instanceof TurnoverExceededMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
