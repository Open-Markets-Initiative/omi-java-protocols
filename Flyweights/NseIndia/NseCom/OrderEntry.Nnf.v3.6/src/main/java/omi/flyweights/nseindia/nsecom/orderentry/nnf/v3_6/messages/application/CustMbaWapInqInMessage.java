package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;

/**
 * Represents the CustMbaWapInqInMessage message from the OrderEntry protocol.
 *
 * <p>
 * Requests the market by aggregate details for a user defined weighted average price
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CustMbaWapInqInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cust Mba Wap Inq In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #book()} starts, from the message's start.
     */
    public static final int BOOK_OFFSET = 4;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 6;

    /**
     * Where {@link #cumulativeQuantity()} starts, from the message's start.
     */
    public static final int CUMULATIVE_QUANTITY_OFFSET = 8;

    /**
     * Where {@link #totalValue()} starts, from the message's start.
     */
    public static final int TOTAL_VALUE_OFFSET = 12;

    /**
     * Where {@link #wap()} starts, from the message's start.
     */
    public static final int WAP_OFFSET = 20;

    /**
     * The decimal places of {@link #wap()}: its raw integer is the value times ten to this power.
     */
    public static final int WAP_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CustMbaWapInqInMessage() {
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
     * This field contains the token number of the Asset
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Type of book for which MBA Inquiry is being done
     *
     * @return the value
     */
    public short book() {
        return Codec.getShortBE(buffer, offset + BOOK_OFFSET);
    }

    /**
     * This field should contain one of the following values to specify whether the order is a buy or sell order. ‘1’ denotes Buy order ‘2’ denotes Sell order Note: - Must follow same rules as mentioned in Order Modification section in this NNF do
     *
     * @return the value
     */
    public short buySell() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * Cumulative quantity
     *
     * @return the value
     */
    public int cumulativeQuantity() {
        return Codec.getIntBE(buffer, offset + CUMULATIVE_QUANTITY_OFFSET);
    }

    /**
     * Total value for the quantity
     *
     * @return the whole number the double carries, or -1 when {@link #totalValueRaw()} is no whole number from 0 to 2^53
     */
    public long totalValue() {
        double carried = totalValueRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Total value for the quantity
     *
     * @return the double as it was sent
     */
    public double totalValueRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + TOTAL_VALUE_OFFSET));
    }

    /**
     * Weighted average price calculated cumulative quantity or total value
     *
     * @return the raw integer, the value times ten to the power of WAP_DECIMALS
     */
    public int wap() {
        return Codec.getIntBE(buffer, offset + WAP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", book=").append(book());
        builder.append(", buySell=").append(buySell());
        builder.append(", cumulativeQuantity=").append(cumulativeQuantity());
        long totalValue = totalValue();
        if (totalValue < 0) {
            builder.append(", totalValue=").append(totalValueRaw());
        }
        else {
            builder.append(", totalValue=").append(totalValue);
        }
        builder.append(", wap=").append(wap());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
