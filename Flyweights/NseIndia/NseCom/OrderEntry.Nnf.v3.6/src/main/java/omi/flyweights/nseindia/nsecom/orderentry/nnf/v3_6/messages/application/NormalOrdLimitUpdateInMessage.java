package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.TextView;

/**
 * Represents the NormalOrdLimitUpdateInMessage message from the OrderEntry protocol.
 *
 * <p>
 * 5732 NORMAL_ORD_LIMIT_UPDAT 66 I E_REQ Confidential Commodity Derivatives Trading System - Protocol for Non-Neat Front End, carried in the NORMAL_ORD_LIMIT_UPDATE_REQ structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NormalOrdLimitUpdateInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Normal Ord Limit Update In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 6;

    /**
     * Where {@link #orderQtyLimit()} starts, from the message's start.
     */
    public static final int ORDER_QTY_LIMIT_OFFSET = 10;

    /**
     * Where {@link #orderValLimit()} starts, from the message's start.
     */
    public static final int ORDER_VAL_LIMIT_OFFSET = 18;

    /**
     * The decimal places of {@link #orderValLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_VAL_LIMIT_DECIMALS = 12;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NormalOrdLimitUpdateInMessage() {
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
     * UserID
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * This field should contain Order Quantity limit to be Set Valid values : 1 to 9999999999
     *
     * @return the whole number the double carries, or -1 when {@link #orderQtyLimitRaw()} is no whole number from 0 to 2^53
     */
    public long orderQtyLimit() {
        double carried = orderQtyLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain Order Quantity limit to be Set Valid values : 1 to 9999999999
     *
     * @return the double as it was sent
     */
    public double orderQtyLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_QTY_LIMIT_OFFSET));
    }

    /**
     * This field should contain Order Value Limit to be Set (in lakhs) Valid values: 0 to 9999999.99 This should be multiplied by (100000*100) before sending to the trading system
     *
     * @return the raw integer the double carries, the value times ten to the power of ORDER_VAL_LIMIT_DECIMALS, or -1 when {@link #orderValLimitRaw()} is no whole number from 0 to 2^53
     */
    public long orderValLimit() {
        double carried = orderValLimitRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should contain Order Value Limit to be Set (in lakhs) Valid values: 0 to 9999999.99 This should be multiplied by (100000*100) before sending to the trading system
     *
     * @return the double as it was sent
     */
    public double orderValLimitRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_VAL_LIMIT_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", userId=").append(userId());
        long orderQtyLimit = orderQtyLimit();
        if (orderQtyLimit < 0) {
            builder.append(", orderQtyLimit=").append(orderQtyLimitRaw());
        }
        else {
            builder.append(", orderQtyLimit=").append(orderQtyLimit);
        }
        long orderValLimit = orderValLimit();
        if (orderValLimit < 0) {
            builder.append(", orderValLimit=").append(orderValLimitRaw());
        }
        else {
            builder.append(", orderValLimit=").append(orderValLimit);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
