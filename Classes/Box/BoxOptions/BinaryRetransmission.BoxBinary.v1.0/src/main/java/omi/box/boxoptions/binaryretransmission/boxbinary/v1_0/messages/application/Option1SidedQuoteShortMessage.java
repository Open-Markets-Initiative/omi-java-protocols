package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.CustomerSizeShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.NumberOfOrdersShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.PriceShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ProductIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.QuoteIndicatorBitfieldField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.SideField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.SizeShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.StatusField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the Option1SidedQuoteShortMessage message from the BinaryRetransmission protocol.
 *
 * <p>Option 1-Sided Quote Short</p>
 */
public final class Option1SidedQuoteShortMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'H';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Option 1 Sided Quote Short Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 6, 1 };

    /**
     * System-wide unique identifier for the instrument
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     */
    private final StatusField status = new StatusField();

    /**
     * Quote Indicator Bitfield, Bit 0 first
     */
    private final QuoteIndicatorBitfieldField quoteIndicatorBitfield = new QuoteIndicatorBitfieldField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * Best Price of the option (including Legging Price if any).
     */
    private final PriceShortField priceShort = new PriceShortField();

    /**
     * Number of option contracts represented at that Price.
     */
    private final SizeShortField sizeShort = new SizeShortField();

    /**
     * Number of option contracts represented by Public Customer orders on this side and at that Price.
     */
    private final CustomerSizeShortField customerSizeShort = new CustomerSizeShortField();

    /**
     * Number of orders present at that Price for the above Side.
     */
    private final NumberOfOrdersShortField numberOfOrdersShort = new NumberOfOrdersShortField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(productId, status, quoteIndicatorBitfield, side, priceShort, sizeShort, customerSizeShort, numberOfOrdersShort);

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
     * Defines the Trading state of the Instrument (refer to Section 5.4 for status definitions)
     *
     * @return the Status field
     */
    public StatusField status() {
        return status;
    }

    /**
     * Quote Indicator Bitfield, Bit 0 first
     *
     * @return the QuoteIndicatorBitfield field
     */
    public QuoteIndicatorBitfieldField quoteIndicatorBitfield() {
        return quoteIndicatorBitfield;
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
     * Best Price of the option (including Legging Price if any).
     *
     * @return the PriceShort field
     */
    public PriceShortField priceShort() {
        return priceShort;
    }

    /**
     * Number of option contracts represented at that Price.
     *
     * @return the SizeShort field
     */
    public SizeShortField sizeShort() {
        return sizeShort;
    }

    /**
     * Number of option contracts represented by Public Customer orders on this side and at that Price.
     *
     * @return the CustomerSizeShort field
     */
    public CustomerSizeShortField customerSizeShort() {
        return customerSizeShort;
    }

    /**
     * Number of orders present at that Price for the above Side.
     *
     * @return the NumberOfOrdersShort field
     */
    public NumberOfOrdersShortField numberOfOrdersShort() {
        return numberOfOrdersShort;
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
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!status.parse(data, cursor)) {
            return false;
        }
        cursor += StatusField.BYTE_LENGTH;
        if (!quoteIndicatorBitfield.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteIndicatorBitfieldField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!priceShort.parse(data, cursor)) {
            return false;
        }
        cursor += PriceShortField.BYTE_LENGTH;
        if (!sizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += SizeShortField.BYTE_LENGTH;
        if (!customerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += CustomerSizeShortField.BYTE_LENGTH;
        return numberOfOrdersShort.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = productId.encode(data, cursor);
        cursor = status.encode(data, cursor);
        cursor = quoteIndicatorBitfield.encode(data, cursor);
        if (buffer != null && buffer.length >= 7) {
            System.arraycopy(buffer, 6, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = side.encode(data, cursor);
        cursor = priceShort.encode(data, cursor);
        cursor = sizeShort.encode(data, cursor);
        cursor = customerSizeShort.encode(data, cursor);
        cursor = numberOfOrdersShort.encode(data, cursor);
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
            case "Status" -> Optional.of(status);
            case "QuoteIndicatorBitfield" -> Optional.of(quoteIndicatorBitfield);
            case "Side" -> Optional.of(side);
            case "PriceShort" -> Optional.of(priceShort);
            case "SizeShort" -> Optional.of(sizeShort);
            case "CustomerSizeShort" -> Optional.of(customerSizeShort);
            case "NumberOfOrdersShort" -> Optional.of(numberOfOrdersShort);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof Option1SidedQuoteShortMessage message)) {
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
        if (!(other instanceof Option1SidedQuoteShortMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
