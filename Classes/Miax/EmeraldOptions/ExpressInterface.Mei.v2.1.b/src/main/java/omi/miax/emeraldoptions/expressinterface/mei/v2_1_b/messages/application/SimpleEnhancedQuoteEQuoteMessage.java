package omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.ClientMessageIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.ClientSendTimeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.EQuoteActionField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.EQuoteTypeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.EventIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.MpidField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.PriceField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.ProductIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.SideField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.SizeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.fields.TargetMessageIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Field;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Message;
import omi.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.PrintOptions;

/**
 * Represents the SimpleEnhancedQuoteEQuoteMessage message from the ExpressInterface protocol.
 *
 * <p>This is the format for an eQuote message that can be sent either to match with orders and quotes on the Emerald book or when responding to a liquidity seeking event.</p>
 */
public final class SimpleEnhancedQuoteEQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Enhanced Quote E Quote Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 39, 4 };

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Emerald assigned ID of the Market Maker
     */
    private final MpidField mpid = new MpidField();

    /**
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     */
    private final ClientSendTimeField clientSendTime = new ClientSendTimeField();

    /**
     * Emerald Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * eQuote Action
     */
    private final EQuoteActionField eQuoteAction = new EQuoteActionField();

    /**
     * Type of eQuote
     */
    private final EQuoteTypeField eQuoteType = new EQuoteTypeField();

    /**
     * When eQuote Type = “O” or “P”: - Event ID must be zero. Otherwise, eQuote will be rejected. When eQuote Type = “A”: - For Opening event, Event ID must be zero. Otherwise, eQuote will be rejected. - For other Auction/Timer events, Event ID must match the Event ID of the event in progress (Emerald Event ID that was published in the Liquidity seeking event notification) When eQuote Type = “I”, “F” or “S”: Emerald will ignore Event ID. Firms can send an Event ID of zero. This can be changed in a replacement eQuote.
     */
    private final EventIdField eventId = new EventIdField();

    /**
     * Zero if this is a new request. Otherwise, Client Message ID of the pending eQuote that is being replaced.
     */
    private final TargetMessageIdField targetMessageId = new TargetMessageIdField();

    /**
     * Price up to which the Market Maker is willing to match. Max Price: Defined in Technical Circular This can be changed in a replacement eQuote. This is ignored for eQuote cancels.
     */
    private final PriceField price = new PriceField();

    /**
     * Number of contracts. Max Size: 999,999 This can be changed in a replacement eQuote. Not applicable for eQuote cancel because eQuote cancel request will result in entire remaining size to be canceled.
     */
    private final SizeField size = new SizeField();

    /**
     * Side of this eQuote
     */
    private final SideField side = new SideField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, mpid, clientSendTime, productId, eQuoteAction, eQuoteType, eventId, targetMessageId, price, size, side);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     *
     * @return the ClientSendTime field
     */
    public ClientSendTimeField clientSendTime() {
        return clientSendTime;
    }

    /**
     * Emerald Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * eQuote Action
     *
     * @return the EQuoteAction field
     */
    public EQuoteActionField eQuoteAction() {
        return eQuoteAction;
    }

    /**
     * Type of eQuote
     *
     * @return the EQuoteType field
     */
    public EQuoteTypeField eQuoteType() {
        return eQuoteType;
    }

    /**
     * When eQuote Type = “O” or “P”: - Event ID must be zero. Otherwise, eQuote will be rejected. When eQuote Type = “A”: - For Opening event, Event ID must be zero. Otherwise, eQuote will be rejected. - For other Auction/Timer events, Event ID must match the Event ID of the event in progress (Emerald Event ID that was published in the Liquidity seeking event notification) When eQuote Type = “I”, “F” or “S”: Emerald will ignore Event ID. Firms can send an Event ID of zero. This can be changed in a replacement eQuote.
     *
     * @return the EventId field
     */
    public EventIdField eventId() {
        return eventId;
    }

    /**
     * Zero if this is a new request. Otherwise, Client Message ID of the pending eQuote that is being replaced.
     *
     * @return the TargetMessageId field
     */
    public TargetMessageIdField targetMessageId() {
        return targetMessageId;
    }

    /**
     * Price up to which the Market Maker is willing to match. Max Price: Defined in Technical Circular This can be changed in a replacement eQuote. This is ignored for eQuote cancels.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Number of contracts. Max Size: 999,999 This can be changed in a replacement eQuote. Not applicable for eQuote cancel because eQuote cancel request will result in entire remaining size to be canceled.
     *
     * @return the Size field
     */
    public SizeField size() {
        return size;
    }

    /**
     * Side of this eQuote
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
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
        return Optional.ofNullable(clientSendTime.value());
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
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!clientSendTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClientSendTimeField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!eQuoteAction.parse(data, cursor)) {
            return false;
        }
        cursor += EQuoteActionField.BYTE_LENGTH;
        if (!eQuoteType.parse(data, cursor)) {
            return false;
        }
        cursor += EQuoteTypeField.BYTE_LENGTH;
        if (!eventId.parse(data, cursor)) {
            return false;
        }
        cursor += EventIdField.BYTE_LENGTH;
        if (!targetMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += TargetMessageIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!size.parse(data, cursor)) {
            return false;
        }
        cursor += SizeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = clientSendTime.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = eQuoteAction.encode(data, cursor);
        cursor = eQuoteType.encode(data, cursor);
        cursor = eventId.encode(data, cursor);
        cursor = targetMessageId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = size.encode(data, cursor);
        cursor = side.encode(data, cursor);
        if (buffer != null && buffer.length >= 43) {
            System.arraycopy(buffer, 39, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "Mpid" -> Optional.of(mpid);
            case "ClientSendTime" -> Optional.of(clientSendTime);
            case "ProductId" -> Optional.of(productId);
            case "EQuoteAction" -> Optional.of(eQuoteAction);
            case "EQuoteType" -> Optional.of(eQuoteType);
            case "EventId" -> Optional.of(eventId);
            case "TargetMessageId" -> Optional.of(targetMessageId);
            case "Price" -> Optional.of(price);
            case "Size" -> Optional.of(size);
            case "Side" -> Optional.of(side);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleEnhancedQuoteEQuoteMessage message)) {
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
        if (!(other instanceof SimpleEnhancedQuoteEQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
