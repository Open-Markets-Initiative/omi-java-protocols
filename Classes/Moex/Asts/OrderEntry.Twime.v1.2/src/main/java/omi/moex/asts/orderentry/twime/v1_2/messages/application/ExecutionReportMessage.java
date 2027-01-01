package omi.moex.asts.orderentry.twime.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.moex.asts.orderentry.twime.v1_2.fields.AccountField;
import omi.moex.asts.orderentry.twime.v1_2.fields.BoardField;
import omi.moex.asts.orderentry.twime.v1_2.fields.BrokerRefField;
import omi.moex.asts.orderentry.twime.v1_2.fields.CashOrderQtyField;
import omi.moex.asts.orderentry.twime.v1_2.fields.ClOrdIdField;
import omi.moex.asts.orderentry.twime.v1_2.fields.ClientCodeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.ComplianceIdField;
import omi.moex.asts.orderentry.twime.v1_2.fields.CxlQtyField;
import omi.moex.asts.orderentry.twime.v1_2.fields.EffectiveTimeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.ExecTypeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.LastLiquidityIndField;
import omi.moex.asts.orderentry.twime.v1_2.fields.LastPxField;
import omi.moex.asts.orderentry.twime.v1_2.fields.LastQtyField;
import omi.moex.asts.orderentry.twime.v1_2.fields.LeavesQtyField;
import omi.moex.asts.orderentry.twime.v1_2.fields.LiquidityTypeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.MaxFloorField;
import omi.moex.asts.orderentry.twime.v1_2.fields.MaxPriceLevelsField;
import omi.moex.asts.orderentry.twime.v1_2.fields.MdEntryIdField;
import omi.moex.asts.orderentry.twime.v1_2.fields.MsgSeqNumField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrdCancelReasonField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrdStatusField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrdTypeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrderIdField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrderQtyField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrderRestrictionField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrigClOrdIdField;
import omi.moex.asts.orderentry.twime.v1_2.fields.OrigOrderIdField;
import omi.moex.asts.orderentry.twime.v1_2.fields.PreMatchedCumQtyField;
import omi.moex.asts.orderentry.twime.v1_2.fields.PriceField;
import omi.moex.asts.orderentry.twime.v1_2.fields.RequestTimeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.SecondaryClOrdIdField;
import omi.moex.asts.orderentry.twime.v1_2.fields.SendingTimeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.SideField;
import omi.moex.asts.orderentry.twime.v1_2.fields.StipulationValueField;
import omi.moex.asts.orderentry.twime.v1_2.fields.SymbolField;
import omi.moex.asts.orderentry.twime.v1_2.fields.TimeInForceField;
import omi.moex.asts.orderentry.twime.v1_2.fields.TimeStampField;
import omi.moex.asts.orderentry.twime.v1_2.fields.TradeThruTimeField;
import omi.moex.asts.orderentry.twime.v1_2.fields.TrdMatchIdField;
import omi.moex.asts.orderentry.twime.v1_2.types.Field;
import omi.moex.asts.orderentry.twime.v1_2.types.Message;
import omi.moex.asts.orderentry.twime.v1_2.types.PrintOptions;

/**
 * Represents the ExecutionReportMessage message from the OrderEntry protocol.
 *
 * <p>ExecutionReportMessage</p>
 */
public final class ExecutionReportMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 241;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Message";

    /**
     * SendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * TimeStamp
     */
    private final TimeStampField timeStamp = new TimeStampField();

    /**
     * RequestTime
     */
    private final RequestTimeField requestTime = new RequestTimeField();

    /**
     * ClOrdID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * EffectiveTime
     */
    private final EffectiveTimeField effectiveTime = new EffectiveTimeField();

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * OrigOrderID
     */
    private final OrigOrderIdField origOrderId = new OrigOrderIdField();

    /**
     * MDEntryID
     */
    private final MdEntryIdField mdEntryId = new MdEntryIdField();

    /**
     * OrigClOrdID
     */
    private final OrigClOrdIdField origClOrdId = new OrigClOrdIdField();

    /**
     * TrdMatchID
     */
    private final TrdMatchIdField trdMatchId = new TrdMatchIdField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * OrderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * MaxFloor
     */
    private final MaxFloorField maxFloor = new MaxFloorField();

    /**
     * CashOrderQty
     */
    private final CashOrderQtyField cashOrderQty = new CashOrderQtyField();

    /**
     * LastPx
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * LastQty
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * LeavesQty
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * CxlQty
     */
    private final CxlQtyField cxlQty = new CxlQtyField();

    /**
     * PreMatchedCumQty
     */
    private final PreMatchedCumQtyField preMatchedCumQty = new PreMatchedCumQtyField();

    /**
     * MsgSeqNum
     */
    private final MsgSeqNumField msgSeqNum = new MsgSeqNumField();

    /**
     * OrdCancelReason
     */
    private final OrdCancelReasonField ordCancelReason = new OrdCancelReasonField();

    /**
     * ExecType
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * OrdStatus
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * StipulationValue
     */
    private final StipulationValueField stipulationValue = new StipulationValueField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * OrdType
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * MaxPriceLevels
     */
    private final MaxPriceLevelsField maxPriceLevels = new MaxPriceLevelsField();

    /**
     * TimeInForce
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * OrderRestriction
     */
    private final OrderRestrictionField orderRestriction = new OrderRestrictionField();

    /**
     * TradeThruTime
     */
    private final TradeThruTimeField tradeThruTime = new TradeThruTimeField();

    /**
     * LiquidityType
     */
    private final LiquidityTypeField liquidityType = new LiquidityTypeField();

    /**
     * LastLiquidityInd
     */
    private final LastLiquidityIndField lastLiquidityInd = new LastLiquidityIndField();

    /**
     * Account
     */
    private final AccountField account = new AccountField();

    /**
     * SecondaryClOrdID
     */
    private final SecondaryClOrdIdField secondaryClOrdId = new SecondaryClOrdIdField();

    /**
     * ClientCode
     */
    private final ClientCodeField clientCode = new ClientCodeField();

    /**
     * Board
     */
    private final BoardField board = new BoardField();

    /**
     * Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * BrokerRef
     */
    private final BrokerRefField brokerRef = new BrokerRefField();

    /**
     * ComplianceID
     */
    private final ComplianceIdField complianceId = new ComplianceIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, timeStamp, requestTime, clOrdId, effectiveTime, orderId, origOrderId, mdEntryId, origClOrdId, trdMatchId, price, orderQty, maxFloor, cashOrderQty, lastPx, lastQty, leavesQty, cxlQty, preMatchedCumQty, msgSeqNum, ordCancelReason, execType, ordStatus, stipulationValue, side, ordType, maxPriceLevels, timeInForce, orderRestriction, tradeThruTime, liquidityType, lastLiquidityInd, account, secondaryClOrdId, clientCode, board, symbol, brokerRef, complianceId);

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
     * TimeStamp
     *
     * @return the TimeStamp field
     */
    public TimeStampField timeStamp() {
        return timeStamp;
    }

    /**
     * RequestTime
     *
     * @return the RequestTime field
     */
    public RequestTimeField requestTime() {
        return requestTime;
    }

    /**
     * ClOrdID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * EffectiveTime
     *
     * @return the EffectiveTime field
     */
    public EffectiveTimeField effectiveTime() {
        return effectiveTime;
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
     * OrigOrderID
     *
     * @return the OrigOrderId field
     */
    public OrigOrderIdField origOrderId() {
        return origOrderId;
    }

    /**
     * MDEntryID
     *
     * @return the MdEntryId field
     */
    public MdEntryIdField mdEntryId() {
        return mdEntryId;
    }

    /**
     * OrigClOrdID
     *
     * @return the OrigClOrdId field
     */
    public OrigClOrdIdField origClOrdId() {
        return origClOrdId;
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
     * Price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * OrderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * MaxFloor
     *
     * @return the MaxFloor field
     */
    public MaxFloorField maxFloor() {
        return maxFloor;
    }

    /**
     * CashOrderQty
     *
     * @return the CashOrderQty field
     */
    public CashOrderQtyField cashOrderQty() {
        return cashOrderQty;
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
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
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
     * CxlQty
     *
     * @return the CxlQty field
     */
    public CxlQtyField cxlQty() {
        return cxlQty;
    }

    /**
     * PreMatchedCumQty
     *
     * @return the PreMatchedCumQty field
     */
    public PreMatchedCumQtyField preMatchedCumQty() {
        return preMatchedCumQty;
    }

    /**
     * MsgSeqNum
     *
     * @return the MsgSeqNum field
     */
    public MsgSeqNumField msgSeqNum() {
        return msgSeqNum;
    }

    /**
     * OrdCancelReason
     *
     * @return the OrdCancelReason field
     */
    public OrdCancelReasonField ordCancelReason() {
        return ordCancelReason;
    }

    /**
     * ExecType
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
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
     * StipulationValue
     *
     * @return the StipulationValue field
     */
    public StipulationValueField stipulationValue() {
        return stipulationValue;
    }

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * OrdType
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * MaxPriceLevels
     *
     * @return the MaxPriceLevels field
     */
    public MaxPriceLevelsField maxPriceLevels() {
        return maxPriceLevels;
    }

    /**
     * TimeInForce
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * OrderRestriction
     *
     * @return the OrderRestriction field
     */
    public OrderRestrictionField orderRestriction() {
        return orderRestriction;
    }

    /**
     * TradeThruTime
     *
     * @return the TradeThruTime field
     */
    public TradeThruTimeField tradeThruTime() {
        return tradeThruTime;
    }

    /**
     * LiquidityType
     *
     * @return the LiquidityType field
     */
    public LiquidityTypeField liquidityType() {
        return liquidityType;
    }

    /**
     * LastLiquidityInd
     *
     * @return the LastLiquidityInd field
     */
    public LastLiquidityIndField lastLiquidityInd() {
        return lastLiquidityInd;
    }

    /**
     * Account
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * SecondaryClOrdID
     *
     * @return the SecondaryClOrdId field
     */
    public SecondaryClOrdIdField secondaryClOrdId() {
        return secondaryClOrdId;
    }

    /**
     * ClientCode
     *
     * @return the ClientCode field
     */
    public ClientCodeField clientCode() {
        return clientCode;
    }

    /**
     * Board
     *
     * @return the Board field
     */
    public BoardField board() {
        return board;
    }

    /**
     * Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * BrokerRef
     *
     * @return the BrokerRef field
     */
    public BrokerRefField brokerRef() {
        return brokerRef;
    }

    /**
     * ComplianceID
     *
     * @return the ComplianceId field
     */
    public ComplianceIdField complianceId() {
        return complianceId;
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
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!timeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += TimeStampField.BYTE_LENGTH;
        if (!requestTime.parse(data, cursor)) {
            return false;
        }
        cursor += RequestTimeField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!effectiveTime.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveTimeField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!origOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigOrderIdField.BYTE_LENGTH;
        if (!mdEntryId.parse(data, cursor)) {
            return false;
        }
        cursor += MdEntryIdField.BYTE_LENGTH;
        if (!origClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigClOrdIdField.BYTE_LENGTH;
        if (!trdMatchId.parse(data, cursor)) {
            return false;
        }
        cursor += TrdMatchIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!maxFloor.parse(data, cursor)) {
            return false;
        }
        cursor += MaxFloorField.BYTE_LENGTH;
        if (!cashOrderQty.parse(data, cursor)) {
            return false;
        }
        cursor += CashOrderQtyField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cxlQty.parse(data, cursor)) {
            return false;
        }
        cursor += CxlQtyField.BYTE_LENGTH;
        if (!preMatchedCumQty.parse(data, cursor)) {
            return false;
        }
        cursor += PreMatchedCumQtyField.BYTE_LENGTH;
        if (!msgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MsgSeqNumField.BYTE_LENGTH;
        if (!ordCancelReason.parse(data, cursor)) {
            return false;
        }
        cursor += OrdCancelReasonField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!stipulationValue.parse(data, cursor)) {
            return false;
        }
        cursor += StipulationValueField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!maxPriceLevels.parse(data, cursor)) {
            return false;
        }
        cursor += MaxPriceLevelsField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!orderRestriction.parse(data, cursor)) {
            return false;
        }
        cursor += OrderRestrictionField.BYTE_LENGTH;
        if (!tradeThruTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradeThruTimeField.BYTE_LENGTH;
        if (!liquidityType.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityTypeField.BYTE_LENGTH;
        if (!lastLiquidityInd.parse(data, cursor)) {
            return false;
        }
        cursor += LastLiquidityIndField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!secondaryClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryClOrdIdField.BYTE_LENGTH;
        if (!clientCode.parse(data, cursor)) {
            return false;
        }
        cursor += ClientCodeField.BYTE_LENGTH;
        if (!board.parse(data, cursor)) {
            return false;
        }
        cursor += BoardField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!brokerRef.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerRefField.BYTE_LENGTH;
        return complianceId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sendingTime.encode(data, cursor);
        cursor = timeStamp.encode(data, cursor);
        cursor = requestTime.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = effectiveTime.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = origOrderId.encode(data, cursor);
        cursor = mdEntryId.encode(data, cursor);
        cursor = origClOrdId.encode(data, cursor);
        cursor = trdMatchId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = maxFloor.encode(data, cursor);
        cursor = cashOrderQty.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cxlQty.encode(data, cursor);
        cursor = preMatchedCumQty.encode(data, cursor);
        cursor = msgSeqNum.encode(data, cursor);
        cursor = ordCancelReason.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = stipulationValue.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = maxPriceLevels.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = orderRestriction.encode(data, cursor);
        cursor = tradeThruTime.encode(data, cursor);
        cursor = liquidityType.encode(data, cursor);
        cursor = lastLiquidityInd.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = secondaryClOrdId.encode(data, cursor);
        cursor = clientCode.encode(data, cursor);
        cursor = board.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = brokerRef.encode(data, cursor);
        cursor = complianceId.encode(data, cursor);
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
            case "SendingTime" -> Optional.of(sendingTime);
            case "TimeStamp" -> Optional.of(timeStamp);
            case "RequestTime" -> Optional.of(requestTime);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "EffectiveTime" -> Optional.of(effectiveTime);
            case "OrderId" -> Optional.of(orderId);
            case "OrigOrderId" -> Optional.of(origOrderId);
            case "MdEntryId" -> Optional.of(mdEntryId);
            case "OrigClOrdId" -> Optional.of(origClOrdId);
            case "TrdMatchId" -> Optional.of(trdMatchId);
            case "Price" -> Optional.of(price);
            case "OrderQty" -> Optional.of(orderQty);
            case "MaxFloor" -> Optional.of(maxFloor);
            case "CashOrderQty" -> Optional.of(cashOrderQty);
            case "LastPx" -> Optional.of(lastPx);
            case "LastQty" -> Optional.of(lastQty);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CxlQty" -> Optional.of(cxlQty);
            case "PreMatchedCumQty" -> Optional.of(preMatchedCumQty);
            case "MsgSeqNum" -> Optional.of(msgSeqNum);
            case "OrdCancelReason" -> Optional.of(ordCancelReason);
            case "ExecType" -> Optional.of(execType);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "StipulationValue" -> Optional.of(stipulationValue);
            case "Side" -> Optional.of(side);
            case "OrdType" -> Optional.of(ordType);
            case "MaxPriceLevels" -> Optional.of(maxPriceLevels);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "OrderRestriction" -> Optional.of(orderRestriction);
            case "TradeThruTime" -> Optional.of(tradeThruTime);
            case "LiquidityType" -> Optional.of(liquidityType);
            case "LastLiquidityInd" -> Optional.of(lastLiquidityInd);
            case "Account" -> Optional.of(account);
            case "SecondaryClOrdId" -> Optional.of(secondaryClOrdId);
            case "ClientCode" -> Optional.of(clientCode);
            case "Board" -> Optional.of(board);
            case "Symbol" -> Optional.of(symbol);
            case "BrokerRef" -> Optional.of(brokerRef);
            case "ComplianceId" -> Optional.of(complianceId);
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
