package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Message;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.TextView;

/**
 * Represents the UserOrderLimitUpdateOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * User Order Limit Update Out, carried in the MS_ORDER_VAL_LIMIT_DATA structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserOrderLimitUpdateOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Order Limit Update Out Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 166;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 5;

    /**
     * Where {@link #userName()} starts, from the message's start.
     */
    public static final int USER_NAME_OFFSET = 7;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 32;

    /**
     * Where {@link #userType()} starts, from the message's start.
     */
    public static final int USER_TYPE_OFFSET = 36;

    /**
     * Where {@link #branchBuyValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_BUY_VALUE_LIMIT_OFFSET = 38;

    /**
     * The decimal places of {@link #branchBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_BUY_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #branchSellValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_SELL_VALUE_LIMIT_OFFSET = 46;

    /**
     * The decimal places of {@link #branchSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_SELL_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #branchUsedBuyValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_USED_BUY_VALUE_LIMIT_OFFSET = 54;

    /**
     * Where {@link #branchUsedSellValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_USED_SELL_VALUE_LIMIT_OFFSET = 62;

    /**
     * Where {@link #userOrderBuyValueLimit()} starts, from the message's start.
     */
    public static final int USER_ORDER_BUY_VALUE_LIMIT_OFFSET = 70;

    /**
     * The decimal places of {@link #userOrderBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_ORDER_BUY_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #userOrderSellValueLimit()} starts, from the message's start.
     */
    public static final int USER_ORDER_SELL_VALUE_LIMIT_OFFSET = 78;

    /**
     * The decimal places of {@link #userOrderSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_ORDER_SELL_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #userOrderUsedBuyValueLimit()} starts, from the message's start.
     */
    public static final int USER_ORDER_USED_BUY_VALUE_LIMIT_OFFSET = 86;

    /**
     * Where {@link #userOrderUsedSellValueLimit()} starts, from the message's start.
     */
    public static final int USER_ORDER_USED_SELL_VALUE_LIMIT_OFFSET = 94;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView userNameView = new TextView(25, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserOrderLimitUpdateOutMessage() {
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
     * This field should contain the Branch ID to which the broker belongs
     *
     * @return the value
     */
    public short branchId() {
        return Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * This field contains the name of user
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userName() {
        return userNameView.wrap(buffer, offset + USER_NAME_OFFSET);
    }

    /**
     * UserID
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * This field can take one of the following values. • ‘0’ denotes Dealer • ‘4’ denotes Corporate Manager • ‘5’ denotes Branch Manager This field should be set to zero while sending to the host
     *
     * @return the value
     */
    public short userType() {
        return Codec.getShortBE(buffer, offset + USER_TYPE_OFFSET);
    }

    /**
     * This field should contain branch buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchBuyValueLimit() {
        double carried = branchBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain branch buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double branchBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain branch sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchSellValueLimit() {
        double carried = branchSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain branch sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double branchSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_SELL_VALUE_LIMIT_OFFSET));
    }

    /**
     * BranchUsedBuyValueLimit
     *
     * @return the whole number the double carries, or -1 when {@link #branchUsedBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchUsedBuyValueLimit() {
        double carried = branchUsedBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * BranchUsedBuyValueLimit
     *
     * @return the double as it was sent
     */
    public double branchUsedBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_USED_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * BranchUsedSellValueLimit
     *
     * @return the whole number the double carries, or -1 when {@link #branchUsedSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchUsedSellValueLimit() {
        double carried = branchUsedSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * BranchUsedSellValueLimit
     *
     * @return the double as it was sent
     */
    public double branchUsedSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_USED_SELL_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain user buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_ORDER_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #userOrderBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userOrderBuyValueLimit() {
        double carried = userOrderBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain user buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double userOrderBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_ORDER_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain user sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_ORDER_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #userOrderSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userOrderSellValueLimit() {
        double carried = userOrderSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain user sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double userOrderSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_ORDER_SELL_VALUE_LIMIT_OFFSET));
    }

    /**
     * UserOrderUsedBuyValueLimit
     *
     * @return the whole number the double carries, or -1 when {@link #userOrderUsedBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userOrderUsedBuyValueLimit() {
        double carried = userOrderUsedBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * UserOrderUsedBuyValueLimit
     *
     * @return the double as it was sent
     */
    public double userOrderUsedBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_ORDER_USED_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * UserOrderUsedSellValueLimit
     *
     * @return the whole number the double carries, or -1 when {@link #userOrderUsedSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userOrderUsedSellValueLimit() {
        double carried = userOrderUsedSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * UserOrderUsedSellValueLimit
     *
     * @return the double as it was sent
     */
    public double userOrderUsedSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_ORDER_USED_SELL_VALUE_LIMIT_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", branchId=").append(branchId());
        builder.append(", userName=").append(userName());
        builder.append(", userId=").append(userId());
        builder.append(", userType=").append(userType());
        long branchBuyValueLimit = branchBuyValueLimit();
        if (branchBuyValueLimit < 0) {
            builder.append(", branchBuyValueLimit=").append(branchBuyValueLimitRaw());
        }
        else {
            builder.append(", branchBuyValueLimit=").append(branchBuyValueLimit);
        }
        long branchSellValueLimit = branchSellValueLimit();
        if (branchSellValueLimit < 0) {
            builder.append(", branchSellValueLimit=").append(branchSellValueLimitRaw());
        }
        else {
            builder.append(", branchSellValueLimit=").append(branchSellValueLimit);
        }
        long branchUsedBuyValueLimit = branchUsedBuyValueLimit();
        if (branchUsedBuyValueLimit < 0) {
            builder.append(", branchUsedBuyValueLimit=").append(branchUsedBuyValueLimitRaw());
        }
        else {
            builder.append(", branchUsedBuyValueLimit=").append(branchUsedBuyValueLimit);
        }
        long branchUsedSellValueLimit = branchUsedSellValueLimit();
        if (branchUsedSellValueLimit < 0) {
            builder.append(", branchUsedSellValueLimit=").append(branchUsedSellValueLimitRaw());
        }
        else {
            builder.append(", branchUsedSellValueLimit=").append(branchUsedSellValueLimit);
        }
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
        long userOrderUsedBuyValueLimit = userOrderUsedBuyValueLimit();
        if (userOrderUsedBuyValueLimit < 0) {
            builder.append(", userOrderUsedBuyValueLimit=").append(userOrderUsedBuyValueLimitRaw());
        }
        else {
            builder.append(", userOrderUsedBuyValueLimit=").append(userOrderUsedBuyValueLimit);
        }
        long userOrderUsedSellValueLimit = userOrderUsedSellValueLimit();
        if (userOrderUsedSellValueLimit < 0) {
            builder.append(", userOrderUsedSellValueLimit=").append(userOrderUsedSellValueLimitRaw());
        }
        else {
            builder.append(", userOrderUsedSellValueLimit=").append(userOrderUsedSellValueLimit);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
