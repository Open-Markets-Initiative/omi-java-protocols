package omi._24x._24xequities.memo.sbe.v2_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi._24x._24xequities.memo.sbe.v2_0.fields.AuctionIdField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.AuctionTypeField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ClordidField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.CumQtyField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ExecIdField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ExecRefIdField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.ExecutionDetailsField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LastPxField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LastQtyOptionalField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LeavesQtyField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.LinkIdOptionalField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.OrdStatusField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.OrderIdField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.SecurityGroupField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.SendingTimeField;
import omi._24x._24xequities.memo.sbe.v2_0.fields.TrdMatchIdField;
import omi._24x._24xequities.memo.sbe.v2_0.structs.PartiesGroups;
import omi._24x._24xequities.memo.sbe.v2_0.types.Field;
import omi._24x._24xequities.memo.sbe.v2_0.types.Message;
import omi._24x._24xequities.memo.sbe.v2_0.types.PrintOptions;

/**
 * Represents the ExecutionReportTradeCorrectionMessage message from the Memo protocol.
 *
 * <p>ExecutionReport_TradeCorrectionMessage</p>
 */
public final class ExecutionReportTradeCorrectionMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u000F';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 95;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Trade Correction Message";

    /**
     * SendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * ClOrdID
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * ExecID
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * ExecRefID
     */
    private final ExecRefIdField execRefId = new ExecRefIdField();

    /**
     * TrdMatchID
     */
    private final TrdMatchIdField trdMatchId = new TrdMatchIdField();

    /**
     * OrdStatus
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * LastPx
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * LastQty
     */
    private final LastQtyOptionalField lastQtyOptional = new LastQtyOptionalField();

    /**
     * LeavesQty
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * CumQty
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * LnkID
     */
    private final LinkIdOptionalField linkIdOptional = new LinkIdOptionalField();

    /**
     * SecurityGroup
     */
    private final SecurityGroupField securityGroup = new SecurityGroupField();

    /**
     * ExecutionDetailsType bit set
     */
    private final ExecutionDetailsField executionDetails = new ExecutionDetailsField();

    /**
     * AuctionType
     */
    private final AuctionTypeField auctionType = new AuctionTypeField();

    /**
     * AuctionId
     */
    private final AuctionIdField auctionId = new AuctionIdField();

    /**
     * Parties Block
     */
    private final PartiesGroups partiesGroups = new PartiesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, orderId, clordid, execId, execRefId, trdMatchId, ordStatus, lastPx, lastQtyOptional, leavesQty, cumQty, linkIdOptional, securityGroup, executionDetails, auctionType, auctionId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * SendingTime
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * OrderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * ClOrdID
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * ExecID
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * ExecRefID
     *
     * @return the ExecRefId field
     */
    public ExecRefIdField execRefId() {
        return execRefId;
    }

    /**
     * TrdMatchID
     *
     * @return the TrdMatchId field
     */
    public TrdMatchIdField trdMatchId() {
        return trdMatchId;
    }

    /**
     * OrdStatus
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * LastPx
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * LastQty
     *
     * @return the LastQtyOptional field
     */
    public LastQtyOptionalField lastQtyOptional() {
        return lastQtyOptional;
    }

    /**
     * LeavesQty
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * CumQty
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * LnkID
     *
     * @return the LinkIdOptional field
     */
    public LinkIdOptionalField linkIdOptional() {
        return linkIdOptional;
    }

    /**
     * SecurityGroup
     *
     * @return the SecurityGroup field
     */
    public SecurityGroupField securityGroup() {
        return securityGroup;
    }

    /**
     * ExecutionDetailsType bit set
     *
     * @return the ExecutionDetails field
     */
    public ExecutionDetailsField executionDetails() {
        return executionDetails;
    }

    /**
     * AuctionType
     *
     * @return the AuctionType field
     */
    public AuctionTypeField auctionType() {
        return auctionType;
    }

    /**
     * AuctionId
     *
     * @return the AuctionId field
     */
    public AuctionIdField auctionId() {
        return auctionId;
    }

    /**
     * Parties Block
     *
     * @return the PartiesGroups record
     */
    public PartiesGroups partiesGroups() {
        return partiesGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + partiesGroups.byteLength() - PartiesGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(sendingTime.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!execRefId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecRefIdField.BYTE_LENGTH;
        if (!trdMatchId.parse(data, cursor)) {
            return false;
        }
        cursor += TrdMatchIdField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastQtyOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyOptionalField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!linkIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LinkIdOptionalField.BYTE_LENGTH;
        if (!securityGroup.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityGroupField.BYTE_LENGTH;
        if (!executionDetails.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionDetailsField.BYTE_LENGTH;
        if (!auctionType.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionTypeField.BYTE_LENGTH;
        if (!auctionId.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdField.BYTE_LENGTH;
        if (!partiesGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += partiesGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = sendingTime.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = execRefId.encode(data, cursor);
        cursor = trdMatchId.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastQtyOptional.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = linkIdOptional.encode(data, cursor);
        cursor = securityGroup.encode(data, cursor);
        cursor = executionDetails.encode(data, cursor);
        cursor = auctionType.encode(data, cursor);
        cursor = auctionId.encode(data, cursor);
        cursor = partiesGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        partiesGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return partiesGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!partiesGroups.isValid()) {
            return false;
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
        if (!sendingTime.isDecoded()) {
            return Optional.of(sendingTime);
        }
        if (!orderId.isDecoded()) {
            return Optional.of(orderId);
        }
        if (!clordid.isDecoded()) {
            return Optional.of(clordid);
        }
        if (!execId.isDecoded()) {
            return Optional.of(execId);
        }
        if (!execRefId.isDecoded()) {
            return Optional.of(execRefId);
        }
        if (!trdMatchId.isDecoded()) {
            return Optional.of(trdMatchId);
        }
        if (!ordStatus.isDecoded()) {
            return Optional.of(ordStatus);
        }
        if (!lastPx.isDecoded()) {
            return Optional.of(lastPx);
        }
        if (!lastQtyOptional.isDecoded()) {
            return Optional.of(lastQtyOptional);
        }
        if (!leavesQty.isDecoded()) {
            return Optional.of(leavesQty);
        }
        if (!cumQty.isDecoded()) {
            return Optional.of(cumQty);
        }
        if (!linkIdOptional.isDecoded()) {
            return Optional.of(linkIdOptional);
        }
        if (!securityGroup.isDecoded()) {
            return Optional.of(securityGroup);
        }
        if (!executionDetails.isDecoded()) {
            return Optional.of(executionDetails);
        }
        if (!auctionType.isDecoded()) {
            return Optional.of(auctionType);
        }
        if (!auctionId.isDecoded()) {
            return Optional.of(auctionId);
        }
        if (!partiesGroups.isDecoded()) {
            return partiesGroups.failedAt();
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
            case "SendingTime" -> Optional.of(sendingTime);
            case "OrderId" -> Optional.of(orderId);
            case "Clordid" -> Optional.of(clordid);
            case "ExecId" -> Optional.of(execId);
            case "ExecRefId" -> Optional.of(execRefId);
            case "TrdMatchId" -> Optional.of(trdMatchId);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "LastPx" -> Optional.of(lastPx);
            case "LastQtyOptional" -> Optional.of(lastQtyOptional);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "LinkIdOptional" -> Optional.of(linkIdOptional);
            case "SecurityGroup" -> Optional.of(securityGroup);
            case "ExecutionDetails" -> Optional.of(executionDetails);
            case "AuctionType" -> Optional.of(auctionType);
            case "AuctionId" -> Optional.of(auctionId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportTradeCorrectionMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(partiesGroups.diffFields(message.partiesGroups));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            partiesGroups.toFormattedString(builder, options);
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
        partiesGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof ExecutionReportTradeCorrectionMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && partiesGroups.equals(message.partiesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, partiesGroups);
    }
}
