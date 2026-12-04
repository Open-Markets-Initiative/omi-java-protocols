package omi.miax.miaxoptions.topofmarket.mach.v1_3_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.EventIdField;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.EventTypeField;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.ImbalanceSideField;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.NanosecondsField;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.PriceField;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.ProductIdField;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.Quantity1Field;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.Quantity2Field;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.Quantity3Field;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.fields.Quantity4Field;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.types.Field;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.types.Message;
import omi.miax.miaxoptions.topofmarket.mach.v1_3_a.types.PrintOptions;

/**
 * Represents the LiquiditySeekingEventNotificationMessage message from the TopOfMarket protocol.
 *
 * <p>This is the message format that will be used to disseminate information each time a Liquidity seeking event (defined in Event Type field below) starts at MIAX.</p>
 */
public final class LiquiditySeekingEventNotificationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'L';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Liquidity Seeking Event Notification Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 34, 12 };

    /**
     * Time at which this product is added/updated on MIAX system today.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Type of Event
     */
    private final EventTypeField eventType = new EventTypeField();

    /**
     * When Event Type is “O”: always 0. When Event Type is “L” or “R”: Unique Event ID for the current event.
     */
    private final EventIdField eventId = new EventIdField();

    /**
     * Current price of the Event. Usage: Please refer to Appendix D for details.
     */
    private final PriceField price = new PriceField();

    /**
     * This is the side of the excess liquidity that is waiting to get matched. When Event Type is “O”: Imbalance Side. When Event Type is “R”: Side that will be routed. When Event Type is “L”: Side of oversized order initiating liquidity refresh.
     */
    private final ImbalanceSideField imbalanceSide = new ImbalanceSideField();

    /**
     * When Event Type is “O”, “L” or “R”: MatchQty - Number of contracts ready to be matched (both buyers and sellers already present). Other Event Types: 0 (zero)
     */
    private final Quantity1Field quantity1 = new Quantity1Field();

    /**
     * When Event Type is “O”, “L” or “R”: Routable Quantity. Number of contracts that may be routed. Other Event Types: 0 (zero)
     */
    private final Quantity2Field quantity2 = new Quantity2Field();

    /**
     * When Event Type is “O”, “L” or “R”: Imbalance Quantity. Number of contracts on the Imbalance Side that cannot be matched. Other Event Types: 0 (zero)
     */
    private final Quantity3Field quantity3 = new Quantity3Field();

    /**
     * When Event Type is “O”, “L” or “R”: Must Fill Quantity. Number of contracts, on the provided Side, that must be matched at the provided Price. These contracts are crossing the provided Price and MIAX is seeking liquidity for these contracts. Other Event Types: 0 (zero)
     */
    private final Quantity4Field quantity4 = new Quantity4Field();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, productId, eventType, eventId, price, imbalanceSide, quantity1, quantity2, quantity3, quantity4);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * MIAX Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Type of Event
     *
     * @return the EventType field
     */
    public EventTypeField eventType() {
        return eventType;
    }

    /**
     * When Event Type is “O”: always 0. When Event Type is “L” or “R”: Unique Event ID for the current event.
     *
     * @return the EventId field
     */
    public EventIdField eventId() {
        return eventId;
    }

    /**
     * Current price of the Event. Usage: Please refer to Appendix D for details.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * This is the side of the excess liquidity that is waiting to get matched. When Event Type is “O”: Imbalance Side. When Event Type is “R”: Side that will be routed. When Event Type is “L”: Side of oversized order initiating liquidity refresh.
     *
     * @return the ImbalanceSide field
     */
    public ImbalanceSideField imbalanceSide() {
        return imbalanceSide;
    }

    /**
     * When Event Type is “O”, “L” or “R”: MatchQty - Number of contracts ready to be matched (both buyers and sellers already present). Other Event Types: 0 (zero)
     *
     * @return the Quantity1 field
     */
    public Quantity1Field quantity1() {
        return quantity1;
    }

    /**
     * When Event Type is “O”, “L” or “R”: Routable Quantity. Number of contracts that may be routed. Other Event Types: 0 (zero)
     *
     * @return the Quantity2 field
     */
    public Quantity2Field quantity2() {
        return quantity2;
    }

    /**
     * When Event Type is “O”, “L” or “R”: Imbalance Quantity. Number of contracts on the Imbalance Side that cannot be matched. Other Event Types: 0 (zero)
     *
     * @return the Quantity3 field
     */
    public Quantity3Field quantity3() {
        return quantity3;
    }

    /**
     * When Event Type is “O”, “L” or “R”: Must Fill Quantity. Number of contracts, on the provided Side, that must be matched at the provided Price. These contracts are crossing the provided Price and MIAX is seeking liquidity for these contracts. Other Event Types: 0 (zero)
     *
     * @return the Quantity4 field
     */
    public Quantity4Field quantity4() {
        return quantity4;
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!eventType.parse(data, cursor)) {
            return false;
        }
        cursor += EventTypeField.BYTE_LENGTH;
        if (!eventId.parse(data, cursor)) {
            return false;
        }
        cursor += EventIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!imbalanceSide.parse(data, cursor)) {
            return false;
        }
        cursor += ImbalanceSideField.BYTE_LENGTH;
        if (!quantity1.parse(data, cursor)) {
            return false;
        }
        cursor += Quantity1Field.BYTE_LENGTH;
        if (!quantity2.parse(data, cursor)) {
            return false;
        }
        cursor += Quantity2Field.BYTE_LENGTH;
        if (!quantity3.parse(data, cursor)) {
            return false;
        }
        cursor += Quantity3Field.BYTE_LENGTH;
        if (!quantity4.parse(data, cursor)) {
            return false;
        }
        cursor += Quantity4Field.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = eventType.encode(data, cursor);
        cursor = eventId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = imbalanceSide.encode(data, cursor);
        cursor = quantity1.encode(data, cursor);
        cursor = quantity2.encode(data, cursor);
        cursor = quantity3.encode(data, cursor);
        cursor = quantity4.encode(data, cursor);
        if (buffer != null && buffer.length >= 46) {
            System.arraycopy(buffer, 34, data, cursor, 12); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 12, (byte) 0); // padding
        }
        cursor += 12;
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
            case "EventType" -> Optional.of(eventType);
            case "EventId" -> Optional.of(eventId);
            case "Price" -> Optional.of(price);
            case "ImbalanceSide" -> Optional.of(imbalanceSide);
            case "Quantity1" -> Optional.of(quantity1);
            case "Quantity2" -> Optional.of(quantity2);
            case "Quantity3" -> Optional.of(quantity3);
            case "Quantity4" -> Optional.of(quantity4);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LiquiditySeekingEventNotificationMessage message)) {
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
        if (!(other instanceof LiquiditySeekingEventNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
