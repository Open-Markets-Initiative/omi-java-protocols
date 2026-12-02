package omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.messages.application;

import omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.onyxfutures.depthofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the AnticipatedOpeningPriceMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * used to publish Anticipated Opening Price Messages for each Simple Instrument and Complex Instrument before the start of trading
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AnticipatedOpeningPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Anticipated Opening Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #anticipatedOpeningPrice()} starts, from the message's start.
     */
    public static final int ANTICIPATED_OPENING_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #anticipatedOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ANTICIPATED_OPENING_PRICE_DECIMALS = 9;

    /**
     * Where {@link #openingMatchQuantity()} starts, from the message's start.
     */
    public static final int OPENING_MATCH_QUANTITY_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AnticipatedOpeningPriceMessage() {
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
     * Matching Engine time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique ID assigned by MIAX Futures Onyx for
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Anticipated Opening Price
     *
     * @return the raw integer, the value times ten to the power of ANTICIPATED_OPENING_PRICE_DECIMALS
     */
    public long anticipatedOpeningPrice() {
        return Codec.getLongLE(buffer, offset + ANTICIPATED_OPENING_PRICE_OFFSET);
    }

    /**
     * Opening Matched Quantity
     *
     * @return the value
     */
    public long openingMatchQuantity() {
        return Codec.getIntLE(buffer, offset + OPENING_MATCH_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", anticipatedOpeningPrice=").append(anticipatedOpeningPrice());
        builder.append(", openingMatchQuantity=").append(openingMatchQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
