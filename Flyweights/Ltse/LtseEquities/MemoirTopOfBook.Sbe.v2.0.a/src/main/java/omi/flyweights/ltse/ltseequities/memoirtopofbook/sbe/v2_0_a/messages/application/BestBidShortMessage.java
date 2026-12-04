package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Message;

/**
 * Represents the BestBidShortMessage message from the MemoirTopOfBook protocol.
 *
 * <p>
 * BestBidShortMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidShortMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Short Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 12;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidFlags()} starts, from the message's start.
     */
    public static final int BID_FLAGS_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidShortMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * BidSize
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * BidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public short bidPriceShort() {
        return Codec.getShortBE(buffer, offset + BID_PRICE_SHORT_OFFSET);
    }

    /**
     * BidFlagsType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bidFlags() {
        return buffer.getByte(offset + BID_FLAGS_OFFSET);
    }

    /**
     * RetailPresentOnBid
     *
     * @return bit 0 of {@link #bidFlags()}
     */
    public boolean bidFlagsRetailPresentOnBid() {
        return (bidFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #bidFlags()}
     */
    public int bidFlagsReserved2To() {
        return (int) ((bidFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidFlags=").append(bidFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
