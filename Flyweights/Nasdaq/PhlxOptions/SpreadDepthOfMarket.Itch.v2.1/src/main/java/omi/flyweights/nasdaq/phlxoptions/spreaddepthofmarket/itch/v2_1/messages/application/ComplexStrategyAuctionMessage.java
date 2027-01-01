package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.AuctionEvent;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.AuctionType;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.ExecFlag;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.OrderCapacity;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.OrderType;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.Scope;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.Side;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.groups.FlexDacLegInformationEntry;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.groups.FlexDacLegInformationList;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Message;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.TextView;

/**
 * Represents the ComplexStrategyAuctionMessage message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * This message is used to announce strategy auctions. The start of auction is announced, followed by possible updates on the auction, and announcing the end of the auction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexStrategyAuctionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Strategy Auction Message";

    /**
     * The least length of the message in bytes, with no Flex Dac Leg Information entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 68;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 10;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 14;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 18;

    /**
     * Where {@link #auctionDuration()} starts, from the message's start.
     */
    public static final int AUCTION_DURATION_OFFSET = 19;

    /**
     * Where {@link #auctionEvent()} starts, from the message's start.
     */
    public static final int AUCTION_EVENT_OFFSET = 23;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 24;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 25;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 26;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 30;

    /**
     * Where {@link #execFlag()} starts, from the message's start.
     */
    public static final int EXEC_FLAG_OFFSET = 34;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 35;

    /**
     * Where {@link #scope()} starts, from the message's start.
     */
    public static final int SCOPE_OFFSET = 36;

    /**
     * Where {@link #ownerId()} starts, from the message's start.
     */
    public static final int OWNER_ID_OFFSET = 37;

    /**
     * Where {@link #giveup()} starts, from the message's start.
     */
    public static final int GIVEUP_OFFSET = 43;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 49;

    /**
     * Where {@link #responsePrice()} starts, from the message's start.
     */
    public static final int RESPONSE_PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #responsePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RESPONSE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #responseSize()} starts, from the message's start.
     */
    public static final int RESPONSE_SIZE_OFFSET = 59;

    /**
     * Where {@link #numberOfFlexDacLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_FLEX_DAC_LEGS_OFFSET = 67;

    /**
     * Where {@link #flexDacLegInformation()} starts, from the message's start.
     */
    public static final int FLEX_DAC_LEG_INFORMATION_OFFSET = 68;

    private final TextView ownerIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView giveupView = new TextView(6, (byte) ' ', false, true);

    private final TextView cmtaView = new TextView(6, (byte) ' ', false, true);

    private final FlexDacLegInformationList flexDacLegInformationList = new FlexDacLegInformationList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexStrategyAuctionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Flex Dac Leg Information entries as {@link #numberOfFlexDacLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = FLEX_DAC_LEG_INFORMATION_OFFSET + (long) numberOfFlexDacLegs() * FlexDacLegInformationEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Option ID assigned daily. Valid for trading day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Uniquely identifies the Auction for the trading day.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of Auction
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of Auction
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * User defined for Auction Duration. In milliseconds between 3,000 and 300,000
     *
     * @return the value
     */
    public long auctionDuration() {
        return Codec.getIntBE(buffer, offset + AUCTION_DURATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Auction Event
     *
     * @return the value, or null when the protocol declares none for {@link #auctionEventRaw()}
     */
    public AuctionEvent auctionEvent() {
        return AuctionEvent.get(auctionEventRaw());
    }

    /**
     * Auction Event
     *
     * @return the value as it was sent
     */
    public char auctionEventRaw() {
        return (char) (buffer.getByte(offset + AUCTION_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Order Type
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Order Type
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The display price of the new order being added to the book.
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public int priceLong() {
        return Codec.getIntBE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Size
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntBE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exec Flag
     *
     * @return the value, or null when the protocol declares none for {@link #execFlagRaw()}
     */
    public ExecFlag execFlag() {
        return ExecFlag.get(execFlagRaw());
    }

    /**
     * Exec Flag
     *
     * @return the value as it was sent
     */
    public char execFlagRaw() {
        return (char) (buffer.getByte(offset + EXEC_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the order capacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Indicates the order capacity
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Scope
     *
     * @return the value, or null when the protocol declares none for {@link #scopeRaw()}
     */
    public Scope scope() {
        return Scope.get(scopeRaw());
    }

    /**
     * Scope
     *
     * @return the value as it was sent
     */
    public char scopeRaw() {
        return (char) (buffer.getByte(offset + SCOPE_OFFSET) & 0xFF);
    }

    /**
     * Attributable Order may provide Firm ID to disseminate with order; Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ownerId() {
        return ownerIdView.wrap(buffer, offset + OWNER_ID_OFFSET);
    }

    /**
     * Attributable Order may provide Firm ID to disseminate with order; Spaces when not set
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
     * Attributable Order may provide Give-up to disseminate with order; Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveup() {
        return giveupView.wrap(buffer, offset + GIVEUP_OFFSET);
    }

    /**
     * Attributable Order may provide Give-up to disseminate with order; Spaces when not set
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
     * Attributable Order may provide CMTA to disseminate with order; Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cmta() {
        return cmtaView.wrap(buffer, offset + CMTA_OFFSET);
    }

    /**
     * Attributable Order may provide CMTA to disseminate with order; Spaces when not set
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
     * Price of the aggregated auction responses in fixed point format with 6 whole number places followed by 4 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of RESPONSE_PRICE_DECIMALS
     */
    public int responsePrice() {
        return Codec.getIntBE(buffer, offset + RESPONSE_PRICE_OFFSET);
    }

    /**
     * Size of the aggregated auction responses at the best price (zero if not shown).
     *
     * @return the value
     */
    public long responseSize() {
        return Codec.getIntBE(buffer, offset + RESPONSE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of Flex DAC legs in the strategy Legs
     *
     * @return the value
     */
    public short numberOfFlexDacLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_FLEX_DAC_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Flex DAC leg information
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfFlexDacLegs()} counts
     */
    public FlexDacLegInformationList flexDacLegInformation() {
        return flexDacLegInformationList.wrap(buffer, offset + FLEX_DAC_LEG_INFORMATION_OFFSET, (int) numberOfFlexDacLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyId=").append(strategyId());
        builder.append(", auctionId=").append(auctionId());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", auctionDuration=").append(auctionDuration());
        AuctionEvent auctionEvent = auctionEvent();
        if (auctionEvent == null) {
            builder.append(", auctionEvent=").append(auctionEventRaw());
        }
        else {
            builder.append(", auctionEvent=").append(auctionEvent.name());
        }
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
        builder.append(", priceLong=").append(priceLong());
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
        Scope scope = scope();
        if (scope == null) {
            builder.append(", scope=").append(scopeRaw());
        }
        else {
            builder.append(", scope=").append(scope.name());
        }
        builder.append(", ownerId=").append(ownerId());
        builder.append(", giveup=").append(giveup());
        builder.append(", cmta=").append(cmta());
        builder.append(", responsePrice=").append(responsePrice());
        builder.append(", responseSize=").append(responseSize());
        builder.append(", numberOfFlexDacLegs=").append(numberOfFlexDacLegs());
        builder.append(", flexDacLegInformation=[");
        FlexDacLegInformationList entries = flexDacLegInformation();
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
