package omi.flyweights.bmv.bmvmarketdata.product24.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product24.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product24.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product24.intra.v1_1.types.Message;

/**
 * Represents the ProbableAllocationPriceMessage message from the Product24 protocol.
 *
 * <p>
 * Sent during any auction type (Opening, Continuous, Volatility and Intraday) and only on instruments where there is already a virtual match or pre-allocation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ProbableAllocationPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Probable Allocation Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #probableAllocationPrice()} starts, from the message's start.
     */
    public static final int PROBABLE_ALLOCATION_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #probableAllocationPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PROBABLE_ALLOCATION_PRICE_DECIMALS = 8;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ProbableAllocationPriceMessage() {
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
     * Probable allocation price
     *
     * @return the raw integer, the value times ten to the power of PROBABLE_ALLOCATION_PRICE_DECIMALS
     */
    public long probableAllocationPrice() {
        return Codec.getLongBE(buffer, offset + PROBABLE_ALLOCATION_PRICE_OFFSET);
    }

    /**
     * Traded stocks
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", probableAllocationPrice=").append(probableAllocationPrice());
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
