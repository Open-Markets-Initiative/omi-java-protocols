package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.messages.application;

import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.BaseLiquidityIndicator;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.ExecRestatementReason;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums.Side;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Codec;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Flyweight;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.Message;
import omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.types.TextView;

/**
 * Represents the ExecutionRestatementAuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Execution Restated messages will be issued for all (unbroken) fills of MOC orders after the closing price has been determined
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionRestatementAuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Restatement Au Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #tradingParticipantId()} starts, from the message's start.
     */
    public static final int TRADING_PARTICIPANT_ID_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 30;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 38;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 46;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 50;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 51;

    /**
     * Where {@link #transactId()} starts, from the message's start.
     */
    public static final int TRANSACT_ID_OFFSET = 57;

    /**
     * Where {@link #baseLiquidityIndicator()} starts, from the message's start.
     */
    public static final int BASE_LIQUIDITY_INDICATOR_OFFSET = 67;

    /**
     * Where {@link #contraParticipantId()} starts, from the message's start.
     */
    public static final int CONTRA_PARTICIPANT_ID_OFFSET = 68;

    /**
     * Where {@link #feeCode()} starts, from the message's start.
     */
    public static final int FEE_CODE_OFFSET = 70;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 72;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView transactIdView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView feeCodeView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionRestatementAuEquitiesV() {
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
     * The time the event occurred in the Matching Engine (not the time the message was sent)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * The (4 digit) trading participant identifier
     *
     * @return the value
     */
    public int tradingParticipantId() {
        return Codec.getShortLE(buffer, offset + TRADING_PARTICIPANT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Unique Id chosen by the participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Execution Id. Unique across all matching units on a given day
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Price of this fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Executed quantity
     *
     * @return the value
     */
    public long lastShares() {
        return Codec.getIntLE(buffer, offset + LAST_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Instrument symbol (upper case alphanumeric)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Instrument symbol (upper case alphanumeric)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Transaction Identifier as sent to CHESS for this order execution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactId() {
        return transactIdView.wrap(buffer, offset + TRANSACT_ID_OFFSET);
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value, or null when the protocol declares none for {@link #baseLiquidityIndicatorRaw()}
     */
    public BaseLiquidityIndicator baseLiquidityIndicator() {
        return BaseLiquidityIndicator.get(baseLiquidityIndicatorRaw());
    }

    /**
     * Indicates whether the trade added or removed liquidity
     *
     * @return the value as it was sent
     */
    public char baseLiquidityIndicatorRaw() {
        return (char) (buffer.getByte(offset + BASE_LIQUIDITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Trading Participant Identifier (PID) of the counter party on a trade. 0 If unattributed
     *
     * @return the value
     */
    public int contraParticipantId() {
        return Codec.getShortLE(buffer, offset + CONTRA_PARTICIPANT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates fee associated with an execution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeCode() {
        return feeCodeView.wrap(buffer, offset + FEE_CODE_OFFSET);
    }

    /**
     * Indicates fee associated with an execution
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + FEE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * The reason for this Order Execution Restated message
     *
     * @return the value, or null when the protocol declares none for {@link #execRestatementReasonRaw()}
     */
    public ExecRestatementReason execRestatementReason() {
        return ExecRestatementReason.get(execRestatementReasonRaw());
    }

    /**
     * The reason for this Order Execution Restated message
     *
     * @return the value as it was sent
     */
    public char execRestatementReasonRaw() {
        return (char) (buffer.getByte(offset + EXEC_RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", tradingParticipantId=").append(tradingParticipantId());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastShares=").append(lastShares());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", transactId=").append(transactId());
        BaseLiquidityIndicator baseLiquidityIndicator = baseLiquidityIndicator();
        if (baseLiquidityIndicator == null) {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicatorRaw());
        }
        else {
            builder.append(", baseLiquidityIndicator=").append(baseLiquidityIndicator.name());
        }
        builder.append(", contraParticipantId=").append(contraParticipantId());
        builder.append(", feeCode=").append(feeCode());
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
