package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.AuctionType;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.ClosingPriceIndicator;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.ImbalanceDirection;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.OpeningPriceIndicator;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Message;

/**
 * Represents the StatisticsSnapshotMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * A snapshot of an instrument's statistics that is used for recovery.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 270;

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
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 18;

    /**
     * The decimal places of {@link #volume()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_DECIMALS = 4;

    /**
     * Where {@link #volumeOnBookOnly()} starts, from the message's start.
     */
    public static final int VOLUME_ON_BOOK_ONLY_OFFSET = 26;

    /**
     * The decimal places of {@link #volumeOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_ON_BOOK_ONLY_DECIMALS = 4;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 34;

    /**
     * The decimal places of {@link #vwap()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_DECIMALS = 4;

    /**
     * Where {@link #vwapOnBookOnly()} starts, from the message's start.
     */
    public static final int VWAP_ON_BOOK_ONLY_OFFSET = 42;

    /**
     * The decimal places of {@link #vwapOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_ON_BOOK_ONLY_DECIMALS = 4;

    /**
     * Where {@link #numberOfTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_OFFSET = 50;

    /**
     * Where {@link #numberOfTradesOnBookOnly()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_ON_BOOK_ONLY_OFFSET = 54;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 58;

    /**
     * The decimal places of {@link #turnover()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_DECIMALS = 4;

    /**
     * Where {@link #turnoverOnBookOnly()} starts, from the message's start.
     */
    public static final int TURNOVER_ON_BOOK_ONLY_OFFSET = 66;

    /**
     * The decimal places of {@link #turnoverOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_ON_BOOK_ONLY_DECIMALS = 4;

    /**
     * Where {@link #officialOpeningPrice()} starts, from the message's start.
     */
    public static final int OFFICIAL_OPENING_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #officialOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFICIAL_OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #officialClosingPrice()} starts, from the message's start.
     */
    public static final int OFFICIAL_CLOSING_PRICE_OFFSET = 82;

    /**
     * The decimal places of {@link #officialClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFICIAL_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #tradeHighOnBookOnly()} starts, from the message's start.
     */
    public static final int TRADE_HIGH_ON_BOOK_ONLY_OFFSET = 90;

    /**
     * The decimal places of {@link #tradeHighOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_HIGH_ON_BOOK_ONLY_DECIMALS = 8;

    /**
     * Where {@link #tradeLowOnBookOnly()} starts, from the message's start.
     */
    public static final int TRADE_LOW_ON_BOOK_ONLY_OFFSET = 98;

    /**
     * The decimal places of {@link #tradeLowOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_LOW_ON_BOOK_ONLY_DECIMALS = 8;

    /**
     * Where {@link #tradeHigh()} starts, from the message's start.
     */
    public static final int TRADE_HIGH_OFFSET = 106;

    /**
     * The decimal places of {@link #tradeHigh()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_HIGH_DECIMALS = 8;

    /**
     * Where {@link #tradeLow()} starts, from the message's start.
     */
    public static final int TRADE_LOW_OFFSET = 114;

    /**
     * The decimal places of {@link #tradeLow()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_LOW_DECIMALS = 8;

    /**
     * Where {@link #fiftyTwoWeekTradeHigh()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_TRADE_HIGH_OFFSET = 122;

    /**
     * The decimal places of {@link #fiftyTwoWeekTradeHigh()}: its raw integer is the value times ten to this power.
     */
    public static final int FIFTY_TWO_WEEK_TRADE_HIGH_DECIMALS = 8;

    /**
     * Where {@link #fiftyTwoWeekTradeLow()} starts, from the message's start.
     */
    public static final int FIFTY_TWO_WEEK_TRADE_LOW_OFFSET = 130;

    /**
     * The decimal places of {@link #fiftyTwoWeekTradeLow()}: its raw integer is the value times ten to this power.
     */
    public static final int FIFTY_TWO_WEEK_TRADE_LOW_DECIMALS = 8;

    /**
     * Where {@link #openingPriceIndicator()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_INDICATOR_OFFSET = 138;

    /**
     * Where {@link #closingPriceIndicator()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_INDICATOR_OFFSET = 139;

    /**
     * Where {@link #iauPrice()} starts, from the message's start.
     */
    public static final int IAU_PRICE_OFFSET = 140;

    /**
     * The decimal places of {@link #iauPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IAU_PRICE_DECIMALS = 8;

    /**
     * Where {@link #iauPairedSize()} starts, from the message's start.
     */
    public static final int IAU_PAIRED_SIZE_OFFSET = 148;

    /**
     * The decimal places of {@link #iauPairedSize()}: its raw integer is the value times ten to this power.
     */
    public static final int IAU_PAIRED_SIZE_DECIMALS = 8;

    /**
     * Where {@link #imbalanceQuantity()} starts, from the message's start.
     */
    public static final int IMBALANCE_QUANTITY_OFFSET = 156;

    /**
     * The decimal places of {@link #imbalanceQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 164;

    /**
     * Where {@link #bestClosingBidPrice()} starts, from the message's start.
     */
    public static final int BEST_CLOSING_BID_PRICE_OFFSET = 165;

    /**
     * The decimal places of {@link #bestClosingBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_CLOSING_BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bestClosingAskPrice()} starts, from the message's start.
     */
    public static final int BEST_CLOSING_ASK_PRICE_OFFSET = 173;

    /**
     * The decimal places of {@link #bestClosingAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_CLOSING_ASK_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bestClosingBidSize()} starts, from the message's start.
     */
    public static final int BEST_CLOSING_BID_SIZE_OFFSET = 181;

    /**
     * The decimal places of {@link #bestClosingBidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_CLOSING_BID_SIZE_DECIMALS = 8;

    /**
     * Where {@link #bestClosingAskSize()} starts, from the message's start.
     */
    public static final int BEST_CLOSING_ASK_SIZE_OFFSET = 189;

    /**
     * The decimal places of {@link #bestClosingAskSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_CLOSING_ASK_SIZE_DECIMALS = 8;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 229;

    /**
     * Where {@link #lastTradePrice()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_OFFSET = 230;

    /**
     * The decimal places of {@link #lastTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #lastTradeQuantity()} starts, from the message's start.
     */
    public static final int LAST_TRADE_QUANTITY_OFFSET = 238;

    /**
     * The decimal places of {@link #lastTradeQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #lastTradeTime()} starts, from the message's start.
     */
    public static final int LAST_TRADE_TIME_OFFSET = 246;

    /**
     * Where {@link #staticReferencePrice()} starts, from the message's start.
     */
    public static final int STATIC_REFERENCE_PRICE_OFFSET = 254;

    /**
     * The decimal places of {@link #staticReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STATIC_REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #dynamicReferencePrice()} starts, from the message's start.
     */
    public static final int DYNAMIC_REFERENCE_PRICE_OFFSET = 262;

    /**
     * The decimal places of {@link #dynamicReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DYNAMIC_REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsSnapshotMessage() {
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
     * Cumulative volume of all trades for the trading day.
     *
     * @return the raw integer, the value times ten to the power of VOLUME_DECIMALS
     */
    public long volume() {
        return Codec.getLongLE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Cumulative volume for the trading day excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of VOLUME_ON_BOOK_ONLY_DECIMALS
     */
    public long volumeOnBookOnly() {
        return Codec.getLongLE(buffer, offset + VOLUME_ON_BOOK_ONLY_OFFSET);
    }

    /**
     * Volume weighted average price for the day for all trades.
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS
     */
    public long vwap() {
        return Codec.getSignMagnitudeLE(buffer, offset + VWAP_OFFSET, 8);
    }

    /**
     * Volume weighted average price for the day excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of VWAP_ON_BOOK_ONLY_DECIMALS
     */
    public long vwapOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + VWAP_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Count of all trades for the day.
     *
     * @return the value
     */
    public long numberOfTrades() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Count of trades for the day excluding off-book trades.
     *
     * @return the value
     */
    public long numberOfTradesOnBookOnly() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_TRADES_ON_BOOK_ONLY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Turnover of all trades for the day.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getSignMagnitudeLE(buffer, offset + TURNOVER_OFFSET, 8);
    }

    /**
     * Turnover for the day excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_ON_BOOK_ONLY_DECIMALS
     */
    public long turnoverOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + TURNOVER_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Official Opening Price for the instrument. If the Opening Price is cleared manually by the venue '-1' will be stamped.
     *
     * @return the raw integer, the value times ten to the power of OFFICIAL_OPENING_PRICE_DECIMALS
     */
    public long officialOpeningPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + OFFICIAL_OPENING_PRICE_OFFSET, 8);
    }

    /**
     * Official Closing Price for the instrument. If the Closing Price is cleared manually by the venue '-1' will be stamped.
     *
     * @return the raw integer, the value times ten to the power of OFFICIAL_CLOSING_PRICE_DECIMALS
     */
    public long officialClosingPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + OFFICIAL_CLOSING_PRICE_OFFSET, 8);
    }

    /**
     * Current trading day high price excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of TRADE_HIGH_ON_BOOK_ONLY_DECIMALS
     */
    public long tradeHighOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_HIGH_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Current trading day low price excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of TRADE_LOW_ON_BOOK_ONLY_DECIMALS
     */
    public long tradeLowOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_LOW_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Current trading day high price of all trades.
     *
     * @return the raw integer, the value times ten to the power of TRADE_HIGH_DECIMALS
     */
    public long tradeHigh() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_HIGH_OFFSET, 8);
    }

    /**
     * Current trading day low price of all trades.
     *
     * @return the raw integer, the value times ten to the power of TRADE_LOW_DECIMALS
     */
    public long tradeLow() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_LOW_OFFSET, 8);
    }

    /**
     * 52-week high price of all trades.
     *
     * @return the raw integer, the value times ten to the power of FIFTY_TWO_WEEK_TRADE_HIGH_DECIMALS
     */
    public long fiftyTwoWeekTradeHigh() {
        return Codec.getSignMagnitudeLE(buffer, offset + FIFTY_TWO_WEEK_TRADE_HIGH_OFFSET, 8);
    }

    /**
     * 52-week low price of all trades.
     *
     * @return the raw integer, the value times ten to the power of FIFTY_TWO_WEEK_TRADE_LOW_DECIMALS
     */
    public long fiftyTwoWeekTradeLow() {
        return Codec.getSignMagnitudeLE(buffer, offset + FIFTY_TWO_WEEK_TRADE_LOW_OFFSET, 8);
    }

    /**
     * Please refer to Description in Statistics Update message for valid values. This will be blank if no Opening Price is contained within the snapshot.
     *
     * @return the value, or null when the protocol declares none for {@link #openingPriceIndicatorRaw()}
     */
    public OpeningPriceIndicator openingPriceIndicator() {
        return OpeningPriceIndicator.get(openingPriceIndicatorRaw());
    }

    /**
     * Please refer to Description in Statistics Update message for valid values. This will be blank if no Opening Price is contained within the snapshot.
     *
     * @return the value as it was sent
     */
    public char openingPriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPENING_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Please refer to Description in Statistics Update message for valid values. This will be blank if no Closing Price is contained within the snapshot.
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceIndicatorRaw()}
     */
    public ClosingPriceIndicator closingPriceIndicator() {
        return ClosingPriceIndicator.get(closingPriceIndicatorRaw());
    }

    /**
     * Please refer to Description in Statistics Update message for valid values. This will be blank if no Closing Price is contained within the snapshot.
     *
     * @return the value as it was sent
     */
    public char closingPriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Contains the last reported Indicative Auction Crossing Price.
     *
     * @return the raw integer, the value times ten to the power of IAU_PRICE_DECIMALS
     */
    public long iauPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + IAU_PRICE_OFFSET, 8);
    }

    /**
     * Quantity to be matched at the last reported indicative price.
     *
     * @return the raw integer, the value times ten to the power of IAU_PAIRED_SIZE_DECIMALS
     */
    public long iauPairedSize() {
        return Codec.getLongLE(buffer, offset + IAU_PAIRED_SIZE_OFFSET);
    }

    /**
     * Quantity that was eligible to be matched at the indicative price but was not matched at the last indicative price.
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_QUANTITY_DECIMALS
     */
    public long imbalanceQuantity() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_QUANTITY_OFFSET);
    }

    /**
     * Direction of the imbalance.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * Direction of the imbalance.
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * The best bid price at the time the instrument moves into closing auction session.
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_BID_PRICE_DECIMALS
     */
    public long bestClosingBidPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_CLOSING_BID_PRICE_OFFSET, 8);
    }

    /**
     * The best offer price at the time the instrument moves into closing auction session.
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_ASK_PRICE_DECIMALS
     */
    public long bestClosingAskPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_CLOSING_ASK_PRICE_OFFSET, 8);
    }

    /**
     * The best bid size at the time the instrument moves into closing auction session.
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_BID_SIZE_DECIMALS
     */
    public long bestClosingBidSize() {
        return Codec.getLongLE(buffer, offset + BEST_CLOSING_BID_SIZE_OFFSET);
    }

    /**
     * The best offer size at the time the instrument moves into closing auction session.
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_ASK_SIZE_DECIMALS
     */
    public long bestClosingAskSize() {
        return Codec.getLongLE(buffer, offset + BEST_CLOSING_ASK_SIZE_OFFSET);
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
     * Executed price at which the instrument was last traded. If no relevant trades have taken place the value '0' will be populated.
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_PRICE_DECIMALS
     */
    public long lastTradePrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + LAST_TRADE_PRICE_OFFSET, 8);
    }

    /**
     * Executed quantity of the trade which set the 'Last Trade Price'. If no relevant trades have taken place the value '0' will be populated.
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_QUANTITY_DECIMALS
     */
    public long lastTradeQuantity() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_QUANTITY_OFFSET);
    }

    /**
     * Transaction time of the trade which set the 'Last Trade Price'. If no relevant trades have taken place the value '0' will be populated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastTradeTime() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_TIME_OFFSET);
    }

    /**
     * Reference Price as reported by the source venue.
     *
     * @return the raw integer, the value times ten to the power of STATIC_REFERENCE_PRICE_DECIMALS
     */
    public long staticReferencePrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + STATIC_REFERENCE_PRICE_OFFSET, 8);
    }

    /**
     * Reference Price as reported by the source venue.
     *
     * @return the raw integer, the value times ten to the power of DYNAMIC_REFERENCE_PRICE_DECIMALS
     */
    public long dynamicReferencePrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + DYNAMIC_REFERENCE_PRICE_OFFSET, 8);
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
        builder.append(", volume=").append(Long.toUnsignedString(volume()));
        builder.append(", volumeOnBookOnly=").append(Long.toUnsignedString(volumeOnBookOnly()));
        builder.append(", vwap=").append(vwap());
        builder.append(", vwapOnBookOnly=").append(vwapOnBookOnly());
        builder.append(", numberOfTrades=").append(numberOfTrades());
        builder.append(", numberOfTradesOnBookOnly=").append(numberOfTradesOnBookOnly());
        builder.append(", turnover=").append(turnover());
        builder.append(", turnoverOnBookOnly=").append(turnoverOnBookOnly());
        builder.append(", officialOpeningPrice=").append(officialOpeningPrice());
        builder.append(", officialClosingPrice=").append(officialClosingPrice());
        builder.append(", tradeHighOnBookOnly=").append(tradeHighOnBookOnly());
        builder.append(", tradeLowOnBookOnly=").append(tradeLowOnBookOnly());
        builder.append(", tradeHigh=").append(tradeHigh());
        builder.append(", tradeLow=").append(tradeLow());
        builder.append(", fiftyTwoWeekTradeHigh=").append(fiftyTwoWeekTradeHigh());
        builder.append(", fiftyTwoWeekTradeLow=").append(fiftyTwoWeekTradeLow());
        OpeningPriceIndicator openingPriceIndicator = openingPriceIndicator();
        if (openingPriceIndicator == null) {
            builder.append(", openingPriceIndicator=").append(openingPriceIndicatorRaw());
        }
        else {
            builder.append(", openingPriceIndicator=").append(openingPriceIndicator.name());
        }
        ClosingPriceIndicator closingPriceIndicator = closingPriceIndicator();
        if (closingPriceIndicator == null) {
            builder.append(", closingPriceIndicator=").append(closingPriceIndicatorRaw());
        }
        else {
            builder.append(", closingPriceIndicator=").append(closingPriceIndicator.name());
        }
        builder.append(", iauPrice=").append(iauPrice());
        builder.append(", iauPairedSize=").append(Long.toUnsignedString(iauPairedSize()));
        builder.append(", imbalanceQuantity=").append(Long.toUnsignedString(imbalanceQuantity()));
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", bestClosingBidPrice=").append(bestClosingBidPrice());
        builder.append(", bestClosingAskPrice=").append(bestClosingAskPrice());
        builder.append(", bestClosingBidSize=").append(Long.toUnsignedString(bestClosingBidSize()));
        builder.append(", bestClosingAskSize=").append(Long.toUnsignedString(bestClosingAskSize()));
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", lastTradePrice=").append(lastTradePrice());
        builder.append(", lastTradeQuantity=").append(Long.toUnsignedString(lastTradeQuantity()));
        builder.append(", lastTradeTime=").append(lastTradeTime());
        builder.append(", staticReferencePrice=").append(staticReferencePrice());
        builder.append(", dynamicReferencePrice=").append(dynamicReferencePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
