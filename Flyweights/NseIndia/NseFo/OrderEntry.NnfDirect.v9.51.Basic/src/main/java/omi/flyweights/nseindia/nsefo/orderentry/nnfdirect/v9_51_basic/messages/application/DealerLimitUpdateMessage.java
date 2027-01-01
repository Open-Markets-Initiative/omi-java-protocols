package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.TextView;

/**
 * Represents the DealerLimitUpdateMessage message from the OrderEntry protocol.
 *
 * <p>
 * Carries the dealer order quantity and value limits
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DealerLimitUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dealer Limit Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 5;

    /**
     * Where {@link #ordQtyBuff()} starts, from the message's start.
     */
    public static final int ORD_QTY_BUFF_OFFSET = 9;

    /**
     * Where {@link #ordValBuff()} starts, from the message's start.
     */
    public static final int ORD_VAL_BUFF_OFFSET = 17;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DealerLimitUpdateMessage() {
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
     * Id of the user signing on
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Maximum order quantity the user may enter
     *
     * @return the whole number the double carries, or -1 when {@link #ordQtyBuffRaw()} is no whole number from 0 to 2^53
     */
    public long ordQtyBuff() {
        double carried = ordQtyBuffRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Maximum order quantity the user may enter
     *
     * @return the double as it was sent
     */
    public double ordQtyBuffRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORD_QTY_BUFF_OFFSET));
    }

    /**
     * Maximum order value the user may enter
     *
     * @return the whole number the double carries, or -1 when {@link #ordValBuffRaw()} is no whole number from 0 to 2^53
     */
    public long ordValBuff() {
        double carried = ordValBuffRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Maximum order value the user may enter
     *
     * @return the double as it was sent
     */
    public double ordValBuffRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORD_VAL_BUFF_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", userId=").append(userId());
        long ordQtyBuff = ordQtyBuff();
        if (ordQtyBuff < 0) {
            builder.append(", ordQtyBuff=").append(ordQtyBuffRaw());
        }
        else {
            builder.append(", ordQtyBuff=").append(ordQtyBuff);
        }
        long ordValBuff = ordValBuff();
        if (ordValBuff < 0) {
            builder.append(", ordValBuff=").append(ordValBuffRaw());
        }
        else {
            builder.append(", ordValBuff=").append(ordValBuff);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
