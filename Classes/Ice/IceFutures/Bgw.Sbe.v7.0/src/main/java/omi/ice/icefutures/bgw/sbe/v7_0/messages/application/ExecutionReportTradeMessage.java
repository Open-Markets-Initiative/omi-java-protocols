package omi.ice.icefutures.bgw.sbe.v7_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.ClOrdIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.ClearingAccountOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.ClearingFirmOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.CrossIDOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.CrossTypeOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.CumQtyField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.DeliveryEndDateField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.DeliveryStartDateField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.ExecIDIntField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.ExecRefIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.ExecTypeField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.LastParPxField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.LastPxField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.LastSharesField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.LeavesQtyField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.LinkExecIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.MemoField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.NoLegExecutionsField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.NumOfLotsField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.OrdTypeField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.OrderIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.OriginatorUserIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.SecondaryExecIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.SideField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.SymbolField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.TradeFlagsField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.TradeTypeField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.TransactTimeField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.WaiverIndicatorField;
import omi.ice.icefutures.bgw.sbe.v7_0.structs.OrigOrderId;
import omi.ice.icefutures.bgw.sbe.v7_0.types.Field;
import omi.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.ice.icefutures.bgw.sbe.v7_0.types.PrintOptions;

/**
 * Represents the ExecutionReportTradeMessage message from the Bgw protocol.
 *
 * <p>ExecutionReport_TradeMessage</p>
 */
public final class ExecutionReportTradeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 227;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Trade Message";

    /**
     * originatorUserID
     */
    private final OriginatorUserIdField originatorUserId = new OriginatorUserIdField();

    /**
     * execID
     */
    private final ExecIDIntField execIDInt = new ExecIDIntField();

    /**
     * clOrdID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * ordType
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * orderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * leavesQty
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * cumQty
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * lastPx
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * lastShares
     */
    private final LastSharesField lastShares = new LastSharesField();

    /**
     * transactTime
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * numOfLots
     */
    private final NumOfLotsField numOfLots = new NumOfLotsField();

    /**
     * execType
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * TradeFlags bit set
     */
    private final TradeFlagsField tradeFlags = new TradeFlagsField();

    /**
     * clearingFirm
     */
    private final ClearingFirmOptionalField clearingFirmOptional = new ClearingFirmOptionalField();

    /**
     * clearingAccount
     */
    private final ClearingAccountOptionalField clearingAccountOptional = new ClearingAccountOptionalField();

    /**
     * memo
     */
    private final MemoField memo = new MemoField();

    /**
     * execRefID
     */
    private final ExecRefIdField execRefId = new ExecRefIdField();

    /**
     * noLegExecutions
     */
    private final NoLegExecutionsField noLegExecutions = new NoLegExecutionsField();

    /**
     * secondaryExecID
     */
    private final SecondaryExecIdField secondaryExecId = new SecondaryExecIdField();

    /**
     * linkExecID
     */
    private final LinkExecIdField linkExecId = new LinkExecIdField();

    /**
     * lastParPx
     */
    private final LastParPxField lastParPx = new LastParPxField();

    /**
     * deliveryStartDate
     */
    private final DeliveryStartDateField deliveryStartDate = new DeliveryStartDateField();

    /**
     * deliveryEndDate
     */
    private final DeliveryEndDateField deliveryEndDate = new DeliveryEndDateField();

    /**
     * crossID
     */
    private final CrossIDOptionalField crossIDOptional = new CrossIDOptionalField();

    /**
     * crossType
     */
    private final CrossTypeOptionalField crossTypeOptional = new CrossTypeOptionalField();

    /**
     * waiverIndicator
     */
    private final WaiverIndicatorField waiverIndicator = new WaiverIndicatorField();

    /**
     * tradeType
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * ExecutionReport_NewMessage
     */
    private final OrigOrderId origOrderId = new OrigOrderId();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(originatorUserId), List.<Field>of(execIDInt), List.<Field>of(clOrdId), List.<Field>of(symbol), List.<Field>of(ordType), List.<Field>of(side), List.<Field>of(orderId), origOrderId.fields(), List.<Field>of(leavesQty), List.<Field>of(cumQty), List.<Field>of(lastPx), List.<Field>of(lastShares), List.<Field>of(transactTime), List.<Field>of(numOfLots), List.<Field>of(execType), List.<Field>of(tradeFlags), List.<Field>of(clearingFirmOptional), List.<Field>of(clearingAccountOptional), List.<Field>of(memo), List.<Field>of(execRefId), List.<Field>of(noLegExecutions), List.<Field>of(secondaryExecId), List.<Field>of(linkExecId), List.<Field>of(lastParPx), List.<Field>of(deliveryStartDate), List.<Field>of(deliveryEndDate), List.<Field>of(crossIDOptional), List.<Field>of(crossTypeOptional), List.<Field>of(waiverIndicator), List.<Field>of(tradeType)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * originatorUserID
     *
     * @return the OriginatorUserId field
     */
    public OriginatorUserIdField originatorUserId() {
        return originatorUserId;
    }

    /**
     * execID
     *
     * @return the ExecIDInt field
     */
    public ExecIDIntField execIDInt() {
        return execIDInt;
    }

    /**
     * clOrdID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * ordType
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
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
     * orderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * leavesQty
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * cumQty
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * lastPx
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * lastShares
     *
     * @return the LastShares field
     */
    public LastSharesField lastShares() {
        return lastShares;
    }

    /**
     * transactTime
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * numOfLots
     *
     * @return the NumOfLots field
     */
    public NumOfLotsField numOfLots() {
        return numOfLots;
    }

    /**
     * execType
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * TradeFlags bit set
     *
     * @return the TradeFlags field
     */
    public TradeFlagsField tradeFlags() {
        return tradeFlags;
    }

    /**
     * clearingFirm
     *
     * @return the ClearingFirmOptional field
     */
    public ClearingFirmOptionalField clearingFirmOptional() {
        return clearingFirmOptional;
    }

    /**
     * clearingAccount
     *
     * @return the ClearingAccountOptional field
     */
    public ClearingAccountOptionalField clearingAccountOptional() {
        return clearingAccountOptional;
    }

    /**
     * memo
     *
     * @return the Memo field
     */
    public MemoField memo() {
        return memo;
    }

    /**
     * execRefID
     *
     * @return the ExecRefId field
     */
    public ExecRefIdField execRefId() {
        return execRefId;
    }

    /**
     * noLegExecutions
     *
     * @return the NoLegExecutions field
     */
    public NoLegExecutionsField noLegExecutions() {
        return noLegExecutions;
    }

    /**
     * secondaryExecID
     *
     * @return the SecondaryExecId field
     */
    public SecondaryExecIdField secondaryExecId() {
        return secondaryExecId;
    }

    /**
     * linkExecID
     *
     * @return the LinkExecId field
     */
    public LinkExecIdField linkExecId() {
        return linkExecId;
    }

    /**
     * lastParPx
     *
     * @return the LastParPx field
     */
    public LastParPxField lastParPx() {
        return lastParPx;
    }

    /**
     * deliveryStartDate
     *
     * @return the DeliveryStartDate field
     */
    public DeliveryStartDateField deliveryStartDate() {
        return deliveryStartDate;
    }

    /**
     * deliveryEndDate
     *
     * @return the DeliveryEndDate field
     */
    public DeliveryEndDateField deliveryEndDate() {
        return deliveryEndDate;
    }

    /**
     * crossID
     *
     * @return the CrossIDOptional field
     */
    public CrossIDOptionalField crossIDOptional() {
        return crossIDOptional;
    }

    /**
     * crossType
     *
     * @return the CrossTypeOptional field
     */
    public CrossTypeOptionalField crossTypeOptional() {
        return crossTypeOptional;
    }

    /**
     * waiverIndicator
     *
     * @return the WaiverIndicator field
     */
    public WaiverIndicatorField waiverIndicator() {
        return waiverIndicator;
    }

    /**
     * tradeType
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
    }

    /**
     * ExecutionReport_NewMessage
     *
     * @return the OrigOrderId record
     */
    public OrigOrderId origOrderId() {
        return origOrderId;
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
        return Optional.ofNullable(transactTime.value());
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
        if (!originatorUserId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginatorUserIdField.BYTE_LENGTH;
        if (!execIDInt.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIDIntField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!origOrderId.parseFrom(data, cursor, end - 161)) {
            return false;
        }
        cursor += origOrderId.byteLength();
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastShares.parse(data, cursor)) {
            return false;
        }
        cursor += LastSharesField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!numOfLots.parse(data, cursor)) {
            return false;
        }
        cursor += NumOfLotsField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!tradeFlags.parse(data, cursor)) {
            return false;
        }
        cursor += TradeFlagsField.BYTE_LENGTH;
        if (!clearingFirmOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmOptionalField.BYTE_LENGTH;
        if (!clearingAccountOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingAccountOptionalField.BYTE_LENGTH;
        if (!memo.parse(data, cursor)) {
            return false;
        }
        cursor += MemoField.BYTE_LENGTH;
        if (!execRefId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecRefIdField.BYTE_LENGTH;
        if (!noLegExecutions.parse(data, cursor)) {
            return false;
        }
        cursor += NoLegExecutionsField.BYTE_LENGTH;
        if (!secondaryExecId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryExecIdField.BYTE_LENGTH;
        if (!linkExecId.parse(data, cursor)) {
            return false;
        }
        cursor += LinkExecIdField.BYTE_LENGTH;
        if (!lastParPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastParPxField.BYTE_LENGTH;
        if (!deliveryStartDate.parse(data, cursor)) {
            return false;
        }
        cursor += DeliveryStartDateField.BYTE_LENGTH;
        if (!deliveryEndDate.parse(data, cursor)) {
            return false;
        }
        cursor += DeliveryEndDateField.BYTE_LENGTH;
        if (!crossIDOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIDOptionalField.BYTE_LENGTH;
        if (!crossTypeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CrossTypeOptionalField.BYTE_LENGTH;
        if (!waiverIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += WaiverIndicatorField.BYTE_LENGTH;
        return tradeType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = originatorUserId.encode(data, cursor);
        cursor = execIDInt.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = origOrderId.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastShares.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = numOfLots.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = tradeFlags.encode(data, cursor);
        cursor = clearingFirmOptional.encode(data, cursor);
        cursor = clearingAccountOptional.encode(data, cursor);
        cursor = memo.encode(data, cursor);
        cursor = execRefId.encode(data, cursor);
        cursor = noLegExecutions.encode(data, cursor);
        cursor = secondaryExecId.encode(data, cursor);
        cursor = linkExecId.encode(data, cursor);
        cursor = lastParPx.encode(data, cursor);
        cursor = deliveryStartDate.encode(data, cursor);
        cursor = deliveryEndDate.encode(data, cursor);
        cursor = crossIDOptional.encode(data, cursor);
        cursor = crossTypeOptional.encode(data, cursor);
        cursor = waiverIndicator.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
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
        origOrderId.clear();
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
            case "OriginatorUserId" -> Optional.of(originatorUserId);
            case "ExecIDInt" -> Optional.of(execIDInt);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "Symbol" -> Optional.of(symbol);
            case "OrdType" -> Optional.of(ordType);
            case "Side" -> Optional.of(side);
            case "OrderId" -> Optional.of(orderId);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "LastPx" -> Optional.of(lastPx);
            case "LastShares" -> Optional.of(lastShares);
            case "TransactTime" -> Optional.of(transactTime);
            case "NumOfLots" -> Optional.of(numOfLots);
            case "ExecType" -> Optional.of(execType);
            case "TradeFlags" -> Optional.of(tradeFlags);
            case "ClearingFirmOptional" -> Optional.of(clearingFirmOptional);
            case "ClearingAccountOptional" -> Optional.of(clearingAccountOptional);
            case "Memo" -> Optional.of(memo);
            case "ExecRefId" -> Optional.of(execRefId);
            case "NoLegExecutions" -> Optional.of(noLegExecutions);
            case "SecondaryExecId" -> Optional.of(secondaryExecId);
            case "LinkExecId" -> Optional.of(linkExecId);
            case "LastParPx" -> Optional.of(lastParPx);
            case "DeliveryStartDate" -> Optional.of(deliveryStartDate);
            case "DeliveryEndDate" -> Optional.of(deliveryEndDate);
            case "CrossIDOptional" -> Optional.of(crossIDOptional);
            case "CrossTypeOptional" -> Optional.of(crossTypeOptional);
            case "WaiverIndicator" -> Optional.of(waiverIndicator);
            case "TradeType" -> Optional.of(tradeType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportTradeMessage message)) {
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
        if (!(other instanceof ExecutionReportTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
