package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.AggressorFlag;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.TextView;

/**
 * Represents the PendingFill message from the OrderService protocol.
 *
 * <p>
 * Notification of expected fill
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PendingFill extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pending Fill";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #clOrderId()} starts, from the message's start.
     */
    public static final int CL_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #tradeLinkId()} starts, from the message's start.
     */
    public static final int TRADE_LINK_ID_OFFSET = 12;

    /**
     * Where {@link #fillAmt()} starts, from the message's start.
     */
    public static final int FILL_AMT_OFFSET = 16;

    /**
     * The decimal places of {@link #fillAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_AMT_DECIMALS = 2;

    /**
     * Where {@link #fillRate()} starts, from the message's start.
     */
    public static final int FILL_RATE_OFFSET = 24;

    /**
     * The decimal places of {@link #fillRate()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_RATE_DECIMALS = 5;

    /**
     * Where {@link #aggressorFlag()} starts, from the message's start.
     */
    public static final int AGGRESSOR_FLAG_OFFSET = 28;

    /**
     * Where {@link #execBroker()} starts, from the message's start.
     */
    public static final int EXEC_BROKER_OFFSET = 29;

    private final TextView execBrokerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PendingFill() {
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
     * Link between pending fill and trade
     *
     * @return the value
     */
    public int tradeLinkId() {
        return Codec.getIntBE(buffer, offset + TRADE_LINK_ID_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clOrderId=").append(clOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", tradeLinkId=").append(tradeLinkId());
        builder.append(", fillAmt=").append(fillAmt());
        builder.append(", fillRate=").append(fillRate());
        AggressorFlag aggressorFlag = aggressorFlag();
        if (aggressorFlag == null) {
            builder.append(", aggressorFlag=").append(aggressorFlagRaw());
        }
        else {
            builder.append(", aggressorFlag=").append(aggressorFlag.name());
        }
        builder.append(", execBroker=").append(execBroker());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
