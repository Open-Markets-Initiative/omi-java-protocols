package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CrossTypeOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ExecType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrdType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Side;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.WaiverIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the ExecutionReportTradeMessage message from the Bgw protocol.
 *
 * <p>
 * ExecutionReport_TradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 227;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #execIdInt()} starts, from the message's start.
     */
    public static final int EXEC_ID_INT_OFFSET = 20;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 28;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 36;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 40;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 41;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 42;

    /**
     * Where {@link #originalSystemId()} starts, from the message's start.
     */
    public static final int ORIGINAL_SYSTEM_ID_OFFSET = 50;

    /**
     * Where {@link #originalCreationTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_CREATION_TIMESTAMP_OFFSET = 58;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 66;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 9;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 74;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 9;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 82;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 9;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 90;

    /**
     * The decimal places of {@link #lastShares()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_SHARES_DECIMALS = 9;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 98;

    /**
     * Where {@link #numOfLots()} starts, from the message's start.
     */
    public static final int NUM_OF_LOTS_OFFSET = 106;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 114;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 115;

    /**
     * Where {@link #clearingFirmOptional()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OPTIONAL_OFFSET = 116;

    /**
     * Where {@link #clearingAccountOptional()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OPTIONAL_OFFSET = 120;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 134;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 164;

    /**
     * Where {@link #noLegExecutions()} starts, from the message's start.
     */
    public static final int NO_LEG_EXECUTIONS_OFFSET = 172;

    /**
     * Where {@link #secondaryExecId()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_OFFSET = 174;

    /**
     * Where {@link #linkExecId()} starts, from the message's start.
     */
    public static final int LINK_EXEC_ID_OFFSET = 182;

    /**
     * Where {@link #lastParPx()} starts, from the message's start.
     */
    public static final int LAST_PAR_PX_OFFSET = 190;

    /**
     * The decimal places of {@link #lastParPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PAR_PX_DECIMALS = 9;

    /**
     * Where {@link #deliveryStartDate()} starts, from the message's start.
     */
    public static final int DELIVERY_START_DATE_OFFSET = 198;

    /**
     * Where {@link #deliveryEndDate()} starts, from the message's start.
     */
    public static final int DELIVERY_END_DATE_OFFSET = 206;

    /**
     * Where {@link #crossIdOptional()} starts, from the message's start.
     */
    public static final int CROSS_ID_OPTIONAL_OFFSET = 214;

    /**
     * Where {@link #crossTypeOptional()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OPTIONAL_OFFSET = 222;

    /**
     * Where {@link #waiverIndicator()} starts, from the message's start.
     */
    public static final int WAIVER_INDICATOR_OFFSET = 223;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 224;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingAccountOptionalView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView memoView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView tradeTypeView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportTradeMessage() {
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
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * execID
     *
     * @return the value
     */
    public long execIdInt() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_INT_OFFSET);
    }

    /**
     * clOrdID
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * orderID
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * originalSystemID
     *
     * @return the value
     */
    public long originalSystemId() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_SYSTEM_ID_OFFSET);
    }

    /**
     * originalCreationTimestamp
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalCreationTimestamp() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_CREATION_TIMESTAMP_OFFSET);
    }

    /**
     * leavesQty
     *
     * @return the raw integer, the value times ten to the power of LEAVES_QTY_DECIMALS
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * cumQty
     *
     * @return the raw integer, the value times ten to the power of CUM_QTY_DECIMALS
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * lastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * lastShares
     *
     * @return the raw integer, the value times ten to the power of LAST_SHARES_DECIMALS
     */
    public long lastShares() {
        return Codec.getLongLE(buffer, offset + LAST_SHARES_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * numOfLots
     *
     * @return the value
     */
    public long numOfLots() {
        return Codec.getLongLE(buffer, offset + NUM_OF_LOTS_OFFSET);
    }

    /**
     * execType
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * execType
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TradeFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * liquidityIndicator
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsLiquidityIndicator() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * dealAdjustIndicator
     *
     * @return bit 1 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsDealAdjustIndicator() {
        return ((tradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsReserved3To() {
        return (int) ((tradeFlags() >>> 2) & 0x3FL);
    }

    /**
     * clearingFirm
     *
     * @return the value
     */
    public int clearingFirmOptional() {
        return Codec.getIntLE(buffer, offset + CLEARING_FIRM_OPTIONAL_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccountOptional() {
        return clearingAccountOptionalView.wrap(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * memo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * execRefID
     *
     * @return the value
     */
    public long execRefId() {
        return Codec.getLongLE(buffer, offset + EXEC_REF_ID_OFFSET);
    }

    /**
     * noLegExecutions
     *
     * @return the value
     */
    public short noLegExecutions() {
        return Codec.getShortLE(buffer, offset + NO_LEG_EXECUTIONS_OFFSET);
    }

    /**
     * secondaryExecID
     *
     * @return the value
     */
    public long secondaryExecId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_EXEC_ID_OFFSET);
    }

    /**
     * linkExecID
     *
     * @return the value
     */
    public long linkExecId() {
        return Codec.getLongLE(buffer, offset + LINK_EXEC_ID_OFFSET);
    }

    /**
     * lastParPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PAR_PX_DECIMALS
     */
    public long lastParPx() {
        return Codec.getLongLE(buffer, offset + LAST_PAR_PX_OFFSET);
    }

    /**
     * deliveryStartDate
     *
     * @return nanoseconds since the Unix epoch
     */
    public long deliveryStartDate() {
        return Codec.getLongLE(buffer, offset + DELIVERY_START_DATE_OFFSET);
    }

    /**
     * deliveryEndDate
     *
     * @return nanoseconds since the Unix epoch
     */
    public long deliveryEndDate() {
        return Codec.getLongLE(buffer, offset + DELIVERY_END_DATE_OFFSET);
    }

    /**
     * crossID
     *
     * @return the value
     */
    public long crossIdOptional() {
        return Codec.getLongLE(buffer, offset + CROSS_ID_OPTIONAL_OFFSET);
    }

    /**
     * crossType
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeOptionalRaw()}
     */
    public CrossTypeOptional crossTypeOptional() {
        return CrossTypeOptional.get(crossTypeOptionalRaw());
    }

    /**
     * crossType
     *
     * @return the value as it was sent
     */
    public char crossTypeOptionalRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * waiverIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #waiverIndicatorRaw()}
     */
    public WaiverIndicator waiverIndicator() {
        return WaiverIndicator.get(waiverIndicatorRaw());
    }

    /**
     * waiverIndicator
     *
     * @return the value as it was sent
     */
    public short waiverIndicatorRaw() {
        return (short) (buffer.getByte(offset + WAIVER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * tradeType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeType() {
        return tradeTypeView.wrap(buffer, offset + TRADE_TYPE_OFFSET);
    }

    /**
     * tradeType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradeTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADE_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        builder.append(", execIdInt=").append(execIdInt());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderId=").append(orderId());
        builder.append(", originalSystemId=").append(originalSystemId());
        builder.append(", originalCreationTimestamp=").append(Long.toUnsignedString(originalCreationTimestamp()));
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastShares=").append(lastShares());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", numOfLots=").append(numOfLots());
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        builder.append(", clearingFirmOptional=").append(clearingFirmOptional());
        builder.append(", clearingAccountOptional=").append(clearingAccountOptional());
        builder.append(", memo=").append(memo());
        builder.append(", execRefId=").append(execRefId());
        builder.append(", noLegExecutions=").append(noLegExecutions());
        builder.append(", secondaryExecId=").append(secondaryExecId());
        builder.append(", linkExecId=").append(linkExecId());
        builder.append(", lastParPx=").append(lastParPx());
        builder.append(", deliveryStartDate=").append(deliveryStartDate());
        builder.append(", deliveryEndDate=").append(deliveryEndDate());
        builder.append(", crossIdOptional=").append(crossIdOptional());
        CrossTypeOptional crossTypeOptional = crossTypeOptional();
        if (crossTypeOptional == null) {
            builder.append(", crossTypeOptional=").append(crossTypeOptionalRaw());
        }
        else {
            builder.append(", crossTypeOptional=").append(crossTypeOptional.name());
        }
        WaiverIndicator waiverIndicator = waiverIndicator();
        if (waiverIndicator == null) {
            builder.append(", waiverIndicator=").append(waiverIndicatorRaw());
        }
        else {
            builder.append(", waiverIndicator=").append(waiverIndicator.name());
        }
        builder.append(", tradeType=").append(tradeType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
