package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.AggressorSide;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.TradeCondition;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Codec;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Flyweight;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;

/**
 * Represents the ExecutionSummaryMessage message from the Eobi protocol.
 *
 * <p>
 * Published whenever an incoming order is executed, carrying information on the execution of that incoming order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Summary Message";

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
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 16;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 24;

    /**
     * Where {@link #aggressorSide()} starts, from the message's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 32;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 33;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 40;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 6;

    /**
     * Where {@link #restingHiddenQty()} starts, from the message's start.
     */
    public static final int RESTING_HIDDEN_QTY_OFFSET = 48;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionSummaryMessage() {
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
     * Unique instrument identifier.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Always identical to the matching engine in timestamp.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long aggressorTimestamp() {
        return Codec.getLongLE(buffer, offset + AGGRESSOR_TIMESTAMP_OFFSET);
    }

    /**
     * Matching timestamp.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * The potential matchable quantity for the auction.
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Side of the incoming order.
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorSideRaw()}
     */
    public AggressorSide aggressorSide() {
        return AggressorSide.get(aggressorSideRaw());
    }

    /**
     * Side of the incoming order.
     *
     * @return the value as it was sent
     */
    public short aggressorSideRaw() {
        return (short) (buffer.getByte(offset + AGGRESSOR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether a synthetic match is occured.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * Indicates whether a synthetic match is occured.
     *
     * @return the value as it was sent
     */
    public short tradeConditionRaw() {
        return (short) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Indicating the potential Auction price for a crossed order book.
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Quantity of matched passive orders that is not displayed to the market.
     *
     * @return the value
     */
    public long restingHiddenQty() {
        return Codec.getLongLE(buffer, offset + RESTING_HIDDEN_QTY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", aggressorTimestamp=").append(aggressorTimestamp());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
