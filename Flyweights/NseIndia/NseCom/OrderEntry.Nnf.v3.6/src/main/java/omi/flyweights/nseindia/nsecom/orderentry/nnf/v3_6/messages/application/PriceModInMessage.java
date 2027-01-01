package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.TextView;

/**
 * Represents the PriceModInMessage message from the OrderEntry protocol.
 *
 * <p>
 * 2013 PRICE_MOD 106 I, carried in the PRICE_MOD structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceModInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Mod In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #tokenNo()} starts, from the message's start.
     */
    public static final int TOKEN_NO_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 4;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 8;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 22;

    /**
     * Where {@link #lastModified()} starts, from the message's start.
     */
    public static final int LAST_MODIFIED_OFFSET = 26;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 30;

    /**
     * Where {@link #lastActivityReference()} starts, from the message's start.
     */
    public static final int LAST_ACTIVITY_REFERENCE_OFFSET = 34;

    private final TextView referenceView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceModInMessage() {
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
     * This is the Token Number of the contract for which this order was originally placed
     *
     * @return the value
     */
    public int tokenNo() {
        return Codec.getIntBE(buffer, offset + TOKEN_NO_OFFSET);
    }

    /**
     * This field should contain the trader ID
     *
     * @return the value
     */
    public int traderId() {
        return Codec.getIntBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * This field must be sent as blank for the order entry request
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field must be sent as blank for the order entry request
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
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
     * This field should contain the price at which the order is placed
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * This field should contain the order quantity
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Value of the Last modified time stamp as received on last transaction response
     *
     * @return the value
     */
    public int lastModified() {
        return Codec.getIntBE(buffer, offset + LAST_MODIFIED_OFFSET);
    }

    /**
     * The front-end may use this field at their discretion
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reference() {
        return referenceView.wrap(buffer, offset + REFERENCE_OFFSET);
    }

    /**
     * The front-end may use this field at their discretion
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceRaw() {
        return (Codec.getIntBE(buffer, offset + REFERENCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * In case of order entry response, this field will contain a unique value
     *
     * @return the value
     */
    public long lastActivityReference() {
        return Codec.getLongBE(buffer, offset + LAST_ACTIVITY_REFERENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tokenNo=").append(tokenNo());
        builder.append(", traderId=").append(traderId());
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append(", orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append(", orderNumber=").append(orderNumber);
        }
        builder.append(", buySell=").append(buySell());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        builder.append(", lastModified=").append(lastModified());
        builder.append(", reference=").append(reference());
        builder.append(", lastActivityReference=").append(lastActivityReference());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
