package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Message;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.TextView;

/**
 * Represents the BranchOrdValLimitUpdateInMessage message from the OrderEntry protocol.
 *
 * <p>
 * Branch Ord Val Limit Update In, carried in the BRANCH_ORD_VAL_LIMIT_UPDATE_REQ structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BranchOrdValLimitUpdateInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Branch Ord Val Limit Update In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 96;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 30;

    /**
     * Where {@link #branchLimits1BranchBuyValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_LIMITS_1_BRANCH_BUY_VALUE_LIMIT_OFFSET = 32;

    /**
     * The decimal places of {@link #branchLimits1BranchBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_LIMITS_1_BRANCH_BUY_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #branchLimits1BranchSellValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_LIMITS_1_BRANCH_SELL_VALUE_LIMIT_OFFSET = 40;

    /**
     * The decimal places of {@link #branchLimits1BranchSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_LIMITS_1_BRANCH_SELL_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #branchLimits2BranchBuyValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_LIMITS_2_BRANCH_BUY_VALUE_LIMIT_OFFSET = 64;

    /**
     * The decimal places of {@link #branchLimits2BranchBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_LIMITS_2_BRANCH_BUY_VALUE_LIMIT_DECIMALS = 12;

    /**
     * Where {@link #branchLimits2BranchSellValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_LIMITS_2_BRANCH_SELL_VALUE_LIMIT_OFFSET = 72;

    /**
     * The decimal places of {@link #branchLimits2BranchSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_LIMITS_2_BRANCH_SELL_VALUE_LIMIT_DECIMALS = 12;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BranchOrdValLimitUpdateInMessage() {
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
     * This field should contain branch buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_LIMITS_1_BRANCH_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchLimits1BranchBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchLimits1BranchBuyValueLimit() {
        double carried = branchLimits1BranchBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain branch buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double branchLimits1BranchBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_LIMITS_1_BRANCH_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain branch sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_LIMITS_1_BRANCH_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchLimits1BranchSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchLimits1BranchSellValueLimit() {
        double carried = branchLimits1BranchSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain branch sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double branchLimits1BranchSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_LIMITS_1_BRANCH_SELL_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain branch buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_LIMITS_2_BRANCH_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchLimits2BranchBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchLimits2BranchBuyValueLimit() {
        double carried = branchLimits2BranchBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain branch buy limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double branchLimits2BranchBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_LIMITS_2_BRANCH_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * This field should contain branch sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_LIMITS_2_BRANCH_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchLimits2BranchSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchLimits2BranchSellValueLimit() {
        double carried = branchLimits2BranchSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain branch sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double branchLimits2BranchSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_LIMITS_2_BRANCH_SELL_VALUE_LIMIT_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", branchId=").append(branchId());
        long branchLimits1BranchBuyValueLimit = branchLimits1BranchBuyValueLimit();
        if (branchLimits1BranchBuyValueLimit < 0) {
            builder.append(", branchLimits1BranchBuyValueLimit=").append(branchLimits1BranchBuyValueLimitRaw());
        }
        else {
            builder.append(", branchLimits1BranchBuyValueLimit=").append(branchLimits1BranchBuyValueLimit);
        }
        long branchLimits1BranchSellValueLimit = branchLimits1BranchSellValueLimit();
        if (branchLimits1BranchSellValueLimit < 0) {
            builder.append(", branchLimits1BranchSellValueLimit=").append(branchLimits1BranchSellValueLimitRaw());
        }
        else {
            builder.append(", branchLimits1BranchSellValueLimit=").append(branchLimits1BranchSellValueLimit);
        }
        long branchLimits2BranchBuyValueLimit = branchLimits2BranchBuyValueLimit();
        if (branchLimits2BranchBuyValueLimit < 0) {
            builder.append(", branchLimits2BranchBuyValueLimit=").append(branchLimits2BranchBuyValueLimitRaw());
        }
        else {
            builder.append(", branchLimits2BranchBuyValueLimit=").append(branchLimits2BranchBuyValueLimit);
        }
        long branchLimits2BranchSellValueLimit = branchLimits2BranchSellValueLimit();
        if (branchLimits2BranchSellValueLimit < 0) {
            builder.append(", branchLimits2BranchSellValueLimit=").append(branchLimits2BranchSellValueLimitRaw());
        }
        else {
            builder.append(", branchLimits2BranchSellValueLimit=").append(branchLimits2BranchSellValueLimit);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
