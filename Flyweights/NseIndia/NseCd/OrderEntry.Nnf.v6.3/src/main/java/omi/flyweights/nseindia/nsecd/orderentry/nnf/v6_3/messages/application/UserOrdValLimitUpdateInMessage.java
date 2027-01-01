package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Message;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.TextView;

/**
 * Represents the UserOrdValLimitUpdateInMessage message from the OrderEntry protocol.
 *
 * <p>
 * User Ord Val Limit Update In, carried in the USER_ORD_VAL_LIMIT_UPDATE_REQ structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserOrdValLimitUpdateInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Ord Val Limit Update In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 168;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 6;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 34;

    /**
     * Where {@link #userLimits1UserOrderBuyValueLimit()} starts, from the message's start.
     */
    public static final int USER_LIMITS_1_USER_ORDER_BUY_VALUE_LIMIT_OFFSET = 72;

    /**
     * The decimal places of {@link #userLimits1UserOrderBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_LIMITS_1_USER_ORDER_BUY_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #userLimits1UserOrderSellValueLimit()} starts, from the message's start.
     */
    public static final int USER_LIMITS_1_USER_ORDER_SELL_VALUE_LIMIT_OFFSET = 80;

    /**
     * The decimal places of {@link #userLimits1UserOrderSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_LIMITS_1_USER_ORDER_SELL_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #userLimits2UserOrderBuyValueLimit()} starts, from the message's start.
     */
    public static final int USER_LIMITS_2_USER_ORDER_BUY_VALUE_LIMIT_OFFSET = 136;

    /**
     * The decimal places of {@link #userLimits2UserOrderBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_LIMITS_2_USER_ORDER_BUY_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #userLimits2UserOrderSellValueLimit()} starts, from the message's start.
     */
    public static final int USER_LIMITS_2_USER_ORDER_SELL_VALUE_LIMIT_OFFSET = 144;

    /**
     * The decimal places of {@link #userLimits2UserOrderSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int USER_LIMITS_2_USER_ORDER_SELL_VALUE_LIMIT_DECIMALS = 12;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserOrdValLimitUpdateInMessage() {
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
     * UserID
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * This field should contain user buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_LIMITS_1_USER_ORDER_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #userLimits1UserOrderBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userLimits1UserOrderBuyValueLimit() {
        double carried = userLimits1UserOrderBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain user buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double userLimits1UserOrderBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_LIMITS_1_USER_ORDER_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain user sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_LIMITS_1_USER_ORDER_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #userLimits1UserOrderSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userLimits1UserOrderSellValueLimit() {
        double carried = userLimits1UserOrderSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain user sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double userLimits1UserOrderSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_LIMITS_1_USER_ORDER_SELL_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain user buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_LIMITS_2_USER_ORDER_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #userLimits2UserOrderBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userLimits2UserOrderBuyValueLimit() {
        double carried = userLimits2UserOrderBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain user buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double userLimits2UserOrderBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_LIMITS_2_USER_ORDER_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain user sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of USER_LIMITS_2_USER_ORDER_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #userLimits2UserOrderSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long userLimits2UserOrderSellValueLimit() {
        double carried = userLimits2UserOrderSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain user sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double userLimits2UserOrderSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + USER_LIMITS_2_USER_ORDER_SELL_VALUE_LIMIT_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", branchId=").append(branchId());
        builder.append(", userId=").append(userId());
        long userLimits1UserOrderBuyValueLimit = userLimits1UserOrderBuyValueLimit();
        if (userLimits1UserOrderBuyValueLimit < 0) {
            builder.append(", userLimits1UserOrderBuyValueLimit=").append(userLimits1UserOrderBuyValueLimitRaw());
        }
        else {
            builder.append(", userLimits1UserOrderBuyValueLimit=").append(userLimits1UserOrderBuyValueLimit);
        }
        long userLimits1UserOrderSellValueLimit = userLimits1UserOrderSellValueLimit();
        if (userLimits1UserOrderSellValueLimit < 0) {
            builder.append(", userLimits1UserOrderSellValueLimit=").append(userLimits1UserOrderSellValueLimitRaw());
        }
        else {
            builder.append(", userLimits1UserOrderSellValueLimit=").append(userLimits1UserOrderSellValueLimit);
        }
        long userLimits2UserOrderBuyValueLimit = userLimits2UserOrderBuyValueLimit();
        if (userLimits2UserOrderBuyValueLimit < 0) {
            builder.append(", userLimits2UserOrderBuyValueLimit=").append(userLimits2UserOrderBuyValueLimitRaw());
        }
        else {
            builder.append(", userLimits2UserOrderBuyValueLimit=").append(userLimits2UserOrderBuyValueLimit);
        }
        long userLimits2UserOrderSellValueLimit = userLimits2UserOrderSellValueLimit();
        if (userLimits2UserOrderSellValueLimit < 0) {
            builder.append(", userLimits2UserOrderSellValueLimit=").append(userLimits2UserOrderSellValueLimitRaw());
        }
        else {
            builder.append(", userLimits2UserOrderSellValueLimit=").append(userLimits2UserOrderSellValueLimit);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
