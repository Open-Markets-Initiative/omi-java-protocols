package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.CounterpartOrderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.CounterpartTraderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.InstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.OrderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.OrderTypeField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TraderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.VerbField;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.CounterpartOwnerData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OutgoingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the OversteppedOrderOrQuoteNotice message from the SolaOrderEntry protocol.
 */
public final class OversteppedOrderOrQuoteNotice implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 112;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Overstepped Order Or Quote Notice";

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a group
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     */
    private final VerbField verb = new VerbField();

    /**
     * Indicates the order type: O = Order Q = Quote
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     */
    private final CounterpartTraderIdField counterpartTraderId = new CounterpartTraderIdField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     */
    private final CounterpartOrderIdField counterpartOrderId = new CounterpartOrderIdField();

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final OutgoingMessagesHeader outgoingMessagesHeader = new OutgoingMessagesHeader();

    /**
     * Owner Data of the counterpart, which NO: Overstepped Order or Quote Notice carries.
     */
    private final CounterpartOwnerData counterpartOwnerData = new CounterpartOwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(outgoingMessagesHeader.fields(), List.<Field>of(group), List.<Field>of(instrument), List.<Field>of(verb), List.<Field>of(orderType), List.<Field>of(traderId), List.<Field>of(orderId), List.<Field>of(counterpartTraderId), List.<Field>of(counterpartOrderId), counterpartOwnerData.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a group
     *
     * @return the Instrument field
     */
    public InstrumentField instrument() {
        return instrument;
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the Verb field
     */
    public VerbField verb() {
        return verb;
    }

    /**
     * Indicates the order type: O = Order Q = Quote
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * @return the CounterpartTraderId field
     */
    public CounterpartTraderIdField counterpartTraderId() {
        return counterpartTraderId;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * @return the CounterpartOrderId field
     */
    public CounterpartOrderIdField counterpartOrderId() {
        return counterpartOrderId;
    }

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the OutgoingMessagesHeader record
     */
    public OutgoingMessagesHeader outgoingMessagesHeader() {
        return outgoingMessagesHeader;
    }

    /**
     * Owner Data of the counterpart, which NO: Overstepped Order or Quote Notice carries.
     *
     * @return the CounterpartOwnerData record
     */
    public CounterpartOwnerData counterpartOwnerData() {
        return counterpartOwnerData;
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
        if (!outgoingMessagesHeader.parseFrom(data, cursor, end - 90)) {
            return false;
        }
        cursor += outgoingMessagesHeader.byteLength();
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrument.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentField.BYTE_LENGTH;
        if (!verb.parse(data, cursor)) {
            return false;
        }
        cursor += VerbField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!counterpartTraderId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartTraderIdField.BYTE_LENGTH;
        if (!counterpartOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartOrderIdField.BYTE_LENGTH;
        return counterpartOwnerData.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = outgoingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        cursor = verb.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = counterpartTraderId.encode(data, cursor);
        cursor = counterpartOrderId.encode(data, cursor);
        cursor = counterpartOwnerData.encode(data, cursor);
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
        outgoingMessagesHeader.clear();
        counterpartOwnerData.clear();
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
            case "Group" -> Optional.of(group);
            case "Instrument" -> Optional.of(instrument);
            case "Verb" -> Optional.of(verb);
            case "OrderType" -> Optional.of(orderType);
            case "TraderId" -> Optional.of(traderId);
            case "OrderId" -> Optional.of(orderId);
            case "CounterpartTraderId" -> Optional.of(counterpartTraderId);
            case "CounterpartOrderId" -> Optional.of(counterpartOrderId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OversteppedOrderOrQuoteNotice message)) {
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
        if (!(other instanceof OversteppedOrderOrQuoteNotice message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
