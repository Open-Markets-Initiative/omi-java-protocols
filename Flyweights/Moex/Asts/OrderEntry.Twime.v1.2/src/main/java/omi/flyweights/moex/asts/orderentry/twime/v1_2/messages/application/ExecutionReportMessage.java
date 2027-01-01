package omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.ComplianceId;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.ExecType;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.LastLiquidityInd;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.LiquidityType;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.MaxPriceLevels;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.OrdCancelReason;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.OrdStatus;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.OrdType;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.OrderRestriction;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.Side;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.StipulationValue;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.TimeInForce;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.TradeThruTime;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Codec;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Flyweight;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.TextView;

/**
 * Represents the ExecutionReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * ExecutionReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 241;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 8;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 16;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 24;

    /**
     * Where {@link #effectiveTime()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TIME_OFFSET = 32;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 40;

    /**
     * Where {@link #origOrderId()} starts, from the message's start.
     */
    public static final int ORIG_ORDER_ID_OFFSET = 48;

    /**
     * Where {@link #mdEntryId()} starts, from the message's start.
     */
    public static final int MD_ENTRY_ID_OFFSET = 56;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 64;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 72;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 80;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 88;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 96;

    /**
     * Where {@link #cashOrderQty()} starts, from the message's start.
     */
    public static final int CASH_ORDER_QTY_OFFSET = 104;

    /**
     * The decimal places of {@link #cashOrderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CASH_ORDER_QTY_DECIMALS = 2;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 112;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 9;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 120;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 128;

    /**
     * Where {@link #cxlQty()} starts, from the message's start.
     */
    public static final int CXL_QTY_OFFSET = 136;

    /**
     * Where {@link #preMatchedCumQty()} starts, from the message's start.
     */
    public static final int PRE_MATCHED_CUM_QTY_OFFSET = 144;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 152;

    /**
     * Where {@link #ordCancelReason()} starts, from the message's start.
     */
    public static final int ORD_CANCEL_REASON_OFFSET = 156;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 157;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 158;

    /**
     * Where {@link #stipulationValue()} starts, from the message's start.
     */
    public static final int STIPULATION_VALUE_OFFSET = 159;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 160;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 161;

    /**
     * Where {@link #maxPriceLevels()} starts, from the message's start.
     */
    public static final int MAX_PRICE_LEVELS_OFFSET = 162;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 163;

    /**
     * Where {@link #orderRestriction()} starts, from the message's start.
     */
    public static final int ORDER_RESTRICTION_OFFSET = 164;

    /**
     * Where {@link #tradeThruTime()} starts, from the message's start.
     */
    public static final int TRADE_THRU_TIME_OFFSET = 165;

    /**
     * Where {@link #liquidityType()} starts, from the message's start.
     */
    public static final int LIQUIDITY_TYPE_OFFSET = 166;

    /**
     * Where {@link #lastLiquidityInd()} starts, from the message's start.
     */
    public static final int LAST_LIQUIDITY_IND_OFFSET = 167;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 168;

    /**
     * Where {@link #secondaryClOrdId()} starts, from the message's start.
     */
    public static final int SECONDARY_CL_ORD_ID_OFFSET = 180;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 192;

    /**
     * Where {@link #board()} starts, from the message's start.
     */
    public static final int BOARD_OFFSET = 204;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 208;

    /**
     * Where {@link #brokerRef()} starts, from the message's start.
     */
    public static final int BROKER_REF_OFFSET = 220;

    /**
     * Where {@link #complianceId()} starts, from the message's start.
     */
    public static final int COMPLIANCE_ID_OFFSET = 240;

    private final TextView accountView = new TextView(12, (byte) ' ', false, true);

    private final TextView secondaryClOrdIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView boardView = new TextView(4, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView brokerRefView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * TimeStamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeStamp() {
        return Codec.getLongLE(buffer, offset + TIME_STAMP_OFFSET);
    }

    /**
     * RequestTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * ClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * EffectiveTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long effectiveTime() {
        return Codec.getLongLE(buffer, offset + EFFECTIVE_TIME_OFFSET);
    }

    /**
     * OrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * OrigOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origOrderId() {
        return Codec.getLongLE(buffer, offset + ORIG_ORDER_ID_OFFSET);
    }

    /**
     * MDEntryID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdEntryId() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_ID_OFFSET);
    }

    /**
     * OrigClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * TrdMatchID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long trdMatchId() {
        return Codec.getLongLE(buffer, offset + TRD_MATCH_ID_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * OrderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * MaxFloor
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxFloor() {
        return Codec.getLongLE(buffer, offset + MAX_FLOOR_OFFSET);
    }

    /**
     * CashOrderQty
     *
     * @return the raw integer, the value times ten to the power of CASH_ORDER_QTY_DECIMALS
     */
    public long cashOrderQty() {
        return Codec.getLongLE(buffer, offset + CASH_ORDER_QTY_OFFSET);
    }

    /**
     * LastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * LastQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * LeavesQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * CxlQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long cxlQty() {
        return Codec.getLongLE(buffer, offset + CXL_QTY_OFFSET);
    }

    /**
     * PreMatchedCumQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long preMatchedCumQty() {
        return Codec.getLongLE(buffer, offset + PRE_MATCHED_CUM_QTY_OFFSET);
    }

    /**
     * MsgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OrdCancelReason
     *
     * @return the value, or null when the protocol declares none for {@link #ordCancelReasonRaw()}
     */
    public OrdCancelReason ordCancelReason() {
        return OrdCancelReason.get(ordCancelReasonRaw());
    }

    /**
     * OrdCancelReason
     *
     * @return the value as it was sent
     */
    public short ordCancelReasonRaw() {
        return (short) (buffer.getByte(offset + ORD_CANCEL_REASON_OFFSET) & 0xFF);
    }

    /**
     * ExecType
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * ExecType
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * OrdStatus
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * OrdStatus
     *
     * @return the value as it was sent
     */
    public byte ordStatusRaw() {
        return buffer.getByte(offset + ORD_STATUS_OFFSET);
    }

    /**
     * StipulationValue
     *
     * @return the value, or null when the protocol declares none for {@link #stipulationValueRaw()}
     */
    public StipulationValue stipulationValue() {
        return StipulationValue.get(stipulationValueRaw());
    }

    /**
     * StipulationValue
     *
     * @return the value as it was sent
     */
    public byte stipulationValueRaw() {
        return buffer.getByte(offset + STIPULATION_VALUE_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * OrdType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * OrdType
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * MaxPriceLevels
     *
     * @return the value, or null when the protocol declares none for {@link #maxPriceLevelsRaw()}
     */
    public MaxPriceLevels maxPriceLevels() {
        return MaxPriceLevels.get(maxPriceLevelsRaw());
    }

    /**
     * MaxPriceLevels
     *
     * @return the value as it was sent
     */
    public byte maxPriceLevelsRaw() {
        return buffer.getByte(offset + MAX_PRICE_LEVELS_OFFSET);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public byte timeInForceRaw() {
        return buffer.getByte(offset + TIME_IN_FORCE_OFFSET);
    }

    /**
     * OrderRestriction
     *
     * @return the value, or null when the protocol declares none for {@link #orderRestrictionRaw()}
     */
    public OrderRestriction orderRestriction() {
        return OrderRestriction.get(orderRestrictionRaw());
    }

    /**
     * OrderRestriction
     *
     * @return the value as it was sent
     */
    public byte orderRestrictionRaw() {
        return buffer.getByte(offset + ORDER_RESTRICTION_OFFSET);
    }

    /**
     * TradeThruTime
     *
     * @return the value, or null when the protocol declares none for {@link #tradeThruTimeRaw()}
     */
    public TradeThruTime tradeThruTime() {
        return TradeThruTime.get(tradeThruTimeRaw());
    }

    /**
     * TradeThruTime
     *
     * @return the value as it was sent
     */
    public char tradeThruTimeRaw() {
        return (char) (buffer.getByte(offset + TRADE_THRU_TIME_OFFSET) & 0xFF);
    }

    /**
     * LiquidityType
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityTypeRaw()}
     */
    public LiquidityType liquidityType() {
        return LiquidityType.get(liquidityTypeRaw());
    }

    /**
     * LiquidityType
     *
     * @return the value as it was sent
     */
    public char liquidityTypeRaw() {
        return (char) (buffer.getByte(offset + LIQUIDITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * LastLiquidityInd
     *
     * @return the value, or null when the protocol declares none for {@link #lastLiquidityIndRaw()}
     */
    public LastLiquidityInd lastLiquidityInd() {
        return LastLiquidityInd.get(lastLiquidityIndRaw());
    }

    /**
     * LastLiquidityInd
     *
     * @return the value as it was sent
     */
    public byte lastLiquidityIndRaw() {
        return buffer.getByte(offset + LAST_LIQUIDITY_IND_OFFSET);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * SecondaryClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secondaryClOrdId() {
        return secondaryClOrdIdView.wrap(buffer, offset + SECONDARY_CL_ORD_ID_OFFSET);
    }

    /**
     * ClientCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Board
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView board() {
        return boardView.wrap(buffer, offset + BOARD_OFFSET);
    }

    /**
     * Board
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardRaw() {
        return (Codec.getIntBE(buffer, offset + BOARD_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * BrokerRef
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerRef() {
        return brokerRefView.wrap(buffer, offset + BROKER_REF_OFFSET);
    }

    /**
     * ComplianceID
     *
     * @return the value, or null when the protocol declares none for {@link #complianceIdRaw()}
     */
    public ComplianceId complianceId() {
        return ComplianceId.get(complianceIdRaw());
    }

    /**
     * ComplianceID
     *
     * @return the value as it was sent
     */
    public char complianceIdRaw() {
        return (char) (buffer.getByte(offset + COMPLIANCE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", timeStamp=").append(timeStamp());
        builder.append(", requestTime=").append(requestTime());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", effectiveTime=").append(Long.toUnsignedString(effectiveTime()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", origOrderId=").append(Long.toUnsignedString(origOrderId()));
        builder.append(", mdEntryId=").append(Long.toUnsignedString(mdEntryId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", trdMatchId=").append(Long.toUnsignedString(trdMatchId()));
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", maxFloor=").append(Long.toUnsignedString(maxFloor()));
        builder.append(", cashOrderQty=").append(cashOrderQty());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(Long.toUnsignedString(lastQty()));
        builder.append(", leavesQty=").append(Long.toUnsignedString(leavesQty()));
        builder.append(", cxlQty=").append(Long.toUnsignedString(cxlQty()));
        builder.append(", preMatchedCumQty=").append(Long.toUnsignedString(preMatchedCumQty()));
        builder.append(", msgSeqNum=").append(msgSeqNum());
        OrdCancelReason ordCancelReason = ordCancelReason();
        if (ordCancelReason == null) {
            builder.append(", ordCancelReason=").append(ordCancelReasonRaw());
        }
        else {
            builder.append(", ordCancelReason=").append(ordCancelReason.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        StipulationValue stipulationValue = stipulationValue();
        if (stipulationValue == null) {
            builder.append(", stipulationValue=").append(stipulationValueRaw());
        }
        else {
            builder.append(", stipulationValue=").append(stipulationValue.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        MaxPriceLevels maxPriceLevels = maxPriceLevels();
        if (maxPriceLevels == null) {
            builder.append(", maxPriceLevels=").append(maxPriceLevelsRaw());
        }
        else {
            builder.append(", maxPriceLevels=").append(maxPriceLevels.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderRestriction orderRestriction = orderRestriction();
        if (orderRestriction == null) {
            builder.append(", orderRestriction=").append(orderRestrictionRaw());
        }
        else {
            builder.append(", orderRestriction=").append(orderRestriction.name());
        }
        TradeThruTime tradeThruTime = tradeThruTime();
        if (tradeThruTime == null) {
            builder.append(", tradeThruTime=").append(tradeThruTimeRaw());
        }
        else {
            builder.append(", tradeThruTime=").append(tradeThruTime.name());
        }
        LiquidityType liquidityType = liquidityType();
        if (liquidityType == null) {
            builder.append(", liquidityType=").append(liquidityTypeRaw());
        }
        else {
            builder.append(", liquidityType=").append(liquidityType.name());
        }
        LastLiquidityInd lastLiquidityInd = lastLiquidityInd();
        if (lastLiquidityInd == null) {
            builder.append(", lastLiquidityInd=").append(lastLiquidityIndRaw());
        }
        else {
            builder.append(", lastLiquidityInd=").append(lastLiquidityInd.name());
        }
        builder.append(", account=").append(account());
        builder.append(", secondaryClOrdId=").append(secondaryClOrdId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", board=").append(board());
        builder.append(", symbol=").append(symbol());
        builder.append(", brokerRef=").append(brokerRef());
        ComplianceId complianceId = complianceId();
        if (complianceId == null) {
            builder.append(", complianceId=").append(complianceIdRaw());
        }
        else {
            builder.append(", complianceId=").append(complianceId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
