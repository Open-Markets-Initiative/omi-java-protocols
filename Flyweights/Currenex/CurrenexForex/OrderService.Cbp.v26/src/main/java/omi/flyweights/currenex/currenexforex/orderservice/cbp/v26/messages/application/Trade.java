package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.AggressorFlag;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.ExecType;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.Side;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.TextView;

/**
 * Represents the Trade message from the OrderService protocol.
 *
 * <p>
 * Trade execution notification
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Trade extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 85;

    /**
     * Where {@link #clOrderId()} starts, from the message's start.
     */
    public static final int CL_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 14;

    /**
     * Where {@link #fillAmt()} starts, from the message's start.
     */
    public static final int FILL_AMT_OFFSET = 15;

    /**
     * The decimal places of {@link #fillAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_AMT_DECIMALS = 2;

    /**
     * Where {@link #fillRate()} starts, from the message's start.
     */
    public static final int FILL_RATE_OFFSET = 23;

    /**
     * The decimal places of {@link #fillRate()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_RATE_DECIMALS = 5;

    /**
     * Where {@link #execBroker()} starts, from the message's start.
     */
    public static final int EXEC_BROKER_OFFSET = 27;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 31;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 51;

    /**
     * Where {@link #settleDate()} starts, from the message's start.
     */
    public static final int SETTLE_DATE_OFFSET = 52;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 60;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 68;

    /**
     * Where {@link #leavesAmt()} starts, from the message's start.
     */
    public static final int LEAVES_AMT_OFFSET = 76;

    /**
     * The decimal places of {@link #leavesAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_AMT_DECIMALS = 2;

    /**
     * Where {@link #aggressorFlag()} starts, from the message's start.
     */
    public static final int AGGRESSOR_FLAG_OFFSET = 84;

    private final TextView execBrokerView = new TextView(4, (byte) ' ', false, true);

    private final TextView executionIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Trade() {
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
     * Client order ID
     *
     * @return the value
     */
    public int clOrderId() {
        return Codec.getIntBE(buffer, offset + CL_ORDER_ID_OFFSET);
    }

    /**
     * Assigned server order ID
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Numeric instrument identifier
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * B=Buy,S=Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B=Buy,S=Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Filled amount
     *
     * @return the raw integer, the value times ten to the power of FILL_AMT_DECIMALS
     */
    public long fillAmt() {
        return Codec.getLongBE(buffer, offset + FILL_AMT_OFFSET);
    }

    /**
     * Filled rate
     *
     * @return the raw integer, the value times ten to the power of FILL_RATE_DECIMALS
     */
    public int fillRate() {
        return Codec.getIntBE(buffer, offset + FILL_RATE_OFFSET);
    }

    /**
     * Broker code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView execBroker() {
        return execBrokerView.wrap(buffer, offset + EXEC_BROKER_OFFSET);
    }

    /**
     * Broker code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long execBrokerRaw() {
        return (Codec.getIntBE(buffer, offset + EXEC_BROKER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Trade identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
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
        builder.append("clOrderId=").append(clOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", instrumentIndex=").append(instrumentIndex());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", fillAmt=").append(fillAmt());
        builder.append(", fillRate=").append(fillRate());
        builder.append(", execBroker=").append(execBroker());
        builder.append(", executionId=").append(executionId());
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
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
