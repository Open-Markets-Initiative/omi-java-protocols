package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.TextView;

/**
 * Represents the SpreadOrderLimitUpdateMessage message from the OrderEntry protocol.
 *
 * <p>
 * Carries the spread order quantity and value limits
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadOrderLimitUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Order Limit Update Message";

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
     * Where {@link #spdOrdQtyBuff()} starts, from the message's start.
     */
    public static final int SPD_ORD_QTY_BUFF_OFFSET = 10;

    /**
     * Where {@link #spdOrdValBuff()} starts, from the message's start.
     */
    public static final int SPD_ORD_VAL_BUFF_OFFSET = 18;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadOrderLimitUpdateMessage() {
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
     * Trading member Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id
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
     * Id of the user signing on, or of the user to reset
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Maximum order quantity the user may enter in a spread order
     *
     * @return the whole number the double carries, or -1 when {@link #spdOrdQtyBuffRaw()} is no whole number from 0 to 2^53
     */
    public long spdOrdQtyBuff() {
        double carried = spdOrdQtyBuffRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Maximum order quantity the user may enter in a spread order
     *
     * @return the double as it was sent
     */
    public double spdOrdQtyBuffRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + SPD_ORD_QTY_BUFF_OFFSET));
    }

    /**
     * Maximum order value the user may enter in a spread order
     *
     * @return the whole number the double carries, or -1 when {@link #spdOrdValBuffRaw()} is no whole number from 0 to 2^53
     */
    public long spdOrdValBuff() {
        double carried = spdOrdValBuffRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Maximum order value the user may enter in a spread order
     *
     * @return the double as it was sent
     */
    public double spdOrdValBuffRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + SPD_ORD_VAL_BUFF_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", userId=").append(userId());
        long spdOrdQtyBuff = spdOrdQtyBuff();
        if (spdOrdQtyBuff < 0) {
            builder.append(", spdOrdQtyBuff=").append(spdOrdQtyBuffRaw());
        }
        else {
            builder.append(", spdOrdQtyBuff=").append(spdOrdQtyBuff);
        }
        long spdOrdValBuff = spdOrdValBuff();
        if (spdOrdValBuff < 0) {
            builder.append(", spdOrdValBuff=").append(spdOrdValBuffRaw());
        }
        else {
            builder.append(", spdOrdValBuff=").append(spdOrdValBuff);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
