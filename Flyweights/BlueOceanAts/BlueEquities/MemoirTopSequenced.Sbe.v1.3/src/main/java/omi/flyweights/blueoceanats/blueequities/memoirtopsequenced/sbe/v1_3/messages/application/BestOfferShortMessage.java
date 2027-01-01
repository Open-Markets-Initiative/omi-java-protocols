package omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirtopsequenced.sbe.v1_3.types.Message;

/**
 * Represents the BestOfferShortMessage message from the MemoirTopSequenced protocol.
 *
 * <p>
 * Only the offer side of a security has changed, in the short form sent when the price is at most 327.67 and the size is under 65535
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestOfferShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Offer Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #offerSizeShort()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #offerPriceShort()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_SHORT_OFFSET = 12;

    /**
     * The decimal places of {@link #offerPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_SHORT_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestOfferShortMessage() {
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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * An instrument code uniquely identifying the security from the Instrument Directory
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The best offer size, in the short form carried by Best Offer Short
     *
     * @return the value
     */
    public int offerSizeShort() {
        return Codec.getShortBE(buffer, offset + OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The best offer price, a signed mantissa scaled by a constant exponent of -2
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_SHORT_DECIMALS
     */
    public short offerPriceShort() {
        return Codec.getShortBE(buffer, offset + OFFER_PRICE_SHORT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", offerSizeShort=").append(offerSizeShort());
        builder.append(", offerPriceShort=").append(offerPriceShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
