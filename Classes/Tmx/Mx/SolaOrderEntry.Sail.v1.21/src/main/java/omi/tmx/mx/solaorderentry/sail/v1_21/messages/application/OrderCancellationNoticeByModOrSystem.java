package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.AssignedPriceField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.InstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.OrderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.OriginalOrderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantityField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.StatusField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.TraderIdField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.VerbSideField;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.ClearingData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OutgoingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.OwnerData;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the OrderCancellationNoticeByModOrSystem message from the SolaOrderEntry protocol.
 *
 * <p>This triggered message is sent by the Exchange to report the cancellation of an order by the MOD or by the System. This message has the same number of bytes and format as the KE: Order Acknowledgement, KM: Order Modification Acknowledgement and KZ: Order Cancellation Acknowledgement messages.</p>
 */
public final class OrderCancellationNoticeByModOrSystem implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 148;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Cancellation Notice By Mod Or System";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 79, 5, 142, 6 };

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a group
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Provides the outcome reserved for the order that is the subject of the entry, modification, or cancellation: ‘ ’ = Put in the order book (having possibly been partially executed) A = Cancelled by the Trader C = Eliminated by the Circuit Breaker E = Order eliminated by the system F = Eliminated due to Wash Trade Prevention G = Cancelled by the Firm Supervisor (User Global Cancel) I = Eliminated on Participant disconnection M = Eliminated by MOD N = Eliminated due to Wash Trade Prevention in non-trading state Q = Eliminated due to Wash Trade Prevention against quote S = Put in the order book as Stop order T = Eliminated due to trade limit exceeded U = Eliminated due to unpriced leg W = Cancel pending X = Order executed in full (or partially and the remaining part could not be put in the order book) (FAK)
     */
    private final StatusField status = new StatusField();

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     */
    private final VerbSideField verbSide = new VerbSideField();

    /**
     * Number of contracts or shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price assigned by the system
     */
    private final AssignedPriceField assignedPrice = new AssignedPriceField();

    /**
     * First Order ID assigned to the order by the system
     */
    private final OriginalOrderIdField originalOrderId = new OriginalOrderIdField();

    /**
     * The guide states these fields once, as the Outgoing Messages Header, for every business message the Exchange sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final OutgoingMessagesHeader outgoingMessagesHeader = new OutgoingMessagesHeader();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingData clearingData = new ClearingData();

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     */
    private final OwnerData ownerData = new OwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(outgoingMessagesHeader.fields(), List.<Field>of(group), List.<Field>of(instrument), List.<Field>of(traderId), List.<Field>of(orderId), List.<Field>of(status), List.<Field>of(verbSide), List.<Field>of(quantity), List.<Field>of(assignedPrice), clearingData.fields(), ownerData.fields(), List.<Field>of(originalOrderId)).flatMap(List::stream).toList();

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
     * Provides the outcome reserved for the order that is the subject of the entry, modification, or cancellation: ‘ ’ = Put in the order book (having possibly been partially executed) A = Cancelled by the Trader C = Eliminated by the Circuit Breaker E = Order eliminated by the system F = Eliminated due to Wash Trade Prevention G = Cancelled by the Firm Supervisor (User Global Cancel) I = Eliminated on Participant disconnection M = Eliminated by MOD N = Eliminated due to Wash Trade Prevention in non-trading state Q = Eliminated due to Wash Trade Prevention against quote S = Put in the order book as Stop order T = Eliminated due to trade limit exceeded U = Eliminated due to unpriced leg W = Cancel pending X = Order executed in full (or partially and the remaining part could not be put in the order book) (FAK)
     *
     * @return the Status field
     */
    public StatusField status() {
        return status;
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the VerbSide field
     */
    public VerbSideField verbSide() {
        return verbSide;
    }

    /**
     * Number of contracts or shares
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Price assigned by the system
     *
     * @return the AssignedPrice field
     */
    public AssignedPriceField assignedPrice() {
        return assignedPrice;
    }

    /**
     * First Order ID assigned to the order by the system
     *
     * @return the OriginalOrderId field
     */
    public OriginalOrderIdField originalOrderId() {
        return originalOrderId;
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
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the ClearingData record
     */
    public ClearingData clearingData() {
        return clearingData;
    }

    /**
     * The guide states this field once, as Owner Data, for every message that carries it.
     *
     * @return the OwnerData record
     */
    public OwnerData ownerData() {
        return ownerData;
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
        return PADDING.clone();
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
        if (!outgoingMessagesHeader.parseFrom(data, cursor, end - 126)) {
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
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!status.parse(data, cursor)) {
            return false;
        }
        cursor += StatusField.BYTE_LENGTH;
        if (!verbSide.parse(data, cursor)) {
            return false;
        }
        cursor += VerbSideField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!assignedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AssignedPriceField.BYTE_LENGTH;
        if (!clearingData.parseFrom(data, cursor, end - 64)) {
            return false;
        }
        cursor += clearingData.byteLength();
        if (!ownerData.parseFrom(data, cursor, end - 14)) {
            return false;
        }
        cursor += ownerData.byteLength();
        if (!originalOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalOrderIdField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = outgoingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = status.encode(data, cursor);
        cursor = verbSide.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = assignedPrice.encode(data, cursor);
        cursor = clearingData.encode(data, cursor);
        cursor = ownerData.encode(data, cursor);
        cursor = originalOrderId.encode(data, cursor);
        if (buffer != null && buffer.length >= 148) {
            System.arraycopy(buffer, 142, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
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
        clearingData.clear();
        ownerData.clear();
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
            case "TraderId" -> Optional.of(traderId);
            case "OrderId" -> Optional.of(orderId);
            case "Status" -> Optional.of(status);
            case "VerbSide" -> Optional.of(verbSide);
            case "Quantity" -> Optional.of(quantity);
            case "AssignedPrice" -> Optional.of(assignedPrice);
            case "OriginalOrderId" -> Optional.of(originalOrderId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderCancellationNoticeByModOrSystem message)) {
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
        if (!(other instanceof OrderCancellationNoticeByModOrSystem message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
