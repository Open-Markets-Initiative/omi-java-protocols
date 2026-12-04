package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.BeforeQtyField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.ExecTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.FcmIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.LeavesQtyField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.OrdIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.OrderNoField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.PositionEffectField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.PriceField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.ProtocolTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.RptSeqField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.SideField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.StatusCodeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.UniqIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.UserDefineField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.groups.BothLegPxsEntry;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.groups.BothLegPxsList;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.groups.BothLegQtysEntry;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.groups.BothLegQtysList;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.structs.TransactTimeMsgTime;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.PrintOptions;

/**
 * Represents the CondensedVersionOrderStatusReportMessage message from the OrderEntry protocol.
 *
 * <p>Order status report in its condensed version, which a session receives in place of R02 and R32 when it entered 6 in the ap_code of its request logon.</p>
 */
public final class CondensedVersionOrderStatusReportMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'z';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Condensed Version Order Status Report Message";

    /**
     * The number of entries that BothLegPxs carries on the wire.
     */
    public static final int BOTH_LEG_PXS_COUNT = 2;

    /**
     * The number of entries that BothLegQtys carries on the wire.
     */
    public static final int BOTH_LEG_QTYS_COUNT = 2;

    /**
     * Status code, referring to the Error Message Tables.
     */
    private final StatusCodeField statusCode = new StatusCodeField();

    /**
     * Execution type.
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     */
    private final FcmIdField fcmId = new FcmIdField();

    /**
     * Order No, whose five characters may all be alphanumeric.
     */
    private final OrderNoField orderNo = new OrderNoField();

    /**
     * Order serial No, a number of at most seven digits.
     */
    private final OrdIdField ordId = new OrdIdField();

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     */
    private final UserDefineField userDefine = new UserDefineField();

    /**
     * Buy/sell code.
     */
    private final SideField side = new SideField();

    /**
     * Open/offset code.
     */
    private final PositionEffectField positionEffect = new PositionEffectField();

    /**
     * Remaining quantity.
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Remaining order quantity before match.
     */
    private final BeforeQtyField beforeQty = new BeforeQtyField();

    /**
     * Unique ID, a system unique No assigned to the order reply of each order.
     */
    private final UniqIdField uniqId = new UniqIdField();

    /**
     * Report sequence No.
     */
    private final RptSeqField rptSeq = new RptSeqField();

    /**
     * Source of new order data, distinguishing the protocol the order was placed over.
     */
    private final ProtocolTypeField protocolType = new ProtocolTypeField();

    /**
     * Order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     */
    private final PriceField price = new PriceField();

    /**
     * Execution price for both legs.
     */
    private final BothLegPxsList bothLegPxs = new BothLegPxsList(BOTH_LEG_PXS_COUNT);

    /**
     * Quantity executed for both legs.
     */
    private final BothLegQtysList bothLegQtys = new BothLegQtysList(BOTH_LEG_QTYS_COUNT);

    /**
     * Tmp time format, the seconds since the epoch and the thousandth of a second
     */
    private final TransactTimeMsgTime transactTimeMsgTime = new TransactTimeMsgTime();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(statusCode), List.<Field>of(execType), List.<Field>of(fcmId), List.<Field>of(orderNo), List.<Field>of(ordId), List.<Field>of(userDefine), List.<Field>of(side), List.<Field>of(positionEffect), List.<Field>of(leavesQty), List.<Field>of(beforeQty), transactTimeMsgTime.fields(), List.<Field>of(uniqId), List.<Field>of(rptSeq), List.<Field>of(protocolType), List.<Field>of(price)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the StatusCode field
     */
    public StatusCodeField statusCode() {
        return statusCode;
    }

    /**
     * Execution type.
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the FcmId field
     */
    public FcmIdField fcmId() {
        return fcmId;
    }

    /**
     * Order No, whose five characters may all be alphanumeric.
     *
     * @return the OrderNo field
     */
    public OrderNoField orderNo() {
        return orderNo;
    }

    /**
     * Order serial No, a number of at most seven digits.
     *
     * @return the OrdId field
     */
    public OrdIdField ordId() {
        return ordId;
    }

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     *
     * @return the UserDefine field
     */
    public UserDefineField userDefine() {
        return userDefine;
    }

    /**
     * Buy/sell code.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Open/offset code.
     *
     * @return the PositionEffect field
     */
    public PositionEffectField positionEffect() {
        return positionEffect;
    }

    /**
     * Remaining quantity.
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Remaining order quantity before match.
     *
     * @return the BeforeQty field
     */
    public BeforeQtyField beforeQty() {
        return beforeQty;
    }

    /**
     * Unique ID, a system unique No assigned to the order reply of each order.
     *
     * @return the UniqId field
     */
    public UniqIdField uniqId() {
        return uniqId;
    }

    /**
     * Report sequence No.
     *
     * @return the RptSeq field
     */
    public RptSeqField rptSeq() {
        return rptSeq;
    }

    /**
     * Source of new order data, distinguishing the protocol the order was placed over.
     *
     * @return the ProtocolType field
     */
    public ProtocolTypeField protocolType() {
        return protocolType;
    }

    /**
     * Order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Execution price for both legs.
     *
     * <p>This list always holds 2 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the BothLegPxs entries
     */
    public BothLegPxsList bothLegPxs() {
        return bothLegPxs;
    }

    /**
     * Quantity executed for both legs.
     *
     * <p>This list always holds 2 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the BothLegQtys entries
     */
    public BothLegQtysList bothLegQtys() {
        return bothLegQtys;
    }

    /**
     * Tmp time format, the seconds since the epoch and the thousandth of a second
     *
     * @return the TransactTimeMsgTime record
     */
    public TransactTimeMsgTime transactTimeMsgTime() {
        return transactTimeMsgTime;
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
        if (!statusCode.parse(data, cursor)) {
            return false;
        }
        cursor += StatusCodeField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!fcmId.parse(data, cursor)) {
            return false;
        }
        cursor += FcmIdField.BYTE_LENGTH;
        if (!orderNo.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNoField.BYTE_LENGTH;
        if (!ordId.parse(data, cursor)) {
            return false;
        }
        cursor += OrdIdField.BYTE_LENGTH;
        if (!userDefine.parse(data, cursor)) {
            return false;
        }
        cursor += UserDefineField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!positionEffect.parse(data, cursor)) {
            return false;
        }
        cursor += PositionEffectField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!beforeQty.parse(data, cursor)) {
            return false;
        }
        cursor += BeforeQtyField.BYTE_LENGTH;
        if (!bothLegPxs.parse(data, cursor, end - 23, BOTH_LEG_PXS_COUNT)) {
            return false;
        }
        cursor += bothLegPxs.byteLength();
        if (!bothLegQtys.parse(data, cursor, end - 19, BOTH_LEG_QTYS_COUNT)) {
            return false;
        }
        cursor += bothLegQtys.byteLength();
        if (!transactTimeMsgTime.parseFrom(data, cursor, end - 13)) {
            return false;
        }
        cursor += transactTimeMsgTime.byteLength();
        if (!uniqId.parse(data, cursor)) {
            return false;
        }
        cursor += UniqIdField.BYTE_LENGTH;
        if (!rptSeq.parse(data, cursor)) {
            return false;
        }
        cursor += RptSeqField.BYTE_LENGTH;
        if (!protocolType.parse(data, cursor)) {
            return false;
        }
        cursor += ProtocolTypeField.BYTE_LENGTH;
        return price.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = statusCode.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = fcmId.encode(data, cursor);
        cursor = orderNo.encode(data, cursor);
        cursor = ordId.encode(data, cursor);
        cursor = userDefine.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = positionEffect.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = beforeQty.encode(data, cursor);
        cursor = bothLegPxs.encode(data, cursor);
        cursor = bothLegQtys.encode(data, cursor);
        cursor = transactTimeMsgTime.encode(data, cursor);
        cursor = uniqId.encode(data, cursor);
        cursor = rptSeq.encode(data, cursor);
        cursor = protocolType.encode(data, cursor);
        cursor = price.encode(data, cursor);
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
        bothLegPxs.clear();
        bothLegQtys.clear();
        transactTimeMsgTime.clear();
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
        if (!bothLegPxs.isRecognized()) {
            return false;
        }
        return bothLegQtys.isRecognized();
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
        if (!bothLegPxs.isValid()) {
            return false;
        }
        if (!bothLegQtys.isValid()) {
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
        if (!statusCode.isDecoded()) {
            return Optional.of(statusCode);
        }
        if (!execType.isDecoded()) {
            return Optional.of(execType);
        }
        if (!fcmId.isDecoded()) {
            return Optional.of(fcmId);
        }
        if (!orderNo.isDecoded()) {
            return Optional.of(orderNo);
        }
        if (!ordId.isDecoded()) {
            return Optional.of(ordId);
        }
        if (!userDefine.isDecoded()) {
            return Optional.of(userDefine);
        }
        if (!side.isDecoded()) {
            return Optional.of(side);
        }
        if (!positionEffect.isDecoded()) {
            return Optional.of(positionEffect);
        }
        if (!leavesQty.isDecoded()) {
            return Optional.of(leavesQty);
        }
        if (!beforeQty.isDecoded()) {
            return Optional.of(beforeQty);
        }
        if (!bothLegPxs.isDecoded()) {
            return bothLegPxs.failedEntry().flatMap(BothLegPxsEntry::failedAt);
        }
        if (!bothLegQtys.isDecoded()) {
            return bothLegQtys.failedEntry().flatMap(BothLegQtysEntry::failedAt);
        }
        if (!transactTimeMsgTime.isDecoded()) {
            return transactTimeMsgTime.failedAt();
        }
        if (!uniqId.isDecoded()) {
            return Optional.of(uniqId);
        }
        if (!rptSeq.isDecoded()) {
            return Optional.of(rptSeq);
        }
        if (!protocolType.isDecoded()) {
            return Optional.of(protocolType);
        }
        if (!price.isDecoded()) {
            return Optional.of(price);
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
            case "StatusCode" -> Optional.of(statusCode);
            case "ExecType" -> Optional.of(execType);
            case "FcmId" -> Optional.of(fcmId);
            case "OrderNo" -> Optional.of(orderNo);
            case "OrdId" -> Optional.of(ordId);
            case "UserDefine" -> Optional.of(userDefine);
            case "Side" -> Optional.of(side);
            case "PositionEffect" -> Optional.of(positionEffect);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "BeforeQty" -> Optional.of(beforeQty);
            case "UniqId" -> Optional.of(uniqId);
            case "RptSeq" -> Optional.of(rptSeq);
            case "ProtocolType" -> Optional.of(protocolType);
            case "Price" -> Optional.of(price);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CondensedVersionOrderStatusReportMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(bothLegPxs.diffFields(message.bothLegPxs));
        changed.addAll(bothLegQtys.diffFields(message.bothLegQtys));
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
            bothLegPxs.toFormattedString(builder, options);
            builder.append(", ");
            bothLegQtys.toFormattedString(builder, options);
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
        bothLegPxs.toFormattedString(builder, nested);
        bothLegQtys.toFormattedString(builder, nested);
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
        if (!(other instanceof CondensedVersionOrderStatusReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && bothLegPxs.equals(message.bothLegPxs) && bothLegQtys.equals(message.bothLegQtys);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, bothLegPxs, bothLegQtys);
    }
}
