package omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.NanosecondsField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.ProductIdField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.SbboConditionField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.SbboPriceShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.SbboPriorityCustomerSizeShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.fields.SbboSizeShortField;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Field;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.Message;
import omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.types.PrintOptions;

/**
 * Represents the SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage message from the TopOfMarket protocol.
 *
 * <p>This is the message format that will be used to disseminate each side of the Sapphire Top of Market for options with low premiums and small aggregate Sapphire Best Bid or Offer (SBBO) size. "O" = Top of Market on Offer side.</p>
 */
public final class SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'O';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Top Of Market Best Bid Or Offer Compact Format Offer Message";

    /**
     * Time at which this product is added/updated on Sapphire system today.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Sapphire Best price at the time stated in Timestamp and side specified in Message Type
     */
    private final SbboPriceShortField sbboPriceShort = new SbboPriceShortField();

    /**
     * Aggregate size at Sapphire Best Price at the time stated in Timestamp and side specified in Message Type
     */
    private final SbboSizeShortField sbboSizeShort = new SbboSizeShortField();

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Price
     */
    private final SbboPriorityCustomerSizeShortField sbboPriorityCustomerSizeShort = new SbboPriorityCustomerSizeShortField();

    /**
     * SBBO Condition Values
     */
    private final SbboConditionField sbboCondition = new SbboConditionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, productId, sbboPriceShort, sbboSizeShort, sbboPriorityCustomerSizeShort, sbboCondition);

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
     * Sapphire Best price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the SbboPriceShort field
     */
    public SbboPriceShortField sbboPriceShort() {
        return sbboPriceShort;
    }

    /**
     * Aggregate size at Sapphire Best Price at the time stated in Timestamp and side specified in Message Type
     *
     * @return the SbboSizeShort field
     */
    public SbboSizeShortField sbboSizeShort() {
        return sbboSizeShort;
    }

    /**
     * Aggregate size of Priority Customer contracts at the Sapphire Best Price
     *
     * @return the SbboPriorityCustomerSizeShort field
     */
    public SbboPriorityCustomerSizeShortField sbboPriorityCustomerSizeShort() {
        return sbboPriorityCustomerSizeShort;
    }

    /**
     * SBBO Condition Values
     *
     * @return the SbboCondition field
     */
    public SbboConditionField sbboCondition() {
        return sbboCondition;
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
        if (!sbboPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += SbboPriceShortField.BYTE_LENGTH;
        if (!sbboSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += SbboSizeShortField.BYTE_LENGTH;
        if (!sbboPriorityCustomerSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += SbboPriorityCustomerSizeShortField.BYTE_LENGTH;
        return sbboCondition.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = sbboPriceShort.encode(data, cursor);
        cursor = sbboSizeShort.encode(data, cursor);
        cursor = sbboPriorityCustomerSizeShort.encode(data, cursor);
        cursor = sbboCondition.encode(data, cursor);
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
            case "SbboPriceShort" -> Optional.of(sbboPriceShort);
            case "SbboSizeShort" -> Optional.of(sbboSizeShort);
            case "SbboPriorityCustomerSizeShort" -> Optional.of(sbboPriorityCustomerSizeShort);
            case "SbboCondition" -> Optional.of(sbboCondition);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage message)) {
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
        if (!(other instanceof SimpleTopOfMarketBestBidOrOfferCompactFormatOfferMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
