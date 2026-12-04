package omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.ExecTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.FcmIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.OrdIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.OrderNoField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.OriMessageTypeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.PartIdField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.RptSeqField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.SideField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.UserDefineField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.fields.WideStatusCodeField;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.structs.SubHdr;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.PrintOptions;

/**
 * Represents the FlexErrorReportMessage message from the OrderEntry protocol.
 *
 * <p>FLEX Error Report, with which Taifex rejects a FLEX order, quote or inquiry.</p>
 */
public final class FlexErrorReportMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u00CB';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 47;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Flex Error Report Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 35, 12 };

    /**
     * Partition ID, referring to Section 3.6.
     */
    private final PartIdField partId = new PartIdField();

    /**
     * Original message code, the code of the message this error reports on.
     */
    private final OriMessageTypeField oriMessageType = new OriMessageTypeField();

    /**
     * Status code, referring to the Error Message Table.
     */
    private final WideStatusCodeField wideStatusCode = new WideStatusCodeField();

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
     * Report sequence No.
     */
    private final RptSeqField rptSeq = new RptSeqField();

    /**
     * Buy/sell code.
     */
    private final SideField side = new SideField();

    /**
     * Tmp Expanded Message Header, which assigns different functionalities to a MessageType by defining additional subcategories for it
     */
    private final SubHdr subHdr = new SubHdr();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(subHdr.fields(), List.<Field>of(partId), List.<Field>of(oriMessageType), List.<Field>of(wideStatusCode), List.<Field>of(execType), List.<Field>of(fcmId), List.<Field>of(orderNo), List.<Field>of(ordId), List.<Field>of(userDefine), List.<Field>of(rptSeq), List.<Field>of(side)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Partition ID, referring to Section 3.6.
     *
     * @return the PartId field
     */
    public PartIdField partId() {
        return partId;
    }

    /**
     * Original message code, the code of the message this error reports on.
     *
     * @return the OriMessageType field
     */
    public OriMessageTypeField oriMessageType() {
        return oriMessageType;
    }

    /**
     * Status code, referring to the Error Message Table.
     *
     * @return the WideStatusCode field
     */
    public WideStatusCodeField wideStatusCode() {
        return wideStatusCode;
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
     * Report sequence No.
     *
     * @return the RptSeq field
     */
    public RptSeqField rptSeq() {
        return rptSeq;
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
     * Tmp Expanded Message Header, which assigns different functionalities to a MessageType by defining additional subcategories for it
     *
     * @return the SubHdr record
     */
    public SubHdr subHdr() {
        return subHdr;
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
        if (!subHdr.parseFrom(data, cursor, end - 41)) {
            return false;
        }
        cursor += subHdr.byteLength();
        if (!partId.parse(data, cursor)) {
            return false;
        }
        cursor += PartIdField.BYTE_LENGTH;
        if (!oriMessageType.parse(data, cursor)) {
            return false;
        }
        cursor += OriMessageTypeField.BYTE_LENGTH;
        if (!wideStatusCode.parse(data, cursor)) {
            return false;
        }
        cursor += WideStatusCodeField.BYTE_LENGTH;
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
        if (!rptSeq.parse(data, cursor)) {
            return false;
        }
        cursor += RptSeqField.BYTE_LENGTH;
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
        cursor = subHdr.encode(data, cursor);
        cursor = partId.encode(data, cursor);
        cursor = oriMessageType.encode(data, cursor);
        cursor = wideStatusCode.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = fcmId.encode(data, cursor);
        cursor = orderNo.encode(data, cursor);
        cursor = ordId.encode(data, cursor);
        cursor = userDefine.encode(data, cursor);
        cursor = rptSeq.encode(data, cursor);
        cursor = side.encode(data, cursor);
        if (buffer != null && buffer.length >= 47) {
            System.arraycopy(buffer, 35, data, cursor, 12); // padding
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
        subHdr.clear();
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
            case "PartId" -> Optional.of(partId);
            case "OriMessageType" -> Optional.of(oriMessageType);
            case "WideStatusCode" -> Optional.of(wideStatusCode);
            case "ExecType" -> Optional.of(execType);
            case "FcmId" -> Optional.of(fcmId);
            case "OrderNo" -> Optional.of(orderNo);
            case "OrdId" -> Optional.of(ordId);
            case "UserDefine" -> Optional.of(userDefine);
            case "RptSeq" -> Optional.of(rptSeq);
            case "Side" -> Optional.of(side);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FlexErrorReportMessage message)) {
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
        if (!(other instanceof FlexErrorReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
