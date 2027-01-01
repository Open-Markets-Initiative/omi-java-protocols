package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Codec;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Flyweight;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Message;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.TextView;

/**
 * Represents the BranchOrderValueLimitUpdateOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as BRANCH_ORDER_LIMIT_UPDATE_OUT
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BranchOrderValueLimitUpdateOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Branch Order Value Limit Update Out Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #branch()} starts, from the message's start.
     */
    public static final int BRANCH_OFFSET = 30;

    /**
     * Where {@link #branchBuyValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_BUY_VALUE_LIMIT_OFFSET = 32;

    /**
     * The decimal places of {@link #branchBuyValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_BUY_VALUE_LIMIT_DECIMALS = 7;

    /**
     * Where {@link #branchSellValueLimit()} starts, from the message's start.
     */
    public static final int BRANCH_SELL_VALUE_LIMIT_OFFSET = 48;

    /**
     * The decimal places of {@link #branchSellValueLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int BRANCH_SELL_VALUE_LIMIT_DECIMALS = 7;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BranchOrderValueLimitUpdateOutMessage() {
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
     * Buy value limit set for the branch
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_BUY_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchBuyValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchBuyValueLimit() {
        double carried = branchBuyValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Buy value limit set for the branch
     *
     * @return the double as it was sent
     */
    public double branchBuyValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_BUY_VALUE_LIMIT_OFFSET));
    }

    /**
     * Sell value limit set for the branch
     *
     * @return the raw integer the double carries, the value times ten to the power of BRANCH_SELL_VALUE_LIMIT_DECIMALS, or -1 when {@link #branchSellValueLimitRaw()} is no whole number from 0 to 2^53
     */
    public long branchSellValueLimit() {
        double carried = branchSellValueLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Sell value limit set for the branch
     *
     * @return the double as it was sent
     */
    public double branchSellValueLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BRANCH_SELL_VALUE_LIMIT_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", branch=").append(branch());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
