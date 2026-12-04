package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.AskSizeLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.BidSizeLongField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.MarketOnOpeningAskSizeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.MarketOnOpeningBidSizeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.OpeningPriceBitFieldField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.OpeningPriceField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.ProductIdField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.PublicCustomerAskSizeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.PublicCustomerBidSizeField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.StatusField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.TotalNumberOfAskOrdersField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields.TotalNumberOfBidOrdersField;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Represents the OptionOpeningPriceMessage message from the BinaryRetransmission protocol.
 *
 * <p>This message is used to disseminate the Opening Price on an Option instrument.</p>
 */
public final class OptionOpeningPriceMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = ':';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Option Opening Price Message";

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
     * Opening Price Bit field (58), Bit 0 first
     */
    private final OpeningPriceBitFieldField openingPriceBitField = new OpeningPriceBitFieldField();

    /**
     * Opening Price for the above Option Instrument
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * Total Bid Size eligible to trade at the Opening Price
     */
    private final BidSizeLongField bidSizeLong = new BidSizeLongField();

    /**
     * Total Public Customer Bid Size eligible to trade at the Opening Price
     */
    private final PublicCustomerBidSizeField publicCustomerBidSize = new PublicCustomerBidSizeField();

    /**
     * Total MOO (Market on Opening) Bid Size eligible to trade at the Opening Price
     */
    private final MarketOnOpeningBidSizeField marketOnOpeningBidSize = new MarketOnOpeningBidSizeField();

    /**
     * Total Number of orders on the Bid side eligible to trade at the Opening Price
     */
    private final TotalNumberOfBidOrdersField totalNumberOfBidOrders = new TotalNumberOfBidOrdersField();

    /**
     * Total Ask Size eligible to trade at the Opening Price
     */
    private final AskSizeLongField askSizeLong = new AskSizeLongField();

    /**
     * Total Public Customer Ask Size eligible to trade at the Opening Price
     */
    private final PublicCustomerAskSizeField publicCustomerAskSize = new PublicCustomerAskSizeField();

    /**
     * Total MOO (Market on Opening) Ask Size eligible to trade at the Opening Price
     */
    private final MarketOnOpeningAskSizeField marketOnOpeningAskSize = new MarketOnOpeningAskSizeField();

    /**
     * Total Number of orders on the Ask side eligible to trade at the Opening Price
     */
    private final TotalNumberOfAskOrdersField totalNumberOfAskOrders = new TotalNumberOfAskOrdersField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(productId, status, openingPriceBitField, openingPrice, bidSizeLong, publicCustomerBidSize, marketOnOpeningBidSize, totalNumberOfBidOrders, askSizeLong, publicCustomerAskSize, marketOnOpeningAskSize, totalNumberOfAskOrders);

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
     * Opening Price Bit field (58), Bit 0 first
     *
     * @return the OpeningPriceBitField field
     */
    public OpeningPriceBitFieldField openingPriceBitField() {
        return openingPriceBitField;
    }

    /**
     * Opening Price for the above Option Instrument
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * Total Bid Size eligible to trade at the Opening Price
     *
     * @return the BidSizeLong field
     */
    public BidSizeLongField bidSizeLong() {
        return bidSizeLong;
    }

    /**
     * Total Public Customer Bid Size eligible to trade at the Opening Price
     *
     * @return the PublicCustomerBidSize field
     */
    public PublicCustomerBidSizeField publicCustomerBidSize() {
        return publicCustomerBidSize;
    }

    /**
     * Total MOO (Market on Opening) Bid Size eligible to trade at the Opening Price
     *
     * @return the MarketOnOpeningBidSize field
     */
    public MarketOnOpeningBidSizeField marketOnOpeningBidSize() {
        return marketOnOpeningBidSize;
    }

    /**
     * Total Number of orders on the Bid side eligible to trade at the Opening Price
     *
     * @return the TotalNumberOfBidOrders field
     */
    public TotalNumberOfBidOrdersField totalNumberOfBidOrders() {
        return totalNumberOfBidOrders;
    }

    /**
     * Total Ask Size eligible to trade at the Opening Price
     *
     * @return the AskSizeLong field
     */
    public AskSizeLongField askSizeLong() {
        return askSizeLong;
    }

    /**
     * Total Public Customer Ask Size eligible to trade at the Opening Price
     *
     * @return the PublicCustomerAskSize field
     */
    public PublicCustomerAskSizeField publicCustomerAskSize() {
        return publicCustomerAskSize;
    }

    /**
     * Total MOO (Market on Opening) Ask Size eligible to trade at the Opening Price
     *
     * @return the MarketOnOpeningAskSize field
     */
    public MarketOnOpeningAskSizeField marketOnOpeningAskSize() {
        return marketOnOpeningAskSize;
    }

    /**
     * Total Number of orders on the Ask side eligible to trade at the Opening Price
     *
     * @return the TotalNumberOfAskOrders field
     */
    public TotalNumberOfAskOrdersField totalNumberOfAskOrders() {
        return totalNumberOfAskOrders;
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
        if (!openingPriceBitField.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceBitFieldField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!openingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceField.BYTE_LENGTH;
        if (!bidSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeLongField.BYTE_LENGTH;
        if (!publicCustomerBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += PublicCustomerBidSizeField.BYTE_LENGTH;
        if (!marketOnOpeningBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOnOpeningBidSizeField.BYTE_LENGTH;
        if (!totalNumberOfBidOrders.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfBidOrdersField.BYTE_LENGTH;
        if (!askSizeLong.parse(data, cursor)) {
            return false;
        }
        cursor += AskSizeLongField.BYTE_LENGTH;
        if (!publicCustomerAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += PublicCustomerAskSizeField.BYTE_LENGTH;
        if (!marketOnOpeningAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOnOpeningAskSizeField.BYTE_LENGTH;
        return totalNumberOfAskOrders.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = productId.encode(data, cursor);
        cursor = status.encode(data, cursor);
        cursor = openingPriceBitField.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 6, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = openingPrice.encode(data, cursor);
        cursor = bidSizeLong.encode(data, cursor);
        cursor = publicCustomerBidSize.encode(data, cursor);
        cursor = marketOnOpeningBidSize.encode(data, cursor);
        cursor = totalNumberOfBidOrders.encode(data, cursor);
        cursor = askSizeLong.encode(data, cursor);
        cursor = publicCustomerAskSize.encode(data, cursor);
        cursor = marketOnOpeningAskSize.encode(data, cursor);
        cursor = totalNumberOfAskOrders.encode(data, cursor);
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
            case "OpeningPriceBitField" -> Optional.of(openingPriceBitField);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "BidSizeLong" -> Optional.of(bidSizeLong);
            case "PublicCustomerBidSize" -> Optional.of(publicCustomerBidSize);
            case "MarketOnOpeningBidSize" -> Optional.of(marketOnOpeningBidSize);
            case "TotalNumberOfBidOrders" -> Optional.of(totalNumberOfBidOrders);
            case "AskSizeLong" -> Optional.of(askSizeLong);
            case "PublicCustomerAskSize" -> Optional.of(publicCustomerAskSize);
            case "MarketOnOpeningAskSize" -> Optional.of(marketOnOpeningAskSize);
            case "TotalNumberOfAskOrders" -> Optional.of(totalNumberOfAskOrders);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OptionOpeningPriceMessage message)) {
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
        if (!(other instanceof OptionOpeningPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
