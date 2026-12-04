package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AuctionIdOrOrderIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AuctionStatusField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.CustomerIndicatorField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.EndTimeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.FirmIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.PriceLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ProductIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.SideField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.SizeLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.TypeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the ComplexOrderExpositionMessage message from the BinaryRetransmission protocol.
 *
 * <p>Complex Order Exposition</p>
 */
public final class ComplexOrderExpositionMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'j';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Order Exposition Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 10, 5, 29, 9 };

    /**
     * System-wide unique identifier for the instrument
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Auction ID: Auction unique sequential number unique per ProductID and per trading day. Order ID: Exposed order unique sequential number unique per ProductID and per trading day.
     */
    private final AuctionIdOrOrderIdField auctionIdOrOrderId = new AuctionIdOrOrderIdField();

    /**
     * Defined the type of auction or exposition.
     */
    private final TypeField typeField = new TypeField();

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     */
    private final AuctionStatusField auctionStatus = new AuctionStatusField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * Best Price of the option or complex order instrument – including Implied or Legging.
     */
    private final PriceLongField priceLong = new PriceLongField();

    /**
     * Number of option (or complex order instrument) contracts represented at that Price.
     */
    private final SizeLongField sizeLong = new SizeLongField();

    /**
     * Identifies if Trade is a Public Customer
     */
    private final CustomerIndicatorField customerIndicator = new CustomerIndicatorField();

    /**
     * May optionally contains the Identification of the Firm whose order is being exposed; zero-filled for Messages (100 and 105)
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * Auction or Exposition End time in nanoseconds. Contains the number of nanoseconds from Epoch 1/1/1970, 00:00:00 UTC
     */
    private final EndTimeField endTime = new EndTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(productId, auctionIdOrOrderId, typeField, auctionStatus, side, priceLong, sizeLong, customerIndicator, firmId, endTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * System-wide unique identifier for the instrument
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Auction ID: Auction unique sequential number unique per ProductID and per trading day. Order ID: Exposed order unique sequential number unique per ProductID and per trading day.
     *
     * @return the AuctionIdOrOrderId field
     */
    public AuctionIdOrOrderIdField auctionIdOrOrderId() {
        return auctionIdOrOrderId;
    }

    /**
     * Defined the type of auction or exposition.
     *
     * @return the Type field
     */
    public TypeField typeField() {
        return typeField;
    }

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the AuctionStatus field
     */
    public AuctionStatusField auctionStatus() {
        return auctionStatus;
    }

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Best Price of the option or complex order instrument – including Implied or Legging.
     *
     * @return the PriceLong field
     */
    public PriceLongField priceLong() {
        return priceLong;
    }

    /**
     * Number of option (or complex order instrument) contracts represented at that Price.
     *
     * @return the SizeLong field
     */
    public SizeLongField sizeLong() {
        return sizeLong;
    }

    /**
     * Identifies if Trade is a Public Customer
     *
     * @return the CustomerIndicator field
     */
    public CustomerIndicatorField customerIndicator() {
        return customerIndicator;
    }

    /**
     * May optionally contains the Identification of the Firm whose order is being exposed; zero-filled for Messages (100 and 105)
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * Auction or Exposition End time in nanoseconds. Contains the number of nanoseconds from Epoch 1/1/1970, 00:00:00 UTC
     *
     * @return the EndTime field
     */
    public EndTimeField endTime() {
        return endTime;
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
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(endTime.value());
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
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!auctionIdOrOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdOrOrderIdField.BYTE_LENGTH;
        if (!typeField.parse(data, cursor)) {
            return false;
        }
        cursor += TypeField.BYTE_LENGTH;
        if (!auctionStatus.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionStatusField.BYTE_LENGTH;
        cursor += 5; // padding
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!priceLong.parse(data, cursor)) {
            return false;
        }
        cursor += PriceLongField.BYTE_LENGTH;
        if (!sizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += SizeLongField.BYTE_LENGTH;
        if (!customerIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += CustomerIndicatorField.BYTE_LENGTH;
        cursor += 9; // padding
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        return endTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = productId.encode(data, cursor);
        cursor = auctionIdOrOrderId.encode(data, cursor);
        cursor = typeField.encode(data, cursor);
        cursor = auctionStatus.encode(data, cursor);
        if (buffer != null && buffer.length >= 15) {
            System.arraycopy(buffer, 10, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
        cursor = side.encode(data, cursor);
        cursor = priceLong.encode(data, cursor);
        cursor = sizeLong.encode(data, cursor);
        cursor = customerIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 38) {
            System.arraycopy(buffer, 29, data, cursor, 9); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 9, (byte) 0); // padding
        }
        cursor += 9;
        cursor = firmId.encode(data, cursor);
        cursor = endTime.encode(data, cursor);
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
            case "ProductId" -> Optional.of(productId);
            case "AuctionIdOrOrderId" -> Optional.of(auctionIdOrOrderId);
            case "Type" -> Optional.of(typeField);
            case "AuctionStatus" -> Optional.of(auctionStatus);
            case "Side" -> Optional.of(side);
            case "PriceLong" -> Optional.of(priceLong);
            case "SizeLong" -> Optional.of(sizeLong);
            case "CustomerIndicator" -> Optional.of(customerIndicator);
            case "FirmId" -> Optional.of(firmId);
            case "EndTime" -> Optional.of(endTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexOrderExpositionMessage message)) {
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
        if (!(other instanceof ComplexOrderExpositionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
