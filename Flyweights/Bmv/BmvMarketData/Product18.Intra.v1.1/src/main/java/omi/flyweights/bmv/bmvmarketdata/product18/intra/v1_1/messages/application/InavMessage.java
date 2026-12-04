package omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Message;

/**
 * Represents the InavMessage message from the Product18 protocol.
 *
 * <p>
 * TRACS dissemination during continuous market trading hours.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InavMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Inav Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #tracNumber()} starts, from the message's start.
     */
    public static final int TRAC_NUMBER_OFFSET = 0;

    /**
     * Where {@link #theoreticalCurrentPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_CURRENT_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #theoreticalCurrentPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_CURRENT_PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InavMessage() {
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
     * Unique code during TRACs life
     *
     * @return the value
     */
    public int tracNumber() {
        return Codec.getIntBE(buffer, offset + TRAC_NUMBER_OFFSET);
    }

    /**
     * Tracs' last theoretical price
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_CURRENT_PRICE_DECIMALS
     */
    public long theoreticalCurrentPrice() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_CURRENT_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tracNumber=").append(tracNumber());
        builder.append(", theoreticalCurrentPrice=").append(theoreticalCurrentPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
