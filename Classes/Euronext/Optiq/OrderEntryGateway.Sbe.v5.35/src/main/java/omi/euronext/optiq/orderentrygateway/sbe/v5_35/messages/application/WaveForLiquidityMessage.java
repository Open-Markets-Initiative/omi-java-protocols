package omi.euronext.optiq.orderentrygateway.sbe.v5_35.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.ClMsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.EmmField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.IoiIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.IoiQualityIndicationField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.IoiQuantityField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.IoiSideField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.IoiTransactionTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.OrderQuantityField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.OriginalIoiidField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.SendingTimeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.TargetCounterpartiesField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.types.PrintOptions;

/**
 * Represents the WaveForLiquidityMessage message from the OrderEntryGateway protocol.
 *
 * <p>WaveForLiquidityMessage</p>
 */
public final class WaveForLiquidityMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Wave For Liquidity Message";

    /**
     * clMsgSeqNum
     */
    private final ClMsgSeqNumField clMsgSeqNum = new ClMsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * sendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * iOIID
     */
    private final IoiIdField ioiId = new IoiIdField();

    /**
     * iOITransactionType
     */
    private final IoiTransactionTypeField ioiTransactionType = new IoiTransactionTypeField();

    /**
     * originalIOIID
     */
    private final OriginalIoiidField originalIoiid = new OriginalIoiidField();

    /**
     * TargetCounterparties_set bit set
     */
    private final TargetCounterpartiesField targetCounterparties = new TargetCounterpartiesField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * iOISide
     */
    private final IoiSideField ioiSide = new IoiSideField();

    /**
     * orderQuantity
     */
    private final OrderQuantityField orderQuantity = new OrderQuantityField();

    /**
     * iOIQuantity
     */
    private final IoiQuantityField ioiQuantity = new IoiQuantityField();

    /**
     * iOIQualityIndication
     */
    private final IoiQualityIndicationField ioiQualityIndication = new IoiQualityIndicationField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clMsgSeqNum, firmId, sendingTime, ioiId, ioiTransactionType, originalIoiid, targetCounterparties, symbolIndex, emm, ioiSide, orderQuantity, ioiQuantity, ioiQualityIndication);

    private byte[] buffer;

    private boolean decoded;

    /**
     * clMsgSeqNum
     *
     * @return the ClMsgSeqNum field
     */
    public ClMsgSeqNumField clMsgSeqNum() {
        return clMsgSeqNum;
    }

    /**
     * firmID
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * sendingTime
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * iOIID
     *
     * @return the IoiId field
     */
    public IoiIdField ioiId() {
        return ioiId;
    }

    /**
     * iOITransactionType
     *
     * @return the IoiTransactionType field
     */
    public IoiTransactionTypeField ioiTransactionType() {
        return ioiTransactionType;
    }

    /**
     * originalIOIID
     *
     * @return the OriginalIoiid field
     */
    public OriginalIoiidField originalIoiid() {
        return originalIoiid;
    }

    /**
     * TargetCounterparties_set bit set
     *
     * @return the TargetCounterparties field
     */
    public TargetCounterpartiesField targetCounterparties() {
        return targetCounterparties;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * eMM
     *
     * @return the Emm field
     */
    public EmmField emm() {
        return emm;
    }

    /**
     * iOISide
     *
     * @return the IoiSide field
     */
    public IoiSideField ioiSide() {
        return ioiSide;
    }

    /**
     * orderQuantity
     *
     * @return the OrderQuantity field
     */
    public OrderQuantityField orderQuantity() {
        return orderQuantity;
    }

    /**
     * iOIQuantity
     *
     * @return the IoiQuantity field
     */
    public IoiQuantityField ioiQuantity() {
        return ioiQuantity;
    }

    /**
     * iOIQualityIndication
     *
     * @return the IoiQualityIndication field
     */
    public IoiQualityIndicationField ioiQualityIndication() {
        return ioiQualityIndication;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!clMsgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ClMsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!ioiId.parse(data, cursor)) {
            return false;
        }
        cursor += IoiIdField.BYTE_LENGTH;
        if (!ioiTransactionType.parse(data, cursor)) {
            return false;
        }
        cursor += IoiTransactionTypeField.BYTE_LENGTH;
        if (!originalIoiid.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalIoiidField.BYTE_LENGTH;
        if (!targetCounterparties.parse(data, cursor)) {
            return false;
        }
        cursor += TargetCounterpartiesField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!ioiSide.parse(data, cursor)) {
            return false;
        }
        cursor += IoiSideField.BYTE_LENGTH;
        if (!orderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQuantityField.BYTE_LENGTH;
        if (!ioiQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += IoiQuantityField.BYTE_LENGTH;
        return ioiQualityIndication.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clMsgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        cursor = ioiId.encode(data, cursor);
        cursor = ioiTransactionType.encode(data, cursor);
        cursor = originalIoiid.encode(data, cursor);
        cursor = targetCounterparties.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = ioiSide.encode(data, cursor);
        cursor = orderQuantity.encode(data, cursor);
        cursor = ioiQuantity.encode(data, cursor);
        cursor = ioiQualityIndication.encode(data, cursor);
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
            case "ClMsgSeqNum" -> Optional.of(clMsgSeqNum);
            case "FirmId" -> Optional.of(firmId);
            case "SendingTime" -> Optional.of(sendingTime);
            case "IoiId" -> Optional.of(ioiId);
            case "IoiTransactionType" -> Optional.of(ioiTransactionType);
            case "OriginalIoiid" -> Optional.of(originalIoiid);
            case "TargetCounterparties" -> Optional.of(targetCounterparties);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Emm" -> Optional.of(emm);
            case "IoiSide" -> Optional.of(ioiSide);
            case "OrderQuantity" -> Optional.of(orderQuantity);
            case "IoiQuantity" -> Optional.of(ioiQuantity);
            case "IoiQualityIndication" -> Optional.of(ioiQualityIndication);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof WaveForLiquidityMessage message)) {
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
        if (!(other instanceof WaveForLiquidityMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
