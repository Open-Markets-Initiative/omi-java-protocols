package omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application;

import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.enums.OrderBookType;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.enums.SourceVenue;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Codec;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Flyweight;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Message;

/**
 * Represents the TopOfBookMessage message from the Recovery protocol.
 *
 * <p>
 * Used to update the level 1 service following any change to the consolidated Best Bid and Offer
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 84;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #bidMarketSize()} starts, from the message's start.
     */
    public static final int BID_MARKET_SIZE_OFFSET = 18;

    /**
     * The decimal places of {@link #bidMarketSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_MARKET_SIZE_DECIMALS = 8;

    /**
     * Where {@link #bidLimitPrice()} starts, from the message's start.
     */
    public static final int BID_LIMIT_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #bidLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bidLimitSize()} starts, from the message's start.
     */
    public static final int BID_LIMIT_SIZE_OFFSET = 42;

    /**
     * The decimal places of {@link #bidLimitSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_LIMIT_SIZE_DECIMALS = 8;

    /**
     * Where {@link #offerMarketSize()} starts, from the message's start.
     */
    public static final int OFFER_MARKET_SIZE_OFFSET = 50;

    /**
     * The decimal places of {@link #offerMarketSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_MARKET_SIZE_DECIMALS = 8;

    /**
     * Where {@link #offerLimitPrice()} starts, from the message's start.
     */
    public static final int OFFER_LIMIT_PRICE_OFFSET = 58;

    /**
     * The decimal places of {@link #offerLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #offerLimitSize()} starts, from the message's start.
     */
    public static final int OFFER_LIMIT_SIZE_OFFSET = 74;

    /**
     * The decimal places of {@link #offerLimitSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_LIMIT_SIZE_DECIMALS = 8;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 82;

    /**
     * Where {@link #topOfBookFlags()} starts, from the message's start.
     */
    public static final int TOP_OF_BOOK_FLAGS_OFFSET = 83;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBookMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregated size of all bid market orders. Value will be 0 if there are no market orders.
     *
     * @return the raw integer, the value times ten to the power of BID_MARKET_SIZE_DECIMALS
     */
    public long bidMarketSize() {
        return Codec.getLongLE(buffer, offset + BID_MARKET_SIZE_OFFSET);
    }

    /**
     * Price of the best buy limit order
     *
     * @return the raw integer, the value times ten to the power of BID_LIMIT_PRICE_DECIMALS
     */
    public long bidLimitPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + BID_LIMIT_PRICE_OFFSET, 8);
    }

    /**
     * Aggregated size of all orders at the best buy limit price.
     *
     * @return the raw integer, the value times ten to the power of BID_LIMIT_SIZE_DECIMALS
     */
    public long bidLimitSize() {
        return Codec.getLongLE(buffer, offset + BID_LIMIT_SIZE_OFFSET);
    }

    /**
     * Aggregated size of all offer market orders. Value will be 0 if there are no market orders.
     *
     * @return the raw integer, the value times ten to the power of OFFER_MARKET_SIZE_DECIMALS
     */
    public long offerMarketSize() {
        return Codec.getLongLE(buffer, offset + OFFER_MARKET_SIZE_OFFSET);
    }

    /**
     * Price of the best sell limit order
     *
     * @return the raw integer, the value times ten to the power of OFFER_LIMIT_PRICE_DECIMALS
     */
    public long offerLimitPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + OFFER_LIMIT_PRICE_OFFSET, 8);
    }

    /**
     * Aggregated size of all orders at the best sell limit price.
     *
     * @return the raw integer, the value times ten to the power of OFFER_LIMIT_SIZE_DECIMALS
     */
    public long offerLimitSize() {
        return Codec.getLongLE(buffer, offset + OFFER_LIMIT_SIZE_OFFSET);
    }

    /**
     * Order book the status applies to.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book the status applies to.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Top of Book Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte topOfBookFlags() {
        return buffer.getByte(offset + TOP_OF_BOOK_FLAGS_OFFSET);
    }

    /**
     * Bid Depth
     *
     * @return bit 0 of {@link #topOfBookFlags()}
     */
    public boolean topOfBookFlagsBidDepth() {
        return (topOfBookFlags() & 1L) != 0L;
    }

    /**
     * Offer Depth
     *
     * @return bit 1 of {@link #topOfBookFlags()}
     */
    public boolean topOfBookFlagsOfferDepth() {
        return ((topOfBookFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Retail LP
     *
     * @return bit 2 of {@link #topOfBookFlags()}
     */
    public boolean topOfBookFlagsRetailLp() {
        return ((topOfBookFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of {@link #topOfBookFlags()}
     */
    public int topOfBookFlagsUnused() {
        return (int) ((topOfBookFlags() >>> 3) & 0x1FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", bidMarketSize=").append(Long.toUnsignedString(bidMarketSize()));
        builder.append(", bidLimitPrice=").append(bidLimitPrice());
        builder.append(", bidLimitSize=").append(Long.toUnsignedString(bidLimitSize()));
        builder.append(", offerMarketSize=").append(Long.toUnsignedString(offerMarketSize()));
        builder.append(", offerLimitPrice=").append(offerLimitPrice());
        builder.append(", offerLimitSize=").append(Long.toUnsignedString(offerLimitSize()));
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", topOfBookFlags=").append(topOfBookFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
