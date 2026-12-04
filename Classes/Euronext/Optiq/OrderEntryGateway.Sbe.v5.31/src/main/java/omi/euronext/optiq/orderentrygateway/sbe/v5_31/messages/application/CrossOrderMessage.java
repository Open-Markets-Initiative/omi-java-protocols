package omi.euronext.optiq.orderentrygateway.sbe.v5_31.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.ClMsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.ClientOrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.EmmField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.ExecutionWithinFirmShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.MessagePriceNotationField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.MifidIndicatorsField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.NonExecutingClientIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.OrderActorTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.OrderPxField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.OrderQtyField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.OrderTolerablePriceField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.OrderTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.SendingTimeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.SideField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.structs.CrossClearingFieldsGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.structs.CrossStrategyFieldsGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.structs.FreeTextGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.structs.MifidShortCodesGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.types.PrintOptions;

/**
 * Represents the CrossOrderMessage message from the OrderEntryGateway protocol.
 *
 * <p>CrossOrderMessage</p>
 */
public final class CrossOrderMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 76;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Cross Order Message";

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
     * clientOrderID
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * orderType
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * orderPx
     */
    private final OrderPxField orderPx = new OrderPxField();

    /**
     * orderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * executionWithinFirmShortCode
     */
    private final ExecutionWithinFirmShortCodeField executionWithinFirmShortCode = new ExecutionWithinFirmShortCodeField();

    /**
     * MiFIDIndicators_set bit set
     */
    private final MifidIndicatorsField mifidIndicators = new MifidIndicatorsField();

    /**
     * nonExecutingClientID
     */
    private final NonExecutingClientIdField nonExecutingClientId = new NonExecutingClientIdField();

    /**
     * orderActorType
     */
    private final OrderActorTypeField orderActorType = new OrderActorTypeField();

    /**
     * messagePriceNotation
     */
    private final MessagePriceNotationField messagePriceNotation = new MessagePriceNotationField();

    /**
     * orderTolerablePrice
     */
    private final OrderTolerablePriceField orderTolerablePrice = new OrderTolerablePriceField();

    /**
     * FreeTextSection Block
     */
    private final FreeTextGroups freeTextGroups = new FreeTextGroups();

    /**
     * MiFIDShortcodes Block
     */
    private final MifidShortCodesGroups mifidShortCodesGroups = new MifidShortCodesGroups();

    /**
     * ClearingFieldsX Block
     */
    private final CrossClearingFieldsGroups crossClearingFieldsGroups = new CrossClearingFieldsGroups();

    /**
     * StrategyFields Block
     */
    private final CrossStrategyFieldsGroups crossStrategyFieldsGroups = new CrossStrategyFieldsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clMsgSeqNum, firmId, sendingTime, clientOrderId, symbolIndex, emm, side, orderType, orderPx, orderQty, executionWithinFirmShortCode, mifidIndicators, nonExecutingClientId, orderActorType, messagePriceNotation, orderTolerablePrice);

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
     * clientOrderID
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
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
     * side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * orderType
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * orderPx
     *
     * @return the OrderPx field
     */
    public OrderPxField orderPx() {
        return orderPx;
    }

    /**
     * orderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the ExecutionWithinFirmShortCode field
     */
    public ExecutionWithinFirmShortCodeField executionWithinFirmShortCode() {
        return executionWithinFirmShortCode;
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the MifidIndicators field
     */
    public MifidIndicatorsField mifidIndicators() {
        return mifidIndicators;
    }

    /**
     * nonExecutingClientID
     *
     * @return the NonExecutingClientId field
     */
    public NonExecutingClientIdField nonExecutingClientId() {
        return nonExecutingClientId;
    }

    /**
     * orderActorType
     *
     * @return the OrderActorType field
     */
    public OrderActorTypeField orderActorType() {
        return orderActorType;
    }

    /**
     * messagePriceNotation
     *
     * @return the MessagePriceNotation field
     */
    public MessagePriceNotationField messagePriceNotation() {
        return messagePriceNotation;
    }

    /**
     * orderTolerablePrice
     *
     * @return the OrderTolerablePrice field
     */
    public OrderTolerablePriceField orderTolerablePrice() {
        return orderTolerablePrice;
    }

    /**
     * FreeTextSection Block
     *
     * @return the FreeTextGroups record
     */
    public FreeTextGroups freeTextGroups() {
        return freeTextGroups;
    }

    /**
     * MiFIDShortcodes Block
     *
     * @return the MifidShortCodesGroups record
     */
    public MifidShortCodesGroups mifidShortCodesGroups() {
        return mifidShortCodesGroups;
    }

    /**
     * ClearingFieldsX Block
     *
     * @return the CrossClearingFieldsGroups record
     */
    public CrossClearingFieldsGroups crossClearingFieldsGroups() {
        return crossClearingFieldsGroups;
    }

    /**
     * StrategyFields Block
     *
     * @return the CrossStrategyFieldsGroups record
     */
    public CrossStrategyFieldsGroups crossStrategyFieldsGroups() {
        return crossStrategyFieldsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + freeTextGroups.byteLength() - FreeTextGroups.MINIMUM_BYTE_LENGTH + mifidShortCodesGroups.byteLength() - MifidShortCodesGroups.MINIMUM_BYTE_LENGTH + crossClearingFieldsGroups.byteLength() - CrossClearingFieldsGroups.MINIMUM_BYTE_LENGTH + crossStrategyFieldsGroups.byteLength() - CrossStrategyFieldsGroups.MINIMUM_BYTE_LENGTH;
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
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!orderPx.parse(data, cursor)) {
            return false;
        }
        cursor += OrderPxField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!executionWithinFirmShortCode.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionWithinFirmShortCodeField.BYTE_LENGTH;
        if (!mifidIndicators.parse(data, cursor)) {
            return false;
        }
        cursor += MifidIndicatorsField.BYTE_LENGTH;
        if (!nonExecutingClientId.parse(data, cursor)) {
            return false;
        }
        cursor += NonExecutingClientIdField.BYTE_LENGTH;
        if (!orderActorType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderActorTypeField.BYTE_LENGTH;
        if (!messagePriceNotation.parse(data, cursor)) {
            return false;
        }
        cursor += MessagePriceNotationField.BYTE_LENGTH;
        if (!orderTolerablePrice.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTolerablePriceField.BYTE_LENGTH;
        if (!freeTextGroups.parseFrom(data, cursor, end - 6)) {
            return false;
        }
        cursor += freeTextGroups.byteLength();
        if (end - cursor < 6) {
            return false;
        }
        if (!mifidShortCodesGroups.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += mifidShortCodesGroups.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!crossClearingFieldsGroups.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += crossClearingFieldsGroups.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!crossStrategyFieldsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += crossStrategyFieldsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = clMsgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = orderPx.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = executionWithinFirmShortCode.encode(data, cursor);
        cursor = mifidIndicators.encode(data, cursor);
        cursor = nonExecutingClientId.encode(data, cursor);
        cursor = orderActorType.encode(data, cursor);
        cursor = messagePriceNotation.encode(data, cursor);
        cursor = orderTolerablePrice.encode(data, cursor);
        cursor = freeTextGroups.encode(data, cursor);
        cursor = mifidShortCodesGroups.encode(data, cursor);
        cursor = crossClearingFieldsGroups.encode(data, cursor);
        cursor = crossStrategyFieldsGroups.encode(data, cursor);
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
        freeTextGroups.clear();
        mifidShortCodesGroups.clear();
        crossClearingFieldsGroups.clear();
        crossStrategyFieldsGroups.clear();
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
        if (!freeTextGroups.isRecognized()) {
            return false;
        }
        if (!mifidShortCodesGroups.isRecognized()) {
            return false;
        }
        if (!crossClearingFieldsGroups.isRecognized()) {
            return false;
        }
        return crossStrategyFieldsGroups.isRecognized();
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
        if (!freeTextGroups.isValid()) {
            return false;
        }
        if (!mifidShortCodesGroups.isValid()) {
            return false;
        }
        if (!crossClearingFieldsGroups.isValid()) {
            return false;
        }
        if (!crossStrategyFieldsGroups.isValid()) {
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
        if (!clMsgSeqNum.isDecoded()) {
            return Optional.of(clMsgSeqNum);
        }
        if (!firmId.isDecoded()) {
            return Optional.of(firmId);
        }
        if (!sendingTime.isDecoded()) {
            return Optional.of(sendingTime);
        }
        if (!clientOrderId.isDecoded()) {
            return Optional.of(clientOrderId);
        }
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!emm.isDecoded()) {
            return Optional.of(emm);
        }
        if (!side.isDecoded()) {
            return Optional.of(side);
        }
        if (!orderType.isDecoded()) {
            return Optional.of(orderType);
        }
        if (!orderPx.isDecoded()) {
            return Optional.of(orderPx);
        }
        if (!orderQty.isDecoded()) {
            return Optional.of(orderQty);
        }
        if (!executionWithinFirmShortCode.isDecoded()) {
            return Optional.of(executionWithinFirmShortCode);
        }
        if (!mifidIndicators.isDecoded()) {
            return Optional.of(mifidIndicators);
        }
        if (!nonExecutingClientId.isDecoded()) {
            return Optional.of(nonExecutingClientId);
        }
        if (!orderActorType.isDecoded()) {
            return Optional.of(orderActorType);
        }
        if (!messagePriceNotation.isDecoded()) {
            return Optional.of(messagePriceNotation);
        }
        if (!orderTolerablePrice.isDecoded()) {
            return Optional.of(orderTolerablePrice);
        }
        if (!freeTextGroups.isDecoded()) {
            return freeTextGroups.failedAt();
        }
        if (!mifidShortCodesGroups.isDecoded()) {
            return mifidShortCodesGroups.failedAt();
        }
        if (!crossClearingFieldsGroups.isDecoded()) {
            return crossClearingFieldsGroups.failedAt();
        }
        if (!crossStrategyFieldsGroups.isDecoded()) {
            return crossStrategyFieldsGroups.failedAt();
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
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Emm" -> Optional.of(emm);
            case "Side" -> Optional.of(side);
            case "OrderType" -> Optional.of(orderType);
            case "OrderPx" -> Optional.of(orderPx);
            case "OrderQty" -> Optional.of(orderQty);
            case "ExecutionWithinFirmShortCode" -> Optional.of(executionWithinFirmShortCode);
            case "MifidIndicators" -> Optional.of(mifidIndicators);
            case "NonExecutingClientId" -> Optional.of(nonExecutingClientId);
            case "OrderActorType" -> Optional.of(orderActorType);
            case "MessagePriceNotation" -> Optional.of(messagePriceNotation);
            case "OrderTolerablePrice" -> Optional.of(orderTolerablePrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CrossOrderMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(freeTextGroups.diffFields(message.freeTextGroups));
        changed.addAll(mifidShortCodesGroups.diffFields(message.mifidShortCodesGroups));
        changed.addAll(crossClearingFieldsGroups.diffFields(message.crossClearingFieldsGroups));
        changed.addAll(crossStrategyFieldsGroups.diffFields(message.crossStrategyFieldsGroups));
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
            freeTextGroups.toFormattedString(builder, options);
            builder.append(", ");
            mifidShortCodesGroups.toFormattedString(builder, options);
            builder.append(", ");
            crossClearingFieldsGroups.toFormattedString(builder, options);
            builder.append(", ");
            crossStrategyFieldsGroups.toFormattedString(builder, options);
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
        freeTextGroups.toFormattedString(builder, nested);
        mifidShortCodesGroups.toFormattedString(builder, nested);
        crossClearingFieldsGroups.toFormattedString(builder, nested);
        crossStrategyFieldsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof CrossOrderMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && freeTextGroups.equals(message.freeTextGroups) && mifidShortCodesGroups.equals(message.mifidShortCodesGroups) && crossClearingFieldsGroups.equals(message.crossClearingFieldsGroups) && crossStrategyFieldsGroups.equals(message.crossStrategyFieldsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, freeTextGroups, mifidShortCodesGroups, crossClearingFieldsGroups, crossStrategyFieldsGroups);
    }
}
