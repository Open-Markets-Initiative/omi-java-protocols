package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ExecRestatementReason;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ExecType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrdType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrderState;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrderStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Side;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the ExecutionReportModifyMessage message from the Bgw protocol.
 *
 * <p>
 * ExecutionReport_ModifyMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportModifyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Modify Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 153;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 20;

    /**
     * Where {@link #systemSequenceId()} starts, from the message's start.
     */
    public static final int SYSTEM_SEQUENCE_ID_OFFSET = 28;

    /**
     * Where {@link #transactTimeUtcTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_UTC_TIMESTAMP_OFFSET = 32;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 40;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 48;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 52;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 53;

    /**
     * Where {@link #originalSystemId()} starts, from the message's start.
     */
    public static final int ORIGINAL_SYSTEM_ID_OFFSET = 54;

    /**
     * Where {@link #originalCreationTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_CREATION_TIMESTAMP_OFFSET = 62;

    /**
     * Where {@link #origClOrdIDOptional()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OPTIONAL_OFFSET = 70;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 78;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 9;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 86;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 9;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 94;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #meAcceptanceTime()} starts, from the message's start.
     */
    public static final int ME_ACCEPTANCE_TIME_OFFSET = 102;

    /**
     * Where {@link #timePriority()} starts, from the message's start.
     */
    public static final int TIME_PRIORITY_OFFSET = 110;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 118;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 119;

    /**
     * Where {@link #orderState()} starts, from the message's start.
     */
    public static final int ORDER_STATE_OFFSET = 120;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 121;

    /**
     * Where {@link #orderModificationFlags()} starts, from the message's start.
     */
    public static final int ORDER_MODIFICATION_FLAGS_OFFSET = 122;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 123;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView memoView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportModifyMessage() {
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
     * systemID
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getLongLE(buffer, offset + SYSTEM_ID_OFFSET);
    }

    /**
     * systemSequenceID
     *
     * @return the value
     */
    public int systemSequenceId() {
        return Codec.getIntLE(buffer, offset + SYSTEM_SEQUENCE_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeUtcTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_UTC_TIMESTAMP_OFFSET);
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
     * origClOrdID
     *
     * @return the value
     */
    public long origClOrdIDOptional() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OPTIONAL_OFFSET);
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
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * meAcceptanceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long meAcceptanceTime() {
        return Codec.getLongLE(buffer, offset + ME_ACCEPTANCE_TIME_OFFSET);
    }

    /**
     * timePriority
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timePriority() {
        return Codec.getLongLE(buffer, offset + TIME_PRIORITY_OFFSET);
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
     * orderStatus
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * orderStatus
     *
     * @return the value as it was sent
     */
    public short orderStatusRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * orderState
     *
     * @return the value, or null when the protocol declares none for {@link #orderStateRaw()}
     */
    public OrderState orderState() {
        return OrderState.get(orderStateRaw());
    }

    /**
     * orderState
     *
     * @return the value as it was sent
     */
    public short orderStateRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATE_OFFSET) & 0xFF);
    }

    /**
     * execRestatementReason
     *
     * @return the value, or null when the protocol declares none for {@link #execRestatementReasonRaw()}
     */
    public ExecRestatementReason execRestatementReason() {
        return ExecRestatementReason.get(execRestatementReasonRaw());
    }

    /**
     * execRestatementReason
     *
     * @return the value as it was sent
     */
    public short execRestatementReasonRaw() {
        return (short) (buffer.getByte(offset + EXEC_RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * OrderFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderModificationFlags() {
        return buffer.getByte(offset + ORDER_MODIFICATION_FLAGS_OFFSET);
    }

    /**
     * stopLimitPriceChanged
     *
     * @return bit 0 of {@link #orderModificationFlags()}
     */
    public boolean orderModificationFlagsStopLimitPriceChanged() {
        return (orderModificationFlags() & 1L) != 0L;
    }

    /**
     * stopElected
     *
     * @return bit 1 of {@link #orderModificationFlags()}
     */
    public boolean orderModificationFlagsStopElected() {
        return ((orderModificationFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #orderModificationFlags()}
     */
    public int orderModificationFlagsReserved3To() {
        return (int) ((orderModificationFlags() >>> 2) & 0x3FL);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        builder.append(", systemId=").append(systemId());
        builder.append(", systemSequenceId=").append(systemSequenceId());
        builder.append(", transactTimeUtcTimestamp=").append(transactTimeUtcTimestamp());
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
        builder.append(", originalSystemId=").append(originalSystemId());
        builder.append(", originalCreationTimestamp=").append(Long.toUnsignedString(originalCreationTimestamp()));
        builder.append(", origClOrdIDOptional=").append(origClOrdIDOptional());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", meAcceptanceTime=").append(meAcceptanceTime());
        builder.append(", timePriority=").append(timePriority());
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        OrderState orderState = orderState();
        if (orderState == null) {
            builder.append(", orderState=").append(orderStateRaw());
        }
        else {
            builder.append(", orderState=").append(orderState.name());
        }
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        builder.append(", orderModificationFlags=").append(orderModificationFlags());
        builder.append(", memo=").append(memo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
