package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.BitfieldFlowIndicatorField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.ClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.GroupIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.MarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.RepeatingGroupsField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.SelfTradeTypeUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.SubIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.TransactTimeTimestampField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.groups.QuoteAckWithIdGroupEntry;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.groups.QuoteAckWithIdGroupList;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.PrintOptions;

/**
 * Represents the BulkQuoteAcknowledgmentMessage message from the BinaryGateway protocol.
 *
 * <p>Bulk Quote Acknowledgment Message</p>
 */
public final class BulkQuoteAcknowledgmentMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 41;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bulk Quote Acknowledgment Message";

    /**
     * Exchange application time
     */
    private final TransactTimeTimestampField transactTimeTimestamp = new TransactTimeTimestampField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Market maker identifier required for market maker capacity
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * Customer-defined sub-identifier applied to all repeating group entries for STP
     */
    private final SubIdField subId = new SubIdField();

    /**
     * Client order identifier unique per Username and MPID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Indicates whether the inbound message was throttled
     */
    private final BitfieldFlowIndicatorField bitfieldFlowIndicator = new BitfieldFlowIndicatorField();

    /**
     * Self-trade prevention setting applied to all quotes in the message
     */
    private final SelfTradeTypeUField selfTradeTypeU = new SelfTradeTypeUField();

    /**
     * User-defined takedown group applied to all quotes in the message
     */
    private final GroupIdField groupId = new GroupIdField();

    /**
     * Number of repeating quote acknowledgement groups included
     */
    private final RepeatingGroupsField repeatingGroups = new RepeatingGroupsField();

    /**
     * Quote acknowledgment structure including OrderID for Bulk Quote acknowledgments
     */
    private final QuoteAckWithIdGroupList quoteAckWithIdGroup = new QuoteAckWithIdGroupList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTimeTimestamp, mpid, marketMaker, subId, clOrdId, bitfieldFlowIndicator, selfTradeTypeU, groupId, repeatingGroups);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Exchange application time
     *
     * @return the TransactTimeTimestamp field
     */
    public TransactTimeTimestampField transactTimeTimestamp() {
        return transactTimeTimestamp;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * @return the MarketMaker field
     */
    public MarketMakerField marketMaker() {
        return marketMaker;
    }

    /**
     * Customer-defined sub-identifier applied to all repeating group entries for STP
     *
     * @return the SubId field
     */
    public SubIdField subId() {
        return subId;
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * Indicates whether the inbound message was throttled
     *
     * @return the BitfieldFlowIndicator field
     */
    public BitfieldFlowIndicatorField bitfieldFlowIndicator() {
        return bitfieldFlowIndicator;
    }

    /**
     * Self-trade prevention setting applied to all quotes in the message
     *
     * @return the SelfTradeTypeU field
     */
    public SelfTradeTypeUField selfTradeTypeU() {
        return selfTradeTypeU;
    }

    /**
     * User-defined takedown group applied to all quotes in the message
     *
     * @return the GroupId field
     */
    public GroupIdField groupId() {
        return groupId;
    }

    /**
     * Number of repeating quote acknowledgement groups included
     *
     * @return the RepeatingGroups field
     */
    public RepeatingGroupsField repeatingGroups() {
        return repeatingGroups;
    }

    /**
     * Quote acknowledgment structure including OrderID for Bulk Quote acknowledgments
     *
     * <p>Encode writes this list's size to the RepeatingGroups field.</p>
     *
     * @return the QuoteAckWithIdGroup entries
     */
    public QuoteAckWithIdGroupList quoteAckWithIdGroup() {
        return quoteAckWithIdGroup;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + quoteAckWithIdGroup.byteLength();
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
        return Optional.ofNullable(transactTimeTimestamp.value());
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
        if (!transactTimeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeTimestampField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!subId.parse(data, cursor)) {
            return false;
        }
        cursor += SubIdField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!bitfieldFlowIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BitfieldFlowIndicatorField.BYTE_LENGTH;
        if (!selfTradeTypeU.parse(data, cursor)) {
            return false;
        }
        cursor += SelfTradeTypeUField.BYTE_LENGTH;
        if (!groupId.parse(data, cursor)) {
            return false;
        }
        cursor += GroupIdField.BYTE_LENGTH;
        if (!repeatingGroups.parse(data, cursor)) {
            return false;
        }
        cursor += RepeatingGroupsField.BYTE_LENGTH;
        if (!quoteAckWithIdGroup.parse(data, cursor, end, repeatingGroups.value())) {
            return false;
        }
        cursor += quoteAckWithIdGroup.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (quoteAckWithIdGroup.size() > 255) {
            throw new IllegalStateException("quoteAckWithIdGroup holds " + quoteAckWithIdGroup.size() + " entries, more than its count field can state");
        }
        repeatingGroups.value((short) quoteAckWithIdGroup.size());
        int cursor = offset;
        cursor = transactTimeTimestamp.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = subId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = bitfieldFlowIndicator.encode(data, cursor);
        cursor = selfTradeTypeU.encode(data, cursor);
        cursor = groupId.encode(data, cursor);
        cursor = repeatingGroups.encode(data, cursor);
        cursor = quoteAckWithIdGroup.encode(data, cursor);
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
        quoteAckWithIdGroup.clear();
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
            if (field != repeatingGroups && !field.isRecognized()) {
                return false;
            }
        }
        return quoteAckWithIdGroup.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != repeatingGroups && !field.isValid()) {
                return false;
            }
        }
        if (!quoteAckWithIdGroup.isValid()) {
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
        if (!transactTimeTimestamp.isDecoded()) {
            return Optional.of(transactTimeTimestamp);
        }
        if (!mpid.isDecoded()) {
            return Optional.of(mpid);
        }
        if (!marketMaker.isDecoded()) {
            return Optional.of(marketMaker);
        }
        if (!subId.isDecoded()) {
            return Optional.of(subId);
        }
        if (!clOrdId.isDecoded()) {
            return Optional.of(clOrdId);
        }
        if (!bitfieldFlowIndicator.isDecoded()) {
            return Optional.of(bitfieldFlowIndicator);
        }
        if (!selfTradeTypeU.isDecoded()) {
            return Optional.of(selfTradeTypeU);
        }
        if (!groupId.isDecoded()) {
            return Optional.of(groupId);
        }
        if (!repeatingGroups.isDecoded()) {
            return Optional.of(repeatingGroups);
        }
        if (!quoteAckWithIdGroup.isDecoded()) {
            return Optional.of(quoteAckWithIdGroup.failedEntry().flatMap(QuoteAckWithIdGroupEntry::failedAt).orElse(repeatingGroups));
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
            case "TransactTimeTimestamp" -> Optional.of(transactTimeTimestamp);
            case "Mpid" -> Optional.of(mpid);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "SubId" -> Optional.of(subId);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "BitfieldFlowIndicator" -> Optional.of(bitfieldFlowIndicator);
            case "SelfTradeTypeU" -> Optional.of(selfTradeTypeU);
            case "GroupId" -> Optional.of(groupId);
            case "RepeatingGroups" -> Optional.of(repeatingGroups);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BulkQuoteAcknowledgmentMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(quoteAckWithIdGroup.diffFields(message.quoteAckWithIdGroup));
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
            quoteAckWithIdGroup.toFormattedString(builder, options);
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
        quoteAckWithIdGroup.toFormattedString(builder, nested);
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
        if (!(other instanceof BulkQuoteAcknowledgmentMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && quoteAckWithIdGroup.equals(message.quoteAckWithIdGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, quoteAckWithIdGroup);
    }
}
