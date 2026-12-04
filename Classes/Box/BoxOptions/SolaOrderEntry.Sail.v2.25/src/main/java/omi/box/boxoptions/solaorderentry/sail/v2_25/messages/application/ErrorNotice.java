package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AuctionIdOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ClientOrderIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ErrorCodeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ErrorDescriptionField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ErrorDetailField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.InstrumentOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.OrderIdErrorNoticeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.OriginalMessageTypeField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the ErrorNotice message from the SolaOrderEntry protocol.
 */
public final class ErrorNotice implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 358;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Error Notice";

    /**
     * Refer to Error Codes for error code definitions.
     */
    private final ErrorCodeField errorCode = new ErrorCodeField();

    /**
     * Stated inline as String (100)
     */
    private final ErrorDescriptionField errorDescription = new ErrorDescriptionField();

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a Group
     */
    private final InstrumentOptionalField instrumentOptional = new InstrumentOptionalField();

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     */
    private final OrderIdErrorNoticeField orderIdErrorNotice = new OrderIdErrorNoticeField();

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     */
    private final AuctionIdOptionalField auctionIdOptional = new AuctionIdOptionalField();

    /**
     * Type of Message
     */
    private final OriginalMessageTypeField originalMessageType = new OriginalMessageTypeField();

    /**
     * Free format text string used to provide additional detail on errors. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up.
     */
    private final ErrorDetailField errorDetail = new ErrorDetailField();

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(errorCode, errorDescription, group, instrumentOptional, orderIdErrorNotice, auctionIdOptional, originalMessageType, errorDetail, clientOrderId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Refer to Error Codes for error code definitions.
     *
     * @return the ErrorCode field
     */
    public ErrorCodeField errorCode() {
        return errorCode;
    }

    /**
     * Stated inline as String (100)
     *
     * @return the ErrorDescription field
     */
    public ErrorDescriptionField errorDescription() {
        return errorDescription;
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a Group
     *
     * @return the InstrumentOptional field
     */
    public InstrumentOptionalField instrumentOptional() {
        return instrumentOptional;
    }

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * @return the OrderIdErrorNotice field
     */
    public OrderIdErrorNoticeField orderIdErrorNotice() {
        return orderIdErrorNotice;
    }

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     *
     * @return the AuctionIdOptional field
     */
    public AuctionIdOptionalField auctionIdOptional() {
        return auctionIdOptional;
    }

    /**
     * Type of Message
     *
     * @return the OriginalMessageType field
     */
    public OriginalMessageTypeField originalMessageType() {
        return originalMessageType;
    }

    /**
     * Free format text string used to provide additional detail on errors. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up.
     *
     * @return the ErrorDetail field
     */
    public ErrorDetailField errorDetail() {
        return errorDetail;
    }

    /**
     * Client Order Id Unique identifier for orders as assigned by participants. Trailing blanks are not significant.
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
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
        if (!errorCode.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorCodeField.BYTE_LENGTH;
        if (!errorDescription.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorDescriptionField.BYTE_LENGTH;
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrumentOptional.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentOptionalField.BYTE_LENGTH;
        if (!orderIdErrorNotice.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdErrorNoticeField.BYTE_LENGTH;
        if (!auctionIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdOptionalField.BYTE_LENGTH;
        if (!originalMessageType.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalMessageTypeField.BYTE_LENGTH;
        if (!errorDetail.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorDetailField.BYTE_LENGTH;
        return clientOrderId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = errorCode.encode(data, cursor);
        cursor = errorDescription.encode(data, cursor);
        cursor = group.encode(data, cursor);
        cursor = instrumentOptional.encode(data, cursor);
        cursor = orderIdErrorNotice.encode(data, cursor);
        cursor = auctionIdOptional.encode(data, cursor);
        cursor = originalMessageType.encode(data, cursor);
        cursor = errorDetail.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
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
            case "ErrorCode" -> Optional.of(errorCode);
            case "ErrorDescription" -> Optional.of(errorDescription);
            case "Group" -> Optional.of(group);
            case "InstrumentOptional" -> Optional.of(instrumentOptional);
            case "OrderIdErrorNotice" -> Optional.of(orderIdErrorNotice);
            case "AuctionIdOptional" -> Optional.of(auctionIdOptional);
            case "OriginalMessageType" -> Optional.of(originalMessageType);
            case "ErrorDetail" -> Optional.of(errorDetail);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ErrorNotice message)) {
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
        if (!(other instanceof ErrorNotice message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
