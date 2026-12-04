package omi.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.InstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.PriceField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantityField;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.BuyingClearingData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.BuyingOwnerData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.IncomingMessagesHeader;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.SellingClearingData;
import omi.tmx.mx.solaorderentry.sail.v1_21.structs.SellingOwnerData;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * Represents the CrossEntry message from the SolaOrderEntry protocol.
 */
public final class CrossEntry implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 207;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Cross Entry";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 28, 1, 62, 5, 82, 5, 187, 20 };

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a group
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Number of contracts or shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final PriceField price = new PriceField();

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     */
    private final IncomingMessagesHeader incomingMessagesHeader = new IncomingMessagesHeader();

    /**
     * Clearing Data for the buying side, which OX: Cross Entry carries alongside the other side.
     */
    private final BuyingClearingData buyingClearingData = new BuyingClearingData();

    /**
     * Clearing Data for the selling side, which OX: Cross Entry carries alongside the other side.
     */
    private final SellingClearingData sellingClearingData = new SellingClearingData();

    /**
     * Owner Data for the buying side, which OX: Cross Entry carries alongside the other side.
     */
    private final BuyingOwnerData buyingOwnerData = new BuyingOwnerData();

    /**
     * Owner Data for the selling side, which OX: Cross Entry carries alongside the other side.
     */
    private final SellingOwnerData sellingOwnerData = new SellingOwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(incomingMessagesHeader.fields(), List.<Field>of(group), List.<Field>of(instrument), List.<Field>of(quantity), List.<Field>of(price), buyingClearingData.fields(), sellingClearingData.fields(), buyingOwnerData.fields(), sellingOwnerData.fields()).flatMap(List::stream).toList();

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
     * Number of contracts or shares
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * The guide states these fields once, as the Incoming Messages Header, for every business message a Participant sends. Message Type is read by the packet before the branch, so it is not repeated here.
     *
     * @return the IncomingMessagesHeader record
     */
    public IncomingMessagesHeader incomingMessagesHeader() {
        return incomingMessagesHeader;
    }

    /**
     * Clearing Data for the buying side, which OX: Cross Entry carries alongside the other side.
     *
     * @return the BuyingClearingData record
     */
    public BuyingClearingData buyingClearingData() {
        return buyingClearingData;
    }

    /**
     * Clearing Data for the selling side, which OX: Cross Entry carries alongside the other side.
     *
     * @return the SellingClearingData record
     */
    public SellingClearingData sellingClearingData() {
        return sellingClearingData;
    }

    /**
     * Owner Data for the buying side, which OX: Cross Entry carries alongside the other side.
     *
     * @return the BuyingOwnerData record
     */
    public BuyingOwnerData buyingOwnerData() {
        return buyingOwnerData;
    }

    /**
     * Owner Data for the selling side, which OX: Cross Entry carries alongside the other side.
     *
     * @return the SellingOwnerData record
     */
    public SellingOwnerData sellingOwnerData() {
        return sellingOwnerData;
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
        if (!incomingMessagesHeader.parseFrom(data, cursor, end - 185)) {
            return false;
        }
        cursor += incomingMessagesHeader.byteLength();
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrument.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!buyingClearingData.parseFrom(data, cursor, end - 140)) {
            return false;
        }
        cursor += buyingClearingData.byteLength();
        if (!sellingClearingData.parseFrom(data, cursor, end - 120)) {
            return false;
        }
        cursor += sellingClearingData.byteLength();
        if (!buyingOwnerData.parseFrom(data, cursor, end - 70)) {
            return false;
        }
        cursor += buyingOwnerData.byteLength();
        if (!sellingOwnerData.parseFrom(data, cursor, end - 20)) {
            return false;
        }
        cursor += sellingOwnerData.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = incomingMessagesHeader.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        if (buffer != null && buffer.length >= 29) {
            System.arraycopy(buffer, 28, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = buyingClearingData.encode(data, cursor);
        cursor = sellingClearingData.encode(data, cursor);
        cursor = buyingOwnerData.encode(data, cursor);
        cursor = sellingOwnerData.encode(data, cursor);
        if (buffer != null && buffer.length >= 207) {
            System.arraycopy(buffer, 187, data, cursor, 20); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 20, (byte) 0); // padding
        }
        cursor += 20;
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
        incomingMessagesHeader.clear();
        buyingClearingData.clear();
        sellingClearingData.clear();
        buyingOwnerData.clear();
        sellingOwnerData.clear();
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
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CrossEntry message)) {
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
        if (!(other instanceof CrossEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
