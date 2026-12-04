package omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ClientOrderIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MarketSegmentIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MassCancelIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MassCancelRejectionReasonField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MassCancelRequestTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TargetPartyIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TargetPartyRoleField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TotalAffectedOrdersField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * Represents the OrderMassCancelResponse message from the OrderEntry protocol.
 *
 * <p>Response to message used to cancel multiple existing orders</p>
 */
public final class OrderMassCancelResponse implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Mass Cancel Response";

    /**
     * Total number of orders affected by the mass cancel request
     */
    private final TotalAffectedOrdersField totalAffectedOrders = new TotalAffectedOrdersField();

    /**
     * Mass cancel request type
     */
    private final MassCancelRequestTypeField massCancelRequestType = new MassCancelRequestTypeField();

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     */
    private final MassCancelIdField massCancelId = new MassCancelIdField();

    /**
     * Target party role filter selection field
     */
    private final TargetPartyRoleField targetPartyRole = new TargetPartyRoleField();

    /**
     * Used to identify the party targeted for the action specified in the message. Optional: Required for TargetPartyRole::SenderLocation/ClientID/ExecutingTrader/InvestmentDecisionMaker, otherwise 0
     */
    private final TargetPartyIdField targetPartyId = new TargetPartyIdField();

    /**
     * Identifies the market segment for request type CancelOrdersForMarketSegment. Optional: Required for MassCancelRequestType::CancelOrdersForMarketSegment, otherwise 0
     */
    private final MarketSegmentIdField marketSegmentId = new MarketSegmentIdField();

    /**
     * Reason for rejecting the given mass order cancel request
     */
    private final MassCancelRejectionReasonField massCancelRejectionReason = new MassCancelRejectionReasonField();

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(totalAffectedOrders, massCancelRequestType, massCancelId, targetPartyRole, targetPartyId, marketSegmentId, massCancelRejectionReason, clientOrderId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Total number of orders affected by the mass cancel request
     *
     * @return the TotalAffectedOrders field
     */
    public TotalAffectedOrdersField totalAffectedOrders() {
        return totalAffectedOrders;
    }

    /**
     * Mass cancel request type
     *
     * @return the MassCancelRequestType field
     */
    public MassCancelRequestTypeField massCancelRequestType() {
        return massCancelRequestType;
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the MassCancelId field
     */
    public MassCancelIdField massCancelId() {
        return massCancelId;
    }

    /**
     * Target party role filter selection field
     *
     * @return the TargetPartyRole field
     */
    public TargetPartyRoleField targetPartyRole() {
        return targetPartyRole;
    }

    /**
     * Used to identify the party targeted for the action specified in the message. Optional: Required for TargetPartyRole::SenderLocation/ClientID/ExecutingTrader/InvestmentDecisionMaker, otherwise 0
     *
     * @return the TargetPartyId field
     */
    public TargetPartyIdField targetPartyId() {
        return targetPartyId;
    }

    /**
     * Identifies the market segment for request type CancelOrdersForMarketSegment. Optional: Required for MassCancelRequestType::CancelOrdersForMarketSegment, otherwise 0
     *
     * @return the MarketSegmentId field
     */
    public MarketSegmentIdField marketSegmentId() {
        return marketSegmentId;
    }

    /**
     * Reason for rejecting the given mass order cancel request
     *
     * @return the MassCancelRejectionReason field
     */
    public MassCancelRejectionReasonField massCancelRejectionReason() {
        return massCancelRejectionReason;
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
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
        if (!totalAffectedOrders.parse(data, cursor)) {
            return false;
        }
        cursor += TotalAffectedOrdersField.BYTE_LENGTH;
        if (!massCancelRequestType.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelRequestTypeField.BYTE_LENGTH;
        if (!massCancelId.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelIdField.BYTE_LENGTH;
        if (!targetPartyRole.parse(data, cursor)) {
            return false;
        }
        cursor += TargetPartyRoleField.BYTE_LENGTH;
        if (!targetPartyId.parse(data, cursor)) {
            return false;
        }
        cursor += TargetPartyIdField.BYTE_LENGTH;
        if (!marketSegmentId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketSegmentIdField.BYTE_LENGTH;
        if (!massCancelRejectionReason.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelRejectionReasonField.BYTE_LENGTH;
        return clientOrderId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = totalAffectedOrders.encode(data, cursor);
        cursor = massCancelRequestType.encode(data, cursor);
        cursor = massCancelId.encode(data, cursor);
        cursor = targetPartyRole.encode(data, cursor);
        cursor = targetPartyId.encode(data, cursor);
        cursor = marketSegmentId.encode(data, cursor);
        cursor = massCancelRejectionReason.encode(data, cursor);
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
            case "TotalAffectedOrders" -> Optional.of(totalAffectedOrders);
            case "MassCancelRequestType" -> Optional.of(massCancelRequestType);
            case "MassCancelId" -> Optional.of(massCancelId);
            case "TargetPartyRole" -> Optional.of(targetPartyRole);
            case "TargetPartyId" -> Optional.of(targetPartyId);
            case "MarketSegmentId" -> Optional.of(marketSegmentId);
            case "MassCancelRejectionReason" -> Optional.of(massCancelRejectionReason);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderMassCancelResponse message)) {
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
        if (!(other instanceof OrderMassCancelResponse message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
