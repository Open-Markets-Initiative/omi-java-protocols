package omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.AuctionInfo;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.AuctionType;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.OpeningClosingPriceIndicator;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.StatisticType;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Message;

/**
 * Represents the StatisticsUpdateMessage message from the Level2IncrementalReplay protocol.
 *
 * <p>
 * Contains a set of statistics that are not updated frequently.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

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
     * Where {@link #statisticType()} starts, from the message's start.
     */
    public static final int STATISTIC_TYPE_OFFSET = 18;

    /**
     * Where {@link #statisticPrice()} starts, from the message's start.
     */
    public static final int STATISTIC_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #statisticPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STATISTIC_PRICE_DECIMALS = 8;

    /**
     * Where {@link #statisticSize()} starts, from the message's start.
     */
    public static final int STATISTIC_SIZE_OFFSET = 28;

    /**
     * The decimal places of {@link #statisticSize()}: its raw integer is the value times ten to this power.
     */
    public static final int STATISTIC_SIZE_DECIMALS = 8;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 36;

    /**
     * Where {@link #imbalanceQuantity()} starts, from the message's start.
     */
    public static final int IMBALANCE_QUANTITY_OFFSET = 37;

    /**
     * The decimal places of {@link #imbalanceQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #auctionInfo()} starts, from the message's start.
     */
    public static final int AUCTION_INFO_OFFSET = 45;

    /**
     * Where {@link #openingClosingPriceIndicator()} starts, from the message's start.
     */
    public static final int OPENING_CLOSING_PRICE_INDICATOR_OFFSET = 46;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsUpdateMessage() {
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
     * GTP Instrument identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * The statistic that is disseminated with this message instance.
     *
     * @return the value, or null when the protocol declares none for {@link #statisticTypeRaw()}
     */
    public StatisticType statisticType() {
        return StatisticType.get(statisticTypeRaw());
    }

    /**
     * The statistic that is disseminated with this message instance.
     *
     * @return the value as it was sent
     */
    public int statisticTypeRaw() {
        return Codec.getShortLE(buffer, offset + STATISTIC_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * The value of price type statistics. If the Opening or Closing Price is cleared manually by the venue, '-1' will be stamped.
     *
     * @return the raw integer, the value times ten to the power of STATISTIC_PRICE_DECIMALS
     */
    public long statisticPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + STATISTIC_PRICE_OFFSET, 8);
    }

    /**
     * The value of size type statistics.
     *
     * @return the raw integer, the value times ten to the power of STATISTIC_SIZE_DECIMALS
     */
    public long statisticSize() {
        return Codec.getLongLE(buffer, offset + STATISTIC_SIZE_OFFSET);
    }

    /**
     * The value in this field is only relevant when Trade Type is 1.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * The value in this field is only relevant when Trade Type is 1.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quantity that is eligible to be matched at the indicative price but will not be matched.
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_QUANTITY_DECIMALS
     */
    public long imbalanceQuantity() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_QUANTITY_OFFSET);
    }

    /**
     * Populated if the Statistic Type is 1.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionInfoRaw()}
     */
    public AuctionInfo auctionInfo() {
        return AuctionInfo.get(auctionInfoRaw());
    }

    /**
     * Populated if the Statistic Type is 1.
     *
     * @return the value as it was sent
     */
    public char auctionInfoRaw() {
        return (char) (buffer.getByte(offset + AUCTION_INFO_OFFSET) & 0xFF);
    }

    /**
     * Populated if the Statistic Type is 2 or 3.
     *
     * @return the value, or null when the protocol declares none for {@link #openingClosingPriceIndicatorRaw()}
     */
    public OpeningClosingPriceIndicator openingClosingPriceIndicator() {
        return OpeningClosingPriceIndicator.get(openingClosingPriceIndicatorRaw());
    }

    /**
     * Populated if the Statistic Type is 2 or 3.
     *
     * @return the value as it was sent
     */
    public char openingClosingPriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPENING_CLOSING_PRICE_INDICATOR_OFFSET) & 0xFF);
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
        StatisticType statisticType = statisticType();
        if (statisticType == null) {
            builder.append(", statisticType=").append(statisticTypeRaw());
        }
        else {
            builder.append(", statisticType=").append(statisticType.name());
        }
        builder.append(", statisticPrice=").append(statisticPrice());
        builder.append(", statisticSize=").append(Long.toUnsignedString(statisticSize()));
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", imbalanceQuantity=").append(Long.toUnsignedString(imbalanceQuantity()));
        AuctionInfo auctionInfo = auctionInfo();
        if (auctionInfo == null) {
            builder.append(", auctionInfo=").append(auctionInfoRaw());
        }
        else {
            builder.append(", auctionInfo=").append(auctionInfo.name());
        }
        OpeningClosingPriceIndicator openingClosingPriceIndicator = openingClosingPriceIndicator();
        if (openingClosingPriceIndicator == null) {
            builder.append(", openingClosingPriceIndicator=").append(openingClosingPriceIndicatorRaw());
        }
        else {
            builder.append(", openingClosingPriceIndicator=").append(openingClosingPriceIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
