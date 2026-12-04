package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.MsgRefField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.QuantityField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.QuoteRequestStatusField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.RfqSessionIdField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.SecurityIdLongField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.SideField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.StatusDetailsField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.UserTagField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.PrintOptions;

/**
 * Represents the QuoteRequestNotificationMessage message from the TradingProtocol protocol.
 *
 * <p>The Quote Request Notification is sent back to requestor to acknowledge the Quote Request. It is also sent to Market Maker to share the Quote Request.</p>
 */
public final class QuoteRequestNotificationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u001F';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quote Request Notification Message";

    /**
     * ID of RFQ Session
     */
    private final RfqSessionIdField rfqSessionId = new RfqSessionIdField();

    /**
     * Numeric security identifier
     */
    private final SecurityIdLongField securityIdLong = new SecurityIdLongField();

    /**
     * Number of contracts
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * 1 = Buy Order, 2 = Sell Order
     */
    private final SideField side = new SideField();

    /**
     * 1 = Acknowledgement, 2 = Expired, 3 = Rejected
     */
    private final QuoteRequestStatusField quoteRequestStatus = new QuoteRequestStatusField();

    /**
     * Status details
     */
    private final StatusDetailsField statusDetails = new StatusDetailsField();

    /**
     * Message reference number
     */
    private final MsgRefField msgRef = new MsgRefField();

    /**
     * Free form tag assigned by trading Member
     */
    private final UserTagField userTag = new UserTagField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(rfqSessionId, securityIdLong, quantity, side, quoteRequestStatus, statusDetails, msgRef, userTag);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ID of RFQ Session
     *
     * @return the RfqSessionId field
     */
    public RfqSessionIdField rfqSessionId() {
        return rfqSessionId;
    }

    /**
     * Numeric security identifier
     *
     * @return the SecurityIdLong field
     */
    public SecurityIdLongField securityIdLong() {
        return securityIdLong;
    }

    /**
     * Number of contracts
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * 1 = Acknowledgement, 2 = Expired, 3 = Rejected
     *
     * @return the QuoteRequestStatus field
     */
    public QuoteRequestStatusField quoteRequestStatus() {
        return quoteRequestStatus;
    }

    /**
     * Status details
     *
     * @return the StatusDetails field
     */
    public StatusDetailsField statusDetails() {
        return statusDetails;
    }

    /**
     * Message reference number
     *
     * @return the MsgRef field
     */
    public MsgRefField msgRef() {
        return msgRef;
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the UserTag field
     */
    public UserTagField userTag() {
        return userTag;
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
        if (!rfqSessionId.parse(data, cursor)) {
            return false;
        }
        cursor += RfqSessionIdField.BYTE_LENGTH;
        if (!securityIdLong.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdLongField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!quoteRequestStatus.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteRequestStatusField.BYTE_LENGTH;
        if (!statusDetails.parse(data, cursor)) {
            return false;
        }
        cursor += StatusDetailsField.BYTE_LENGTH;
        if (!msgRef.parse(data, cursor)) {
            return false;
        }
        cursor += MsgRefField.BYTE_LENGTH;
        return userTag.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = rfqSessionId.encode(data, cursor);
        cursor = securityIdLong.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = quoteRequestStatus.encode(data, cursor);
        cursor = statusDetails.encode(data, cursor);
        cursor = msgRef.encode(data, cursor);
        cursor = userTag.encode(data, cursor);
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
            case "RfqSessionId" -> Optional.of(rfqSessionId);
            case "SecurityIdLong" -> Optional.of(securityIdLong);
            case "Quantity" -> Optional.of(quantity);
            case "Side" -> Optional.of(side);
            case "QuoteRequestStatus" -> Optional.of(quoteRequestStatus);
            case "StatusDetails" -> Optional.of(statusDetails);
            case "MsgRef" -> Optional.of(msgRef);
            case "UserTag" -> Optional.of(userTag);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QuoteRequestNotificationMessage message)) {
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
        if (!(other instanceof QuoteRequestNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
