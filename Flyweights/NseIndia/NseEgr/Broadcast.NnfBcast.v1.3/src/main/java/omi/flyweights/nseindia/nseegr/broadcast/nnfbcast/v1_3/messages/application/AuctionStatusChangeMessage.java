package omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Message;
import omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.TextView;

/**
 * Represents the AuctionStatusChangeMessage message from the Broadcast protocol.
 *
 * <p>
 * Sent when the status of an auction changes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionStatusChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Status Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 262;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 10;

    /**
     * Where {@link #auctionNumber()} starts, from the message's start.
     */
    public static final int AUCTION_NUMBER_OFFSET = 12;

    /**
     * Where {@link #auctionStatusChar()} starts, from the message's start.
     */
    public static final int AUCTION_STATUS_CHAR_OFFSET = 14;

    /**
     * Where {@link #actionCode()} starts, from the message's start.
     */
    public static final int ACTION_CODE_OFFSET = 15;

    /**
     * Where {@link #broadcastDestination()} starts, from the message's start.
     */
    public static final int BROADCAST_DESTINATION_OFFSET = 18;

    /**
     * Where {@link #broadcastMessageLength()} starts, from the message's start.
     */
    public static final int BROADCAST_MESSAGE_LENGTH_OFFSET = 20;

    /**
     * Where {@link #broadcastMessage()} starts, from the message's start.
     */
    public static final int BROADCAST_MESSAGE_OFFSET = 22;

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    private final TextView actionCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView broadcastMessageView = new TextView(240, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionStatusChangeMessage() {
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
     * Symbol of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of the security.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Auction number.
     *
     * @return the value
     */
    public short auctionNumber() {
        return Codec.getShortBE(buffer, offset + AUCTION_NUMBER_OFFSET);
    }

    /**
     * Status of the auction.
     *
     * @return the character
     */
    public char auctionStatusChar() {
        return (char) (buffer.getByte(offset + AUCTION_STATUS_CHAR_OFFSET) & 0xFF);
    }

    /**
     * Contains the action code to indicate the action taken.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView actionCode() {
        return actionCodeView.wrap(buffer, offset + ACTION_CODE_OFFSET);
    }

    /**
     * Contains the action code to indicate the action taken.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long actionCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ACTION_CODE_OFFSET);
    }

    /**
     * Destination the broadcast is intended for
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short broadcastDestination() {
        return Codec.getShortBE(buffer, offset + BROADCAST_DESTINATION_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 14 of {@link #broadcastDestination()}
     */
    public int broadcastDestinationReserved() {
        return (int) (broadcastDestination() & 0x7FFFL);
    }

    /**
     * Destined for the trader workstation
     *
     * @return bit 15 of {@link #broadcastDestination()}
     */
    public boolean broadcastDestinationTraderWs() {
        return ((broadcastDestination() >>> 15) & 1L) != 0L;
    }

    /**
     * Length of the broadcast message.
     *
     * @return the value
     */
    public short broadcastMessageLength() {
        return Codec.getShortBE(buffer, offset + BROADCAST_MESSAGE_LENGTH_OFFSET);
    }

    /**
     * Contents of the broadcast message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView broadcastMessage() {
        return broadcastMessageView.wrap(buffer, offset + BROADCAST_MESSAGE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", auctionNumber=").append(auctionNumber());
        builder.append(", auctionStatusChar=").append(auctionStatusChar());
        builder.append(", actionCode=").append(actionCode());
        builder.append(", broadcastDestination=").append(broadcastDestination());
        builder.append(", broadcastMessageLength=").append(broadcastMessageLength());
        builder.append(", broadcastMessage=").append(broadcastMessage());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
