package omi.flyweights.bmv.bmvmarketdata.product28.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product28.intra.v1_1.enums.Sending;
import omi.flyweights.bmv.bmvmarketdata.product28.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product28.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product28.intra.v1_1.types.Message;

/**
 * Represents the ClosingPriceOriginMessage message from the Product28 protocol.
 *
 * <p>
 * Closing price origin
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClosingPriceOriginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Closing Price Origin Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #originPrice()} starts, from the message's start.
     */
    public static final int ORIGIN_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #originPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #sending()} starts, from the message's start.
     */
    public static final int SENDING_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClosingPriceOriginMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Origin price
     *
     * @return the raw integer, the value times ten to the power of ORIGIN_PRICE_DECIMALS
     */
    public long originPrice() {
        return Codec.getLongBE(buffer, offset + ORIGIN_PRICE_OFFSET);
    }

    /**
     * A: Preopening C: After closing
     *
     * @return the value, or null when the protocol declares none for {@link #sendingRaw()}
     */
    public Sending sending() {
        return Sending.get(sendingRaw());
    }

    /**
     * A: Preopening C: After closing
     *
     * @return the value as it was sent
     */
    public char sendingRaw() {
        return (char) (buffer.getByte(offset + SENDING_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", originPrice=").append(originPrice());
        Sending sending = sending();
        if (sending == null) {
            builder.append(", sending=").append(sendingRaw());
        }
        else {
            builder.append(", sending=").append(sending.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
