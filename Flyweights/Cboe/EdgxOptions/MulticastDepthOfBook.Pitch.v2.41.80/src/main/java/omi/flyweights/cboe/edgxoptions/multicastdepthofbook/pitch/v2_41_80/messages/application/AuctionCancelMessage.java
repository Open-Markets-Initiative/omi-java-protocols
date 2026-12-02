package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_80.types.Message;

/**
 * Represents the AuctionCancelMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * C1 and EDGX Options Only. Auction Cancel messages are used to disseminate the cancelation of an earlier Auction Notification message as a result of a user cancelation of the original order, a user modification request to change the price or increase the original order quantity, a fading of the NBBO or to cancel any remaining order quantity from the original Auction Notification messages following the auction termination. A user request to modify the order price or to increase the original order quantity will result in a cancelation of the auction followed by a new Auction Notification message. Auction Cancel messages will not be issued for order quantity decrements.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionCancelMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day specific identifier assigned to this auction.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
