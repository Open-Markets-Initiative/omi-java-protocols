package omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.BulkActionField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.CancelScopeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.ClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.GroupIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.MarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.MmSentTimeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.SideUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.SymbolIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.TargetCancelMpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.fields.TargetCancelUsernameField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_26.types.PrintOptions;

/**
 * Represents the BulkCancelRequestType223Message message from the BinaryGateway protocol.
 *
 * <p>Request to cancel orders and/or market maker quotes in bulk based on specified criteria</p>
 */
public final class BulkCancelRequestType223Message implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bulk Cancel Request Type 223 Message";

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Market maker identifier required for market maker capacity
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * Client order identifier unique per Username and MPID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Customer-provided sending time in nanoseconds since epoch
     */
    private final MmSentTimeField mmSentTime = new MmSentTimeField();

    /**
     * Optional side change; zero indicates no change
     */
    private final SideUField sideU = new SideUField();

    /**
     * User-defined takedown group applied to all quotes in the message
     */
    private final GroupIdField groupId = new GroupIdField();

    /**
     * Optional username to scope cancellations to a specific session
     */
    private final TargetCancelUsernameField targetCancelUsername = new TargetCancelUsernameField();

    /**
     * Specifies cancel, block and cancel, or unblock action
     */
    private final BulkActionField bulkAction = new BulkActionField();

    /**
     * Specifies whether orders, quotes, or both are affected
     */
    private final CancelScopeField cancelScope = new CancelScopeField();

    /**
     * Optional MPID to scope cancellations to a specific firm
     */
    private final TargetCancelMpidField targetCancelMpid = new TargetCancelMpidField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolId, mpid, marketMaker, clOrdId, mmSentTime, sideU, groupId, targetCancelUsername, bulkAction, cancelScope, targetCancelMpid);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the SymbolId field
     */
    public SymbolIdField symbolId() {
        return symbolId;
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
     * Client order identifier unique per Username and MPID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * Customer-provided sending time in nanoseconds since epoch
     *
     * @return the MmSentTime field
     */
    public MmSentTimeField mmSentTime() {
        return mmSentTime;
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the SideU field
     */
    public SideUField sideU() {
        return sideU;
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
     * Optional username to scope cancellations to a specific session
     *
     * @return the TargetCancelUsername field
     */
    public TargetCancelUsernameField targetCancelUsername() {
        return targetCancelUsername;
    }

    /**
     * Specifies cancel, block and cancel, or unblock action
     *
     * @return the BulkAction field
     */
    public BulkActionField bulkAction() {
        return bulkAction;
    }

    /**
     * Specifies whether orders, quotes, or both are affected
     *
     * @return the CancelScope field
     */
    public CancelScopeField cancelScope() {
        return cancelScope;
    }

    /**
     * Optional MPID to scope cancellations to a specific firm
     *
     * @return the TargetCancelMpid field
     */
    public TargetCancelMpidField targetCancelMpid() {
        return targetCancelMpid;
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
        return Optional.ofNullable(mmSentTime.value());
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
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!mmSentTime.parse(data, cursor)) {
            return false;
        }
        cursor += MmSentTimeField.BYTE_LENGTH;
        if (!sideU.parse(data, cursor)) {
            return false;
        }
        cursor += SideUField.BYTE_LENGTH;
        if (!groupId.parse(data, cursor)) {
            return false;
        }
        cursor += GroupIdField.BYTE_LENGTH;
        if (!targetCancelUsername.parse(data, cursor)) {
            return false;
        }
        cursor += TargetCancelUsernameField.BYTE_LENGTH;
        if (!bulkAction.parse(data, cursor)) {
            return false;
        }
        cursor += BulkActionField.BYTE_LENGTH;
        if (!cancelScope.parse(data, cursor)) {
            return false;
        }
        cursor += CancelScopeField.BYTE_LENGTH;
        return targetCancelMpid.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = mmSentTime.encode(data, cursor);
        cursor = sideU.encode(data, cursor);
        cursor = groupId.encode(data, cursor);
        cursor = targetCancelUsername.encode(data, cursor);
        cursor = bulkAction.encode(data, cursor);
        cursor = cancelScope.encode(data, cursor);
        cursor = targetCancelMpid.encode(data, cursor);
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
            case "SymbolId" -> Optional.of(symbolId);
            case "Mpid" -> Optional.of(mpid);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "MmSentTime" -> Optional.of(mmSentTime);
            case "SideU" -> Optional.of(sideU);
            case "GroupId" -> Optional.of(groupId);
            case "TargetCancelUsername" -> Optional.of(targetCancelUsername);
            case "BulkAction" -> Optional.of(bulkAction);
            case "CancelScope" -> Optional.of(cancelScope);
            case "TargetCancelMpid" -> Optional.of(targetCancelMpid);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BulkCancelRequestType223Message message)) {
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
        if (!(other instanceof BulkCancelRequestType223Message message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
