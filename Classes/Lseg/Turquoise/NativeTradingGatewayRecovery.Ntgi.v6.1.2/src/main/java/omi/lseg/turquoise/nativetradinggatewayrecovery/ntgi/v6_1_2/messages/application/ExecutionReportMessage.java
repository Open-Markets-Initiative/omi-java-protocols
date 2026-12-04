package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.AppIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.CapacityField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.ClientOrderIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.CommonSymbolField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.CounterpartyField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.DisplayQtyField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.ExecTypeField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.ExecutedPriceField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.ExecutedQtyField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.ExecutionIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.ExecutionReportRefIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.LastMarketField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.LeavesQtyField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.MinimumQuantityField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.OrderIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.OrderRejectCodeField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.OrderStatusField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.OwnerTypeField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.PegPriceTypeField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.PublicOrderIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.ReputationalScoreField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.SecondaryOrderIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.SequenceNoField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.SideField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.TargetBookField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.TradeLiquidityIndicatorField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.TradeMatchIdField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.TypeOfTradeField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.WaiverFlags2Field;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.fields.WaiverFlagsField;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.structs.TransactTime;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Field;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.Message;
import omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.types.PrintOptions;

/**
 * Represents the ExecutionReportMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>Indicates order accepted, rejected, executed, expired, cancelled, cancel/replaced, trade cancel, BI triggered or pending cancel.</p>
 */
public final class ExecutionReportMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '8';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 179;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 136, 1, 158, 21 };

    /**
     * Partition ID.
     */
    private final AppIdField appId = new AppIdField();

    /**
     * Sequence number of the message.
     */
    private final SequenceNoField sequenceNo = new SequenceNoField();

    /**
     * Unique ID of the Execution Report. Unique across all partitions.
     */
    private final ExecutionIdField executionId = new ExecutionIdField();

    /**
     * Participant specified identifier of the rejected message if it is available.
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * Unique identifier of the order assigned by the matching system: 11 character base 62 with an O prefix.
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * The reason the Execution Report is being sent.
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Execution ID of the trade being cancelled or corrected. Populated if ExecType is Trade Cancel.
     */
    private final ExecutionReportRefIdField executionReportRefId = new ExecutionReportRefIdField();

    /**
     * The status of the order.
     */
    private final OrderStatusField orderStatus = new OrderStatusField();

    /**
     * Code specifying the reason for the reject. See TQ801.
     */
    private final OrderRejectCodeField orderRejectCode = new OrderRejectCodeField();

    /**
     * Value of this fill. Required if ExecType is Trade.
     */
    private final ExecutedPriceField executedPrice = new ExecutedPriceField();

    /**
     * Quantity that was executed in this fill.
     */
    private final ExecutedQtyField executedQty = new ExecutedQtyField();

    /**
     * Quantity available for further execution.
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Pre-trade waiver flag. Populated when Execution Type is F or H.
     */
    private final WaiverFlagsField waiverFlags = new WaiverFlagsField();

    /**
     * Maximum quantity that may be displayed.
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * MTF Common Symbol of the instrument.
     */
    private final CommonSymbolField commonSymbol = new CommonSymbolField();

    /**
     * Side of the order.
     */
    private final SideField side = new SideField();

    /**
     * GTP Order ID.
     */
    private final SecondaryOrderIdField secondaryOrderId = new SecondaryOrderIdField();

    /**
     * Own Firm ID if internalised, Contra Party Firm ID if not cleared, else the CCP (ECCP, LCH, X-Clear).
     */
    private final CounterpartyField counterparty = new CounterpartyField();

    /**
     * Whether the order added or removed liquidity. Only considered if Exec Type is Trade (F) or Trade Cancel (H).
     */
    private final TradeLiquidityIndicatorField tradeLiquidityIndicator = new TradeLiquidityIndicatorField();

    /**
     * Contains the trade identifier sent on the GTP market data feed.
     */
    private final TradeMatchIdField tradeMatchId = new TradeMatchIdField();

    /**
     * Indicates the order book that generated the execution report.
     */
    private final TargetBookField targetBook = new TargetBookField();

    /**
     * Indicates whether the executed portion of a passive order is visible or hidden.
     */
    private final TypeOfTradeField typeOfTrade = new TypeOfTradeField();

    /**
     * Capacity of the order.
     */
    private final CapacityField capacity = new CapacityField();

    /**
     * Unique for each replenishment of a particular iceberg order. Base 62 in ASCII.
     */
    private final PublicOrderIdField publicOrderId = new PublicOrderIdField();

    /**
     * Minimum Fill size. Set to zero if there is no minimum fill size.
     */
    private final MinimumQuantityField minimumQuantity = new MinimumQuantityField();

    /**
     * Reputational Score for a BI Participant at the time of the Turquoise Block Discovery match.
     */
    private final ReputationalScoreField reputationalScore = new ReputationalScoreField();

    /**
     * Market (Segment MIC) where execution took place.
     */
    private final LastMarketField lastMarket = new LastMarketField();

    /**
     * Pegged Price Type of the order or trade.
     */
    private final PegPriceTypeField pegPriceType = new PegPriceTypeField();

    /**
     * Denotes whether the order is originated from a retail investor, retail liquidity provider or not.
     */
    private final OwnerTypeField ownerType = new OwnerTypeField();

    /**
     * The pre-trade waiver flag introduced in MiFID II. Populated when ExecType is F and H.
     */
    private final WaiverFlags2Field waiverFlags2 = new WaiverFlags2Field();

    /**
     * Composite
     */
    private final TransactTime transactTime = new TransactTime();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(appId), List.<Field>of(sequenceNo), List.<Field>of(executionId), List.<Field>of(clientOrderId), List.<Field>of(orderId), List.<Field>of(execType), List.<Field>of(executionReportRefId), List.<Field>of(orderStatus), List.<Field>of(orderRejectCode), List.<Field>of(executedPrice), List.<Field>of(executedQty), List.<Field>of(leavesQty), List.<Field>of(waiverFlags), List.<Field>of(displayQty), List.<Field>of(commonSymbol), List.<Field>of(side), List.<Field>of(secondaryOrderId), List.<Field>of(counterparty), List.<Field>of(tradeLiquidityIndicator), List.<Field>of(tradeMatchId), transactTime.fields(), List.<Field>of(targetBook), List.<Field>of(typeOfTrade), List.<Field>of(capacity), List.<Field>of(publicOrderId), List.<Field>of(minimumQuantity), List.<Field>of(reputationalScore), List.<Field>of(lastMarket), List.<Field>of(pegPriceType), List.<Field>of(ownerType), List.<Field>of(waiverFlags2)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Partition ID.
     *
     * @return the AppId field
     */
    public AppIdField appId() {
        return appId;
    }

    /**
     * Sequence number of the message.
     *
     * @return the SequenceNo field
     */
    public SequenceNoField sequenceNo() {
        return sequenceNo;
    }

    /**
     * Unique ID of the Execution Report. Unique across all partitions.
     *
     * @return the ExecutionId field
     */
    public ExecutionIdField executionId() {
        return executionId;
    }

    /**
     * Participant specified identifier of the rejected message if it is available.
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * Unique identifier of the order assigned by the matching system: 11 character base 62 with an O prefix.
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * The reason the Execution Report is being sent.
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * Execution ID of the trade being cancelled or corrected. Populated if ExecType is Trade Cancel.
     *
     * @return the ExecutionReportRefId field
     */
    public ExecutionReportRefIdField executionReportRefId() {
        return executionReportRefId;
    }

    /**
     * The status of the order.
     *
     * @return the OrderStatus field
     */
    public OrderStatusField orderStatus() {
        return orderStatus;
    }

    /**
     * Code specifying the reason for the reject. See TQ801.
     *
     * @return the OrderRejectCode field
     */
    public OrderRejectCodeField orderRejectCode() {
        return orderRejectCode;
    }

    /**
     * Value of this fill. Required if ExecType is Trade.
     *
     * @return the ExecutedPrice field
     */
    public ExecutedPriceField executedPrice() {
        return executedPrice;
    }

    /**
     * Quantity that was executed in this fill.
     *
     * @return the ExecutedQty field
     */
    public ExecutedQtyField executedQty() {
        return executedQty;
    }

    /**
     * Quantity available for further execution.
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Pre-trade waiver flag. Populated when Execution Type is F or H.
     *
     * @return the WaiverFlags field
     */
    public WaiverFlagsField waiverFlags() {
        return waiverFlags;
    }

    /**
     * Maximum quantity that may be displayed.
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * @return the CommonSymbol field
     */
    public CommonSymbolField commonSymbol() {
        return commonSymbol;
    }

    /**
     * Side of the order.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * GTP Order ID.
     *
     * @return the SecondaryOrderId field
     */
    public SecondaryOrderIdField secondaryOrderId() {
        return secondaryOrderId;
    }

    /**
     * Own Firm ID if internalised, Contra Party Firm ID if not cleared, else the CCP (ECCP, LCH, X-Clear).
     *
     * @return the Counterparty field
     */
    public CounterpartyField counterparty() {
        return counterparty;
    }

    /**
     * Whether the order added or removed liquidity. Only considered if Exec Type is Trade (F) or Trade Cancel (H).
     *
     * @return the TradeLiquidityIndicator field
     */
    public TradeLiquidityIndicatorField tradeLiquidityIndicator() {
        return tradeLiquidityIndicator;
    }

    /**
     * Contains the trade identifier sent on the GTP market data feed.
     *
     * @return the TradeMatchId field
     */
    public TradeMatchIdField tradeMatchId() {
        return tradeMatchId;
    }

    /**
     * Indicates the order book that generated the execution report.
     *
     * @return the TargetBook field
     */
    public TargetBookField targetBook() {
        return targetBook;
    }

    /**
     * Indicates whether the executed portion of a passive order is visible or hidden.
     *
     * @return the TypeOfTrade field
     */
    public TypeOfTradeField typeOfTrade() {
        return typeOfTrade;
    }

    /**
     * Capacity of the order.
     *
     * @return the Capacity field
     */
    public CapacityField capacity() {
        return capacity;
    }

    /**
     * Unique for each replenishment of a particular iceberg order. Base 62 in ASCII.
     *
     * @return the PublicOrderId field
     */
    public PublicOrderIdField publicOrderId() {
        return publicOrderId;
    }

    /**
     * Minimum Fill size. Set to zero if there is no minimum fill size.
     *
     * @return the MinimumQuantity field
     */
    public MinimumQuantityField minimumQuantity() {
        return minimumQuantity;
    }

    /**
     * Reputational Score for a BI Participant at the time of the Turquoise Block Discovery match.
     *
     * @return the ReputationalScore field
     */
    public ReputationalScoreField reputationalScore() {
        return reputationalScore;
    }

    /**
     * Market (Segment MIC) where execution took place.
     *
     * @return the LastMarket field
     */
    public LastMarketField lastMarket() {
        return lastMarket;
    }

    /**
     * Pegged Price Type of the order or trade.
     *
     * @return the PegPriceType field
     */
    public PegPriceTypeField pegPriceType() {
        return pegPriceType;
    }

    /**
     * Denotes whether the order is originated from a retail investor, retail liquidity provider or not.
     *
     * @return the OwnerType field
     */
    public OwnerTypeField ownerType() {
        return ownerType;
    }

    /**
     * The pre-trade waiver flag introduced in MiFID II. Populated when ExecType is F and H.
     *
     * @return the WaiverFlags2 field
     */
    public WaiverFlags2Field waiverFlags2() {
        return waiverFlags2;
    }

    /**
     * Composite
     *
     * @return the TransactTime record
     */
    public TransactTime transactTime() {
        return transactTime;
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
        if (!appId.parse(data, cursor)) {
            return false;
        }
        cursor += AppIdField.BYTE_LENGTH;
        if (!sequenceNo.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNoField.BYTE_LENGTH;
        if (!executionId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionIdField.BYTE_LENGTH;
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!executionReportRefId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionReportRefIdField.BYTE_LENGTH;
        if (!orderStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrderStatusField.BYTE_LENGTH;
        if (!orderRejectCode.parse(data, cursor)) {
            return false;
        }
        cursor += OrderRejectCodeField.BYTE_LENGTH;
        if (!executedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutedPriceField.BYTE_LENGTH;
        if (!executedQty.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutedQtyField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!waiverFlags.parse(data, cursor)) {
            return false;
        }
        cursor += WaiverFlagsField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!commonSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += CommonSymbolField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!secondaryOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryOrderIdField.BYTE_LENGTH;
        if (!counterparty.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartyField.BYTE_LENGTH;
        if (!tradeLiquidityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TradeLiquidityIndicatorField.BYTE_LENGTH;
        if (!tradeMatchId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeMatchIdField.BYTE_LENGTH;
        if (!transactTime.parseFrom(data, cursor, end - 46)) {
            return false;
        }
        cursor += transactTime.byteLength();
        if (!targetBook.parse(data, cursor)) {
            return false;
        }
        cursor += TargetBookField.BYTE_LENGTH;
        if (!typeOfTrade.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfTradeField.BYTE_LENGTH;
        if (!capacity.parse(data, cursor)) {
            return false;
        }
        cursor += CapacityField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!publicOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += PublicOrderIdField.BYTE_LENGTH;
        if (!minimumQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumQuantityField.BYTE_LENGTH;
        if (!reputationalScore.parse(data, cursor)) {
            return false;
        }
        cursor += ReputationalScoreField.BYTE_LENGTH;
        if (!lastMarket.parse(data, cursor)) {
            return false;
        }
        cursor += LastMarketField.BYTE_LENGTH;
        if (!pegPriceType.parse(data, cursor)) {
            return false;
        }
        cursor += PegPriceTypeField.BYTE_LENGTH;
        if (!ownerType.parse(data, cursor)) {
            return false;
        }
        cursor += OwnerTypeField.BYTE_LENGTH;
        if (!waiverFlags2.parse(data, cursor)) {
            return false;
        }
        cursor += WaiverFlags2Field.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = appId.encode(data, cursor);
        cursor = sequenceNo.encode(data, cursor);
        cursor = executionId.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = executionReportRefId.encode(data, cursor);
        cursor = orderStatus.encode(data, cursor);
        cursor = orderRejectCode.encode(data, cursor);
        cursor = executedPrice.encode(data, cursor);
        cursor = executedQty.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = waiverFlags.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = commonSymbol.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = secondaryOrderId.encode(data, cursor);
        cursor = counterparty.encode(data, cursor);
        cursor = tradeLiquidityIndicator.encode(data, cursor);
        cursor = tradeMatchId.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = targetBook.encode(data, cursor);
        cursor = typeOfTrade.encode(data, cursor);
        cursor = capacity.encode(data, cursor);
        if (buffer != null && buffer.length >= 137) {
            System.arraycopy(buffer, 136, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = publicOrderId.encode(data, cursor);
        cursor = minimumQuantity.encode(data, cursor);
        cursor = reputationalScore.encode(data, cursor);
        cursor = lastMarket.encode(data, cursor);
        cursor = pegPriceType.encode(data, cursor);
        cursor = ownerType.encode(data, cursor);
        cursor = waiverFlags2.encode(data, cursor);
        if (buffer != null && buffer.length >= 179) {
            System.arraycopy(buffer, 158, data, cursor, 21); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 21, (byte) 0); // padding
        }
        cursor += 21;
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
        transactTime.clear();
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
            case "AppId" -> Optional.of(appId);
            case "SequenceNo" -> Optional.of(sequenceNo);
            case "ExecutionId" -> Optional.of(executionId);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "OrderId" -> Optional.of(orderId);
            case "ExecType" -> Optional.of(execType);
            case "ExecutionReportRefId" -> Optional.of(executionReportRefId);
            case "OrderStatus" -> Optional.of(orderStatus);
            case "OrderRejectCode" -> Optional.of(orderRejectCode);
            case "ExecutedPrice" -> Optional.of(executedPrice);
            case "ExecutedQty" -> Optional.of(executedQty);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "WaiverFlags" -> Optional.of(waiverFlags);
            case "DisplayQty" -> Optional.of(displayQty);
            case "CommonSymbol" -> Optional.of(commonSymbol);
            case "Side" -> Optional.of(side);
            case "SecondaryOrderId" -> Optional.of(secondaryOrderId);
            case "Counterparty" -> Optional.of(counterparty);
            case "TradeLiquidityIndicator" -> Optional.of(tradeLiquidityIndicator);
            case "TradeMatchId" -> Optional.of(tradeMatchId);
            case "TargetBook" -> Optional.of(targetBook);
            case "TypeOfTrade" -> Optional.of(typeOfTrade);
            case "Capacity" -> Optional.of(capacity);
            case "PublicOrderId" -> Optional.of(publicOrderId);
            case "MinimumQuantity" -> Optional.of(minimumQuantity);
            case "ReputationalScore" -> Optional.of(reputationalScore);
            case "LastMarket" -> Optional.of(lastMarket);
            case "PegPriceType" -> Optional.of(pegPriceType);
            case "OwnerType" -> Optional.of(ownerType);
            case "WaiverFlags2" -> Optional.of(waiverFlags2);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportMessage message)) {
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
        if (!(other instanceof ExecutionReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
