package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.BuySell;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Represents the MbaInquiryResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Market by aggregate details for a user defined quantity, total value or weighted average price
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MbaInquiryResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mba Inquiry Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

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
     * Where {@link #impactCost()} starts, from the message's start.
     */
    public static final int IMPACT_COST_OFFSET = 24;

    /**
     * Where {@link #orderPrice()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MbaInquiryResponseMessage() {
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
     * Token number of the contract
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Book inquired on, currently only the regular lot book
     *
     * @return the value
     */
    public short book() {
        return Codec.getShortBE(buffer, offset + BOOK_OFFSET);
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Whether the order is a buy or a sell
     *
     * @return the value as it was sent
     */
    public short buySellRaw() {
        return Codec.getShortBE(buffer, offset + BUY_SELL_OFFSET);
    }

    /**
     * Cumulative quantity inquired on
     *
     * @return the value
     */
    public int cumulativeQuantity() {
        return Codec.getIntBE(buffer, offset + CUMULATIVE_QUANTITY_OFFSET);
    }

    /**
     * Total value inquired on, in cents
     *
     * @return the whole number the double carries, or -1 when {@link #totalValueRaw()} is no whole number from 0 to 2^53
     */
    public long totalValue() {
        double carried = totalValueRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Total value inquired on, in cents
     *
     * @return the double as it was sent
     */
    public double totalValueRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + TOTAL_VALUE_OFFSET));
    }

    /**
     * Weighted average price inquired on
     *
     * @return the value
     */
    public int wap() {
        return Codec.getIntBE(buffer, offset + WAP_OFFSET);
    }

    /**
     * Percentage markup over the ideal price of buying or selling the quantity
     *
     * @return the value
     */
    public int impactCost() {
        return Codec.getIntBE(buffer, offset + IMPACT_COST_OFFSET);
    }

    /**
     * Price at which an order should be placed for the quantity, value or price
     *
     * @return the value
     */
    public int orderPrice() {
        return Codec.getIntBE(buffer, offset + ORDER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", book=").append(book());
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", cumulativeQuantity=").append(cumulativeQuantity());
        long totalValue = totalValue();
        if (totalValue < 0) {
            builder.append(", totalValue=").append(totalValueRaw());
        }
        else {
            builder.append(", totalValue=").append(totalValue);
        }
        builder.append(", wap=").append(wap());
        builder.append(", impactCost=").append(impactCost());
        builder.append(", orderPrice=").append(orderPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
