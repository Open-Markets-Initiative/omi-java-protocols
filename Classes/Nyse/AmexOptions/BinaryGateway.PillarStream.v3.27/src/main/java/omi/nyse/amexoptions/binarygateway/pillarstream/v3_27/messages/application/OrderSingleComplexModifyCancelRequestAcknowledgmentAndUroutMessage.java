package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.AckTypeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.BitfieldFlowIndicatorField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.BulkActionField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.CancelScopeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.GroupIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.LeavesQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.LocateReqdUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.MarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.OrderIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.OrderQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.OrigClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.PriceField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.ReasonCodeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.RefClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.SideUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.SymbolIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.TargetCancelMpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.TargetCancelUsernameField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.TransactTimeTimestampField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.UserDataField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.PrintOptions;

/**
 * Represents the OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage message from the BinaryGateway protocol.
 *
 * <p>Order Single/Complex Modify/Cancel Request Acknowledgment and UROUT Message</p>
 */
public final class OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Single Complex Modify Cancel Request Acknowledgment And Urout Message";

    /**
     * Exchange application time
     */
    private final TransactTimeTimestampField transactTimeTimestamp = new TransactTimeTimestampField();

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Exchange-assigned identifier of the most recent order
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Client-assigned identifier referencing the incoming modify, cancel, or bulk cancel request
     */
    private final RefClOrdIdField refClOrdId = new RefClOrdIdField();

    /**
     * Original client order ID for cancel/replace; zero for new orders
     */
    private final OrigClOrdIdField origClOrdId = new OrigClOrdIdField();

    /**
     * Order price; net limit price for complex orders
     */
    private final PriceField price = new PriceField();

    /**
     * Total order quantity
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Remaining quantity open on the order
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Optional side change; zero indicates no change
     */
    private final SideUField sideU = new SideUField();

    /**
     * Locate requirement indicator
     */
    private final LocateReqdUField locateReqdU = new LocateReqdUField();

    /**
     * Matching engine reason code qualifying the event
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Acknowledgement event type
     */
    private final AckTypeField ackType = new AckTypeField();

    /**
     * Indicates whether the inbound message was throttled
     */
    private final BitfieldFlowIndicatorField bitfieldFlowIndicator = new BitfieldFlowIndicatorField();

    /**
     * Customer-defined free text with restricted ASCII characters
     */
    private final UserDataField userData = new UserDataField();

    /**
     * User-defined takedown group applied to all quotes in the message
     */
    private final GroupIdField groupId = new GroupIdField();

    /**
     * Market maker identifier required for market maker capacity
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * Optional username to scope cancellations to a specific session
     */
    private final TargetCancelUsernameField targetCancelUsername = new TargetCancelUsernameField();

    /**
     * Optional MPID to scope cancellations to a specific firm
     */
    private final TargetCancelMpidField targetCancelMpid = new TargetCancelMpidField();

    /**
     * Specifies cancel, block and cancel, or unblock action
     */
    private final BulkActionField bulkAction = new BulkActionField();

    /**
     * Specifies whether orders, quotes, or both are affected
     */
    private final CancelScopeField cancelScope = new CancelScopeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTimeTimestamp, symbolId, mpid, orderId, refClOrdId, origClOrdId, price, orderQty, leavesQty, sideU, locateReqdU, reasonCode, ackType, bitfieldFlowIndicator, userData, groupId, marketMaker, targetCancelUsername, targetCancelMpid, bulkAction, cancelScope);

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
     * Exchange-assigned identifier of the most recent order
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Client-assigned identifier referencing the incoming modify, cancel, or bulk cancel request
     *
     * @return the RefClOrdId field
     */
    public RefClOrdIdField refClOrdId() {
        return refClOrdId;
    }

    /**
     * Original client order ID for cancel/replace; zero for new orders
     *
     * @return the OrigClOrdId field
     */
    public OrigClOrdIdField origClOrdId() {
        return origClOrdId;
    }

    /**
     * Order price; net limit price for complex orders
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Total order quantity
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Remaining quantity open on the order
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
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
     * Locate requirement indicator
     *
     * @return the LocateReqdU field
     */
    public LocateReqdUField locateReqdU() {
        return locateReqdU;
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Acknowledgement event type
     *
     * @return the AckType field
     */
    public AckTypeField ackType() {
        return ackType;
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
     * Customer-defined free text with restricted ASCII characters
     *
     * @return the UserData field
     */
    public UserDataField userData() {
        return userData;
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
     * Market maker identifier required for market maker capacity
     *
     * @return the MarketMaker field
     */
    public MarketMakerField marketMaker() {
        return marketMaker;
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
     * Optional MPID to scope cancellations to a specific firm
     *
     * @return the TargetCancelMpid field
     */
    public TargetCancelMpidField targetCancelMpid() {
        return targetCancelMpid;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!transactTimeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeTimestampField.BYTE_LENGTH;
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!refClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += RefClOrdIdField.BYTE_LENGTH;
        if (!origClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigClOrdIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!sideU.parse(data, cursor)) {
            return false;
        }
        cursor += SideUField.BYTE_LENGTH;
        if (!locateReqdU.parse(data, cursor)) {
            return false;
        }
        cursor += LocateReqdUField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!ackType.parse(data, cursor)) {
            return false;
        }
        cursor += AckTypeField.BYTE_LENGTH;
        if (!bitfieldFlowIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BitfieldFlowIndicatorField.BYTE_LENGTH;
        if (!userData.parse(data, cursor)) {
            return false;
        }
        cursor += UserDataField.BYTE_LENGTH;
        if (!groupId.parse(data, cursor)) {
            return false;
        }
        cursor += GroupIdField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!targetCancelUsername.parse(data, cursor)) {
            return false;
        }
        cursor += TargetCancelUsernameField.BYTE_LENGTH;
        if (!targetCancelMpid.parse(data, cursor)) {
            return false;
        }
        cursor += TargetCancelMpidField.BYTE_LENGTH;
        if (!bulkAction.parse(data, cursor)) {
            return false;
        }
        cursor += BulkActionField.BYTE_LENGTH;
        return cancelScope.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = transactTimeTimestamp.encode(data, cursor);
        cursor = symbolId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = refClOrdId.encode(data, cursor);
        cursor = origClOrdId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = sideU.encode(data, cursor);
        cursor = locateReqdU.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = ackType.encode(data, cursor);
        cursor = bitfieldFlowIndicator.encode(data, cursor);
        cursor = userData.encode(data, cursor);
        cursor = groupId.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = targetCancelUsername.encode(data, cursor);
        cursor = targetCancelMpid.encode(data, cursor);
        cursor = bulkAction.encode(data, cursor);
        cursor = cancelScope.encode(data, cursor);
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
            case "TransactTimeTimestamp" -> Optional.of(transactTimeTimestamp);
            case "SymbolId" -> Optional.of(symbolId);
            case "Mpid" -> Optional.of(mpid);
            case "OrderId" -> Optional.of(orderId);
            case "RefClOrdId" -> Optional.of(refClOrdId);
            case "OrigClOrdId" -> Optional.of(origClOrdId);
            case "Price" -> Optional.of(price);
            case "OrderQty" -> Optional.of(orderQty);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "SideU" -> Optional.of(sideU);
            case "LocateReqdU" -> Optional.of(locateReqdU);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "AckType" -> Optional.of(ackType);
            case "BitfieldFlowIndicator" -> Optional.of(bitfieldFlowIndicator);
            case "UserData" -> Optional.of(userData);
            case "GroupId" -> Optional.of(groupId);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "TargetCancelUsername" -> Optional.of(targetCancelUsername);
            case "TargetCancelMpid" -> Optional.of(targetCancelMpid);
            case "BulkAction" -> Optional.of(bulkAction);
            case "CancelScope" -> Optional.of(cancelScope);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage message)) {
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
        if (!(other instanceof OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
