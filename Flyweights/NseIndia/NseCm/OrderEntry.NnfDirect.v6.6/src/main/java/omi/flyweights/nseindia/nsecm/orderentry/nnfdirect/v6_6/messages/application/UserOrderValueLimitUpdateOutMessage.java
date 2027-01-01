package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_6.messages.application;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Codec;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Flyweight;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.Message;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_6.types.TextView;

/**
 * Represents the UserOrderValueLimitUpdateOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as USER_ORDER_LIMIT_UPDATE_OUT
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserOrderValueLimitUpdateOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Order Value Limit Update Out Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 102;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #branch()} starts, from the message's start.
     */
    public static final int BRANCH_OFFSET = 6;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 34;

    /**
     * Where {@link #userOrderBuyValueLimit()} starts, from the message's start.
     */
    public static final int USER_ORDER_BUY_VALUE_LIMIT_OFFSET = 54;

    /**
     * The decimal places of {@link #userOrderBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_ORDER_BUY_VALUE_LIMIT_DECIMALS = 7;

    /**
     * Where {@link #userOrderSellValueLimit()} starts, from the message's start.
     */
    public static final int USER_ORDER_SELL_VALUE_LIMIT_OFFSET = 86;

    /**
     * The decimal places of {@link #userOrderSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_ORDER_SELL_VALUE_LIMIT_DECIMALS = 7;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserOrderValueLimitUpdateOutMessage() {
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
     * This field should contain the trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * This field should contain the branch number for which limit to be set This field should contain the branch number of user for which limit to be set 7
     *
     * @return the value
     */
    public short branch() {
        return Codec.getShortBE(buffer, offset + BRANCH_OFFSET);
    }

    /**
     * This field should contain User ID of user/broker
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Buy value limit set for the user
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_ORDER_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #userOrderBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userOrderBuyValueLimit() {
        double carried = userOrderBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Buy value limit set for the user
     *
     * @return the double as it was sent
     */
    public double userOrderBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_ORDER_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * Sell value limit set for the user
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_ORDER_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #userOrderSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userOrderSellValueLimit() {
        double carried = userOrderSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Sell value limit set for the user
     *
     * @return the double as it was sent
     */
    public double userOrderSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_ORDER_SELL_VALUE_LIMIT_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", branch=").append(branch());
        builder.append(", userId=").append(userId());
        long userOrderBuyValueLimit = userOrderBuyValueLimit();
        if (userOrderBuyValueLimit < 0) {
            builder.append(", userOrderBuyValueLimit=").append(userOrderBuyValueLimitRaw());
        }
        else {
            builder.append(", userOrderBuyValueLimit=").append(userOrderBuyValueLimit);
        }
        long userOrderSellValueLimit = userOrderSellValueLimit();
        if (userOrderSellValueLimit < 0) {
            builder.append(", userOrderSellValueLimit=").append(userOrderSellValueLimitRaw());
        }
        else {
            builder.append(", userOrderSellValueLimit=").append(userOrderSellValueLimit);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
