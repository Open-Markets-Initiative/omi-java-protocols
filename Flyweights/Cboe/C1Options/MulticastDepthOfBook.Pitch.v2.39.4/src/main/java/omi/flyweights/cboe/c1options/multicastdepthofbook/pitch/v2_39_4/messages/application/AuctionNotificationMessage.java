package omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.messages.application;

import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.enums.AuctionType;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.enums.CustomerIndicator;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.enums.SideIndicator;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Codec;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Flyweight;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.Message;
import omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_39_4.types.TextView;

/**
 * Represents the AuctionNotificationMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Auction Notification messages are used to disseminate order details of an auction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 10;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 18;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 19;

    /**
     * Where {@link #longPrice()} starts, from the message's start.
     */
    public static final int LONG_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #longPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LONG_PRICE_DECIMALS = 4;

    /**
     * Where {@link #contracts()} starts, from the message's start.
     */
    public static final int CONTRACTS_OFFSET = 28;

    /**
     * Where {@link #customerIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_INDICATOR_OFFSET = 32;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 33;

    /**
     * Where {@link #auctionEndOffset()} starts, from the message's start.
     */
    public static final int AUCTION_END_OFFSET_OFFSET = 37;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView participantIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionNotificationMessage() {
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
     * Nanosecond offset from last unit timestamp
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Day specific identifier assigned to this auction.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Auction type value
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Auction type value
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * B = Buy Order S = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * B = Buy Order S = Sell Order
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The limit order price
     *
     * @return the raw integer, the value times ten to the power of LONG_PRICE_DECIMALS
     */
    public long longPrice() {
        return Codec.getLongLE(buffer, offset + LONG_PRICE_OFFSET);
    }

    /**
     * Number of contracts available in the auction.
     *
     * @return the value
     */
    public long contracts() {
        return Codec.getIntLE(buffer, offset + CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * BZX/EDGX Options Only (space filled on C2 Options and all equities markets). N = Non-Customer C = Customer
     *
     * @return the value, or null when the protocol declares none for {@link #customerIndicatorRaw()}
     */
    public CustomerIndicator customerIndicator() {
        return CustomerIndicator.get(customerIndicatorRaw());
    }

    /**
     * BZX/EDGX Options Only (space filled on C2 Options and all equities markets). N = Non-Customer C = Customer
     *
     * @return the value as it was sent
     */
    public char customerIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Optionally specified. If specified, MPID (equities) or Executing Broker (options) of firm attributed to this quote. Alternatively “RTAL” for retail specified orders (equities). Space filled otherwise.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Optionally specified. If specified, MPID (equities) or Executing Broker (options) of firm attributed to this quote. Alternatively “RTAL” for retail specified orders (equities). Space filled otherwise.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Nanosecond offset from last timestamp
     *
     * @return the value
     */
    public long auctionEndOffset() {
        return Codec.getIntLE(buffer, offset + AUCTION_END_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        SideIndicator sideIndicator = sideIndicator();
        if (sideIndicator == null) {
            builder.append(", sideIndicator=").append(sideIndicatorRaw());
        }
        else {
            builder.append(", sideIndicator=").append(sideIndicator.name());
        }
        builder.append(", longPrice=").append(Long.toUnsignedString(longPrice()));
        builder.append(", contracts=").append(contracts());
        CustomerIndicator customerIndicator = customerIndicator();
        if (customerIndicator == null) {
            builder.append(", customerIndicator=").append(customerIndicatorRaw());
        }
        else {
            builder.append(", customerIndicator=").append(customerIndicator.name());
        }
        builder.append(", participantId=").append(participantId());
        builder.append(", auctionEndOffset=").append(auctionEndOffset());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
