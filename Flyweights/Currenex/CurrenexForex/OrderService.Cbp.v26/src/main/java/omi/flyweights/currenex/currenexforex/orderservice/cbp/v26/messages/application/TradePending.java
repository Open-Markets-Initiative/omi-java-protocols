package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.AggressorFlag;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.ExecType;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;

/**
 * Represents the TradePending message from the OrderService protocol.
 *
 * <p>
 * Trade notification linked to pending fill
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradePending extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Pending";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 0;

    /**
     * Where {@link #settleDate()} starts, from the message's start.
     */
    public static final int SETTLE_DATE_OFFSET = 1;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 9;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 17;

    /**
     * Where {@link #leavesAmt()} starts, from the message's start.
     */
    public static final int LEAVES_AMT_OFFSET = 25;

    /**
     * The decimal places of {@link #leavesAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_AMT_DECIMALS = 2;

    /**
     * Where {@link #aggressorFlag()} starts, from the message's start.
     */
    public static final int AGGRESSOR_FLAG_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradePending() {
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
     * Execution Type
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Execution Type
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Settlement timestamp ms
     *
     * @return the value
     */
    public long settleDate() {
        return Codec.getLongBE(buffer, offset + SETTLE_DATE_OFFSET);
    }

    /**
     * Trade date timestamp ms
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getLongBE(buffer, offset + TRADE_DATE_OFFSET);
    }

    /**
     * Transaction timestamp ms
     *
     * @return the value
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Remaining amount
     *
     * @return the raw integer, the value times ten to the power of LEAVES_AMT_DECIMALS
     */
    public long leavesAmt() {
        return Codec.getLongBE(buffer, offset + LEAVES_AMT_OFFSET);
    }

    /**
     * Aggressor Flag
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorFlagRaw()}
     */
    public AggressorFlag aggressorFlag() {
        return AggressorFlag.get(aggressorFlagRaw());
    }

    /**
     * Aggressor Flag
     *
     * @return the value as it was sent
     */
    public char aggressorFlagRaw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ExecType execType = execType();
        if (execType == null) {
            builder.append("execType=").append(execTypeRaw());
        }
        else {
            builder.append("execType=").append(execType.name());
        }
        builder.append(", settleDate=").append(settleDate());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", leavesAmt=").append(leavesAmt());
        AggressorFlag aggressorFlag = aggressorFlag();
        if (aggressorFlag == null) {
            builder.append(", aggressorFlag=").append(aggressorFlagRaw());
        }
        else {
            builder.append(", aggressorFlag=").append(aggressorFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
