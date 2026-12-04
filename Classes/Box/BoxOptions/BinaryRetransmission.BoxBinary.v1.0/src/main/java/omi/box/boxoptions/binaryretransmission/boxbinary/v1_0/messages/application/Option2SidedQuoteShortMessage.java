package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AskPriceShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AskPublicCustomerSizeShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AskSizeShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.BidPriceShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.BidPublicCustomerSizeShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.BidSizeShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.NumberOfAskOrdersShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.NumberOfBidOrdersShortField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ProductIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.QuoteIndicatorBitfieldField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.StatusField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the Option2SidedQuoteShortMessage message from the BinaryRetransmission protocol.
 *
 * <p>Option 2-Sided Quote - Short</p>
 */
public final class Option2SidedQuoteShortMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '4';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Option 2 Sided Quote Short Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 6, 2 };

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
     * Best Bid price for the option instrument (including Legging Price)
     */
    private final BidPriceShortField bidPriceShort = new BidPriceShortField();

    /**
     * Aggregate size of contracts available at this Bid Price
     */
    private final BidSizeShortField bidSizeShort = new BidSizeShortField();

    /**
     * Aggregate size of Public Customer contracts at this Bid Price
     */
    private final BidPublicCustomerSizeShortField bidPublicCustomerSizeShort = new BidPublicCustomerSizeShortField();

    /**
     * Number of Bid orders at this Bid Price
     */
    private final NumberOfBidOrdersShortField numberOfBidOrdersShort = new NumberOfBidOrdersShortField();

    /**
     * Best Ask price for the option instrument (including Legging Price)
     */
    private final AskPriceShortField askPriceShort = new AskPriceShortField();

    /**
     * Aggregate size of contracts available at this Ask Price
     */
    private final AskSizeShortField askSizeShort = new AskSizeShortField();

    /**
     * Aggregate size of Public Customer contracts at this Ask Price
     */
    private final AskPublicCustomerSizeShortField askPublicCustomerSizeShort = new AskPublicCustomerSizeShortField();

    /**
     * Number of Ask orders at this Ask Price
     */
    private final NumberOfAskOrdersShortField numberOfAskOrdersShort = new NumberOfAskOrdersShortField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(productId, status, quoteIndicatorBitfield, bidPriceShort, bidSizeShort, bidPublicCustomerSizeShort, numberOfBidOrdersShort, askPriceShort, askSizeShort, askPublicCustomerSizeShort, numberOfAskOrdersShort);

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
     * Best Bid price for the option instrument (including Legging Price)
     *
     * @return the BidPriceShort field
     */
    public BidPriceShortField bidPriceShort() {
        return bidPriceShort;
    }

    /**
     * Aggregate size of contracts available at this Bid Price
     *
     * @return the BidSizeShort field
     */
    public BidSizeShortField bidSizeShort() {
        return bidSizeShort;
    }

    /**
     * Aggregate size of Public Customer contracts at this Bid Price
     *
     * @return the BidPublicCustomerSizeShort field
     */
    public BidPublicCustomerSizeShortField bidPublicCustomerSizeShort() {
        return bidPublicCustomerSizeShort;
    }

    /**
     * Number of Bid orders at this Bid Price
     *
     * @return the NumberOfBidOrdersShort field
     */
    public NumberOfBidOrdersShortField numberOfBidOrdersShort() {
        return numberOfBidOrdersShort;
    }

    /**
     * Best Ask price for the option instrument (including Legging Price)
     *
     * @return the AskPriceShort field
     */
    public AskPriceShortField askPriceShort() {
        return askPriceShort;
    }

    /**
     * Aggregate size of contracts available at this Ask Price
     *
     * @return the AskSizeShort field
     */
    public AskSizeShortField askSizeShort() {
        return askSizeShort;
    }

    /**
     * Aggregate size of Public Customer contracts at this Ask Price
     *
     * @return the AskPublicCustomerSizeShort field
     */
    public AskPublicCustomerSizeShortField askPublicCustomerSizeShort() {
        return askPublicCustomerSizeShort;
    }

    /**
     * Number of Ask orders at this Ask Price
     *
     * @return the NumberOfAskOrdersShort field
     */
    public NumberOfAskOrdersShortField numberOfAskOrdersShort() {
        return numberOfAskOrdersShort;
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
        cursor += 2; // padding
        if (!bidPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceShortField.BYTE_LENGTH;
        if (!bidSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeShortField.BYTE_LENGTH;
        if (!bidPublicCustomerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidPublicCustomerSizeShortField.BYTE_LENGTH;
        if (!numberOfBidOrdersShort.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfBidOrdersShortField.BYTE_LENGTH;
        if (!askPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceShortField.BYTE_LENGTH;
        if (!askSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeShortField.BYTE_LENGTH;
        if (!askPublicCustomerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += AskPublicCustomerSizeShortField.BYTE_LENGTH;
        return numberOfAskOrdersShort.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = productId.encode(data, cursor);
        cursor = status.encode(data, cursor);
        cursor = quoteIndicatorBitfield.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 6, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = bidPriceShort.encode(data, cursor);
        cursor = bidSizeShort.encode(data, cursor);
        cursor = bidPublicCustomerSizeShort.encode(data, cursor);
        cursor = numberOfBidOrdersShort.encode(data, cursor);
        cursor = askPriceShort.encode(data, cursor);
        cursor = askSizeShort.encode(data, cursor);
        cursor = askPublicCustomerSizeShort.encode(data, cursor);
        cursor = numberOfAskOrdersShort.encode(data, cursor);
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
            case "BidPriceShort" -> Optional.of(bidPriceShort);
            case "BidSizeShort" -> Optional.of(bidSizeShort);
            case "BidPublicCustomerSizeShort" -> Optional.of(bidPublicCustomerSizeShort);
            case "NumberOfBidOrdersShort" -> Optional.of(numberOfBidOrdersShort);
            case "AskPriceShort" -> Optional.of(askPriceShort);
            case "AskSizeShort" -> Optional.of(askSizeShort);
            case "AskPublicCustomerSizeShort" -> Optional.of(askPublicCustomerSizeShort);
            case "NumberOfAskOrdersShort" -> Optional.of(numberOfAskOrdersShort);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof Option2SidedQuoteShortMessage message)) {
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
        if (!(other instanceof Option2SidedQuoteShortMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
