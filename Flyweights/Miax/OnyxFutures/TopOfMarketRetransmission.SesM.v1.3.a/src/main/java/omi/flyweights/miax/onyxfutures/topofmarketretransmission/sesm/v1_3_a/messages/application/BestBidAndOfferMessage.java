package omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.messages.application;

import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.topofmarketretransmission.sesm.v1_3_a.types.Message;

/**
 * Represents the BestBidAndOfferMessage message from the TopOfMarketRetransmission protocol.
 *
 * <p>
 * Top of Market (Best Bid and Offer) Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidAndOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid And Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #mbbPrice()} starts, from the message's start.
     */
    public static final int MBB_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #mbbPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MBB_PRICE_DECIMALS = 9;

    /**
     * Where {@link #mbbSize()} starts, from the message's start.
     */
    public static final int MBB_SIZE_OFFSET = 20;

    /**
     * Where {@link #mboPrice()} starts, from the message's start.
     */
    public static final int MBO_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #mboPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MBO_PRICE_DECIMALS = 9;

    /**
     * Where {@link #mboSize()} starts, from the message's start.
     */
    public static final int MBO_SIZE_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidAndOfferMessage() {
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
     * Unique numeric ID assigned by MIAX Futures Onyx for a Simple instrument and is permanent for the life of a Simple instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Will be provided for updates as a result of any changes to the prices or sizes of the MBBO for a Simple Instrument or a Complex Instrument
     *
     * @return the raw integer, the value times ten to the power of MBB_PRICE_DECIMALS
     */
    public long mbbPrice() {
        return Codec.getLongLE(buffer, offset + MBB_PRICE_OFFSET);
    }

    /**
     * Aggregate size in contracts at the displayed of f er price
     *
     * @return the value
     */
    public long mbbSize() {
        return Codec.getIntLE(buffer, offset + MBB_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Will be provided for updates as a result of any changes to the prices or sizes of the MBBO for a Simple Instrument or a Complex Instrument
     *
     * @return the raw integer, the value times ten to the power of MBO_PRICE_DECIMALS
     */
    public long mboPrice() {
        return Codec.getLongLE(buffer, offset + MBO_PRICE_OFFSET);
    }

    /**
     * Aggregate size in contracts at the displayed of f er price
     *
     * @return the value
     */
    public long mboSize() {
        return Codec.getIntLE(buffer, offset + MBO_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", mbbPrice=").append(mbbPrice());
        builder.append(", mbbSize=").append(mbbSize());
        builder.append(", mboPrice=").append(mboPrice());
        builder.append(", mboSize=").append(mboSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
