package omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.BidConditionField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.BidPriceShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.BidPriorityCustomerSizeShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.BidSizeShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.NanosecondsField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.OfferConditionField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.OfferPriceShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.OfferPriorityCustomerSizeShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.OfferSizeShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.ProductIdField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Field;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.PrintOptions;

/**
 * Represents the SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage message from the TopOfMarket protocol.
 *
 * <p>This is the message format that will be used, in the refresh service and during trading hours, to disseminate both sides of the Sapphire Top of Market for options with low premiums and small aggregate Sapphire Best Bid or Offer (SBBO) size.</p>
 */
public final class SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'd';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Double Sided Top Of Market Best Bid Or Offer Compact Format Message";

    /**
     * Time at which this product is added/updated on Sapphire system today.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Sapphire best bid price at the time stated in Timestamp and side specified in Message Type
     */
    private final BidPriceShortField bidPriceShort = new BidPriceShortField();

    /**
     * Aggregate size at Sapphire best bid Price at the time stated in Timestamp and side specified in Message Type
     */
    private final BidSizeShortField bidSizeShort = new BidSizeShortField();

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Bid Price
     */
    private final BidPriorityCustomerSizeShortField bidPriorityCustomerSizeShort = new BidPriorityCustomerSizeShortField();

    /**
     * Bid Condition Values
     */
    private final BidConditionField bidCondition = new BidConditionField();

    /**
     * Sapphire best offer price at the time stated in Timestamp and side specified in Message Type
     */
    private final OfferPriceShortField offerPriceShort = new OfferPriceShortField();

    /**
     * Aggregate size at Sapphire best offer Price at the time stated in Timestamp and side specified in Message Type
     */
    private final OfferSizeShortField offerSizeShort = new OfferSizeShortField();

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Offer Price
     */
    private final OfferPriorityCustomerSizeShortField offerPriorityCustomerSizeShort = new OfferPriorityCustomerSizeShortField();

    /**
     * Offer Condition Values
     */
    private final OfferConditionField offerCondition = new OfferConditionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, productId, bidPriceShort, bidSizeShort, bidPriorityCustomerSizeShort, bidCondition, offerPriceShort, offerSizeShort, offerPriorityCustomerSizeShort, offerCondition);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time at which this product is added/updated on Sapphire system today.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Sapphire best bid price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the BidPriceShort field
     */
    public BidPriceShortField bidPriceShort() {
        return bidPriceShort;
    }

    /**
     * Aggregate size at Sapphire best bid Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the BidSizeShort field
     */
    public BidSizeShortField bidSizeShort() {
        return bidSizeShort;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Bid Price
     *
     * @return the BidPriorityCustomerSizeShort field
     */
    public BidPriorityCustomerSizeShortField bidPriorityCustomerSizeShort() {
        return bidPriorityCustomerSizeShort;
    }

    /**
     * Bid Condition Values
     *
     * @return the BidCondition field
     */
    public BidConditionField bidCondition() {
        return bidCondition;
    }

    /**
     * Sapphire best offer price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the OfferPriceShort field
     */
    public OfferPriceShortField offerPriceShort() {
        return offerPriceShort;
    }

    /**
     * Aggregate size at Sapphire best offer Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the OfferSizeShort field
     */
    public OfferSizeShortField offerSizeShort() {
        return offerSizeShort;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Offer Price
     *
     * @return the OfferPriorityCustomerSizeShort field
     */
    public OfferPriorityCustomerSizeShortField offerPriorityCustomerSizeShort() {
        return offerPriorityCustomerSizeShort;
    }

    /**
     * Offer Condition Values
     *
     * @return the OfferCondition field
     */
    public OfferConditionField offerCondition() {
        return offerCondition;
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!bidPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceShortField.BYTE_LENGTH;
        if (!bidSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidSizeShortField.BYTE_LENGTH;
        if (!bidPriorityCustomerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriorityCustomerSizeShortField.BYTE_LENGTH;
        if (!bidCondition.parse(data, cursor)) {
            return false;
        }
        cursor += BidConditionField.BYTE_LENGTH;
        if (!offerPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += OfferPriceShortField.BYTE_LENGTH;
        if (!offerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += OfferSizeShortField.BYTE_LENGTH;
        if (!offerPriorityCustomerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += OfferPriorityCustomerSizeShortField.BYTE_LENGTH;
        return offerCondition.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = bidPriceShort.encode(data, cursor);
        cursor = bidSizeShort.encode(data, cursor);
        cursor = bidPriorityCustomerSizeShort.encode(data, cursor);
        cursor = bidCondition.encode(data, cursor);
        cursor = offerPriceShort.encode(data, cursor);
        cursor = offerSizeShort.encode(data, cursor);
        cursor = offerPriorityCustomerSizeShort.encode(data, cursor);
        cursor = offerCondition.encode(data, cursor);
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "ProductId" -> Optional.of(productId);
            case "BidPriceShort" -> Optional.of(bidPriceShort);
            case "BidSizeShort" -> Optional.of(bidSizeShort);
            case "BidPriorityCustomerSizeShort" -> Optional.of(bidPriorityCustomerSizeShort);
            case "BidCondition" -> Optional.of(bidCondition);
            case "OfferPriceShort" -> Optional.of(offerPriceShort);
            case "OfferSizeShort" -> Optional.of(offerSizeShort);
            case "OfferPriorityCustomerSizeShort" -> Optional.of(offerPriorityCustomerSizeShort);
            case "OfferCondition" -> Optional.of(offerCondition);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage message)) {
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
        if (!(other instanceof SimpleDoubleSidedTopOfMarketBestBidOrOfferCompactFormatMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
