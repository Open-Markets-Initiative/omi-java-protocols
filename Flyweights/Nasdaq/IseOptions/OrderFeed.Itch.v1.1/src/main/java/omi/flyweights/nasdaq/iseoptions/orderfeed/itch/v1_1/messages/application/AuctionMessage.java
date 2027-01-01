package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application;

import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.AuctionEvent;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.ExecFlag;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.OrderCapacity;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.OrderType;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.Side;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.groups.AuctionResponseEntry;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.groups.AuctionResponseList;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Codec;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Message;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.TextView;

/**
 * Represents the AuctionMessage message from the OrderFeed protocol.
 *
 * <p>
 * This message is used to announce auctions. The start of auction is announced, followed by possible updates on the auction, and announcing the end of the auction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Message";

    /**
     * The least length of the message in bytes, with no Auction Response entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 46;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 6;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 10;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 14;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 15;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 20;

    /**
     * Where {@link #execFlag()} starts, from the message's start.
     */
    public static final int EXEC_FLAG_OFFSET = 24;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 25;

    /**
     * Where {@link #ownerId()} starts, from the message's start.
     */
    public static final int OWNER_ID_OFFSET = 26;

    /**
     * Where {@link #giveup()} starts, from the message's start.
     */
    public static final int GIVEUP_OFFSET = 32;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 38;

    /**
     * Where {@link #auctionEvent()} starts, from the message's start.
     */
    public static final int AUCTION_EVENT_OFFSET = 44;

    /**
     * Where {@link #numberOfResponses()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RESPONSES_OFFSET = 45;

    /**
     * Where {@link #auctionResponse()} starts, from the message's start.
     */
    public static final int AUCTION_RESPONSE_OFFSET = 46;

    private final TextView ownerIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView giveupView = new TextView(6, (byte) ' ', false, true);

    private final TextView cmtaView = new TextView(6, (byte) ' ', false, true);

    private final AuctionResponseList auctionResponseList = new AuctionResponseList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Auction Response entries as {@link #numberOfResponses()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = AUCTION_RESPONSE_OFFSET + (long) numberOfResponses() * AuctionResponseEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time, expressed as the number of nanoseconds after midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Option ID for this option, assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Integer which uniquely identifies the auction.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ‘M’ = Market ‘L’ = Limit
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * ‘M’ = Market ‘L’ = Limit
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side value
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side value
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Price of the order in fixed point format with 6 whole number places followed by 4 decimal digits. For market orders, the price is zero. Hidden prices are set to zero.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Size of the order (zero if hidden)
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntBE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exec Flag value
     *
     * @return the value, or null when the protocol declares none for {@link #execFlagRaw()}
     */
    public ExecFlag execFlag() {
        return ExecFlag.get(execFlagRaw());
    }

    /**
     * Exec Flag value
     *
     * @return the value as it was sent
     */
    public char execFlagRaw() {
        return (char) (buffer.getByte(offset + EXEC_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Order capacity value
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Order capacity value
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ownerId() {
        return ownerIdView.wrap(buffer, offset + OWNER_ID_OFFSET);
    }

    /**
     * Spaces when not set
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ownerIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OWNER_ID_OFFSET);
    }

    /**
     * Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveup() {
        return giveupView.wrap(buffer, offset + GIVEUP_OFFSET);
    }

    /**
     * Spaces when not set
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveupRaw() {
        return Codec.getUnsigned6BE(buffer, offset + GIVEUP_OFFSET);
    }

    /**
     * Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cmta() {
        return cmtaView.wrap(buffer, offset + CMTA_OFFSET);
    }

    /**
     * Spaces when not set
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cmtaRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CMTA_OFFSET);
    }

    /**
     * ‘S’ = Start ‘U’ = Auction Update ‘E’ = End of Auction
     *
     * @return the value, or null when the protocol declares none for {@link #auctionEventRaw()}
     */
    public AuctionEvent auctionEvent() {
        return AuctionEvent.get(auctionEventRaw());
    }

    /**
     * ‘S’ = Start ‘U’ = Auction Update ‘E’ = End of Auction
     *
     * @return the value as it was sent
     */
    public char auctionEventRaw() {
        return (char) (buffer.getByte(offset + AUCTION_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Number of auction Responses. Next two fields repeat that number of times. Allowable values for this field are 0 or 1.
     *
     * @return the value
     */
    public short numberOfResponses() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RESPONSES_OFFSET) & 0xFF);
    }

    /**
     * Auction Response Information
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfResponses()} counts
     */
    public AuctionResponseList auctionResponse() {
        return auctionResponseList.wrap(buffer, offset + AUCTION_RESPONSE_OFFSET, (int) numberOfResponses());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", optionId=").append(optionId());
        builder.append(", auctionId=").append(auctionId());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        ExecFlag execFlag = execFlag();
        if (execFlag == null) {
            builder.append(", execFlag=").append(execFlagRaw());
        }
        else {
            builder.append(", execFlag=").append(execFlag.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        builder.append(", ownerId=").append(ownerId());
        builder.append(", giveup=").append(giveup());
        builder.append(", cmta=").append(cmta());
        AuctionEvent auctionEvent = auctionEvent();
        if (auctionEvent == null) {
            builder.append(", auctionEvent=").append(auctionEventRaw());
        }
        else {
            builder.append(", auctionEvent=").append(auctionEvent.name());
        }
        builder.append(", numberOfResponses=").append(numberOfResponses());
        builder.append(", auctionResponse=[");
        AuctionResponseList entries = auctionResponse();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
