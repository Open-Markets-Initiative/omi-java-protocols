package omi.flyweights.eurex.t7.eobi.fbe.v3_0.messages.application;

import omi.flyweights.eurex.t7.eobi.fbe.v3_0.enums.AggressorSide;
import omi.flyweights.eurex.t7.eobi.fbe.v3_0.enums.TradeCondition;
import omi.flyweights.eurex.t7.eobi.fbe.v3_0.types.Codec;
import omi.flyweights.eurex.t7.eobi.fbe.v3_0.types.Flyweight;
import omi.flyweights.eurex.t7.eobi.fbe.v3_0.types.Message;

/**
 * Represents the ExecutionSummary message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionSummary extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Summary";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #aggressorTimestamp()} starts, from the message's start.
     */
    public static final int AGGRESSOR_TIMESTAMP_OFFSET = 8;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 16;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 24;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 32;

    /**
     * Where {@link #aggressorSide()} starts, from the message's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 36;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 37;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 40;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #restingHiddenQty()} starts, from the message's start.
     */
    public static final int RESTING_HIDDEN_QTY_OFFSET = 48;

    /**
     * Where {@link #restingCxlQty()} starts, from the message's start.
     */
    public static final int RESTING_CXL_QTY_OFFSET = 52;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionSummary() {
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
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Aggressor Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long aggressorTimestamp() {
        return Codec.getLongLE(buffer, offset + AGGRESSOR_TIMESTAMP_OFFSET);
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Exec Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Total executed matched quantity of this match event
     *
     * @return the value
     */
    public int lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Aggressor Side
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorSideRaw()}
     */
    public AggressorSide aggressorSide() {
        return AggressorSide.get(aggressorSideRaw());
    }

    /**
     * Aggressor Side
     *
     * @return the value as it was sent
     */
    public short aggressorSideRaw() {
        return (short) (buffer.getByte(offset + AGGRESSOR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade Condition
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * Trade Condition
     *
     * @return the value as it was sent
     */
    public short tradeConditionRaw() {
        return (short) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Resting Hidden Qty
     *
     * @return the value
     */
    public int restingHiddenQty() {
        return Codec.getIntLE(buffer, offset + RESTING_HIDDEN_QTY_OFFSET);
    }

    /**
     * Resting Cxl Qty
     *
     * @return the value
     */
    public int restingCxlQty() {
        return Codec.getIntLE(buffer, offset + RESTING_CXL_QTY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", aggressorTimestamp=").append(aggressorTimestamp());
        builder.append(", requestTime=").append(requestTime());
        builder.append(", execId=").append(execId());
        builder.append(", lastQty=").append(lastQty());
        AggressorSide aggressorSide = aggressorSide();
        if (aggressorSide == null) {
            builder.append(", aggressorSide=").append(aggressorSideRaw());
        }
        else {
            builder.append(", aggressorSide=").append(aggressorSide.name());
        }
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        builder.append(", lastPx=").append(lastPx());
        builder.append(", restingHiddenQty=").append(restingHiddenQty());
        builder.append(", restingCxlQty=").append(restingCxlQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
