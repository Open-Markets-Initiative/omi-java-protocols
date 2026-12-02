package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.messages.application;

import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums.SourceVenue;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.types.Codec;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.types.Flyweight;
import omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.types.Message;

/**
 * Represents the StatisticsSnapshotMessage message from the Mifid2PostTradeRecovery protocol.
 *
 * <p>
 * A snapshot of an instrument's statistics that is used for recovery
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
     * Where {@link #tradeHighOffBook()} starts, from the message's start.
     */
    public static final int TRADE_HIGH_OFF_BOOK_OFFSET = 197;

    /**
     * The decimal places of {@link #tradeHighOffBook()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_HIGH_OFF_BOOK_DECIMALS = 8;

    /**
     * Where {@link #tradeLowOffBook()} starts, from the message's start.
     */
    public static final int TRADE_LOW_OFF_BOOK_OFFSET = 205;

    /**
     * The decimal places of {@link #tradeLowOffBook()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_LOW_OFF_BOOK_DECIMALS = 8;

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
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS
     */
    public long vwap() {
        return Codec.getSignMagnitudeLE(buffer, offset + VWAP_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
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
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getSignMagnitudeLE(buffer, offset + TURNOVER_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_ON_BOOK_ONLY_DECIMALS
     */
    public long turnoverOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + TURNOVER_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of OFFICIAL_OPENING_PRICE_DECIMALS
     */
    public long officialOpeningPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + OFFICIAL_OPENING_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of OFFICIAL_CLOSING_PRICE_DECIMALS
     */
    public long officialClosingPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + OFFICIAL_CLOSING_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TRADE_HIGH_ON_BOOK_ONLY_DECIMALS
     */
    public long tradeHighOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_HIGH_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TRADE_LOW_ON_BOOK_ONLY_DECIMALS
     */
    public long tradeLowOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_LOW_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TRADE_HIGH_DECIMALS
     */
    public long tradeHigh() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_HIGH_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TRADE_LOW_DECIMALS
     */
    public long tradeLow() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_LOW_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of FIFTY_TWO_WEEK_TRADE_HIGH_DECIMALS
     */
    public long fiftyTwoWeekTradeHigh() {
        return Codec.getSignMagnitudeLE(buffer, offset + FIFTY_TWO_WEEK_TRADE_HIGH_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of FIFTY_TWO_WEEK_TRADE_LOW_DECIMALS
     */
    public long fiftyTwoWeekTradeLow() {
        return Codec.getSignMagnitudeLE(buffer, offset + FIFTY_TWO_WEEK_TRADE_LOW_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the character
     */
    public char openingPriceIndicator() {
        return (char) (buffer.getByte(offset + OPENING_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the character
     */
    public char closingPriceIndicator() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of IAU_PRICE_DECIMALS
     */
    public long iauPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + IAU_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of IAU_PAIRED_SIZE_DECIMALS
     */
    public long iauPairedSize() {
        return Codec.getLongLE(buffer, offset + IAU_PAIRED_SIZE_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_QUANTITY_DECIMALS
     */
    public long imbalanceQuantity() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_QUANTITY_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the character
     */
    public char imbalanceDirection() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_BID_PRICE_DECIMALS
     */
    public long bestClosingBidPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_CLOSING_BID_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_ASK_PRICE_DECIMALS
     */
    public long bestClosingAskPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + BEST_CLOSING_ASK_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_BID_SIZE_DECIMALS
     */
    public long bestClosingBidSize() {
        return Codec.getLongLE(buffer, offset + BEST_CLOSING_BID_SIZE_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of BEST_CLOSING_ASK_SIZE_DECIMALS
     */
    public long bestClosingAskSize() {
        return Codec.getLongLE(buffer, offset + BEST_CLOSING_ASK_SIZE_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TRADE_HIGH_OFF_BOOK_DECIMALS
     */
    public long tradeHighOffBook() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_HIGH_OFF_BOOK_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of TRADE_LOW_OFF_BOOK_DECIMALS
     */
    public long tradeLowOffBook() {
        return Codec.getSignMagnitudeLE(buffer, offset + TRADE_LOW_OFF_BOOK_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the character
     */
    public char auctionType() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_PRICE_DECIMALS
     */
    public long lastTradePrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + LAST_TRADE_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_QUANTITY_DECIMALS
     */
    public long lastTradeQuantity() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_QUANTITY_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastTradeTime() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_TIME_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of STATIC_REFERENCE_PRICE_DECIMALS
     */
    public long staticReferencePrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + STATIC_REFERENCE_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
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
        builder.append(", openingPriceIndicator=").append(openingPriceIndicator());
        builder.append(", closingPriceIndicator=").append(closingPriceIndicator());
        builder.append(", iauPrice=").append(iauPrice());
        builder.append(", iauPairedSize=").append(Long.toUnsignedString(iauPairedSize()));
        builder.append(", imbalanceQuantity=").append(Long.toUnsignedString(imbalanceQuantity()));
        builder.append(", imbalanceDirection=").append(imbalanceDirection());
        builder.append(", bestClosingBidPrice=").append(bestClosingBidPrice());
        builder.append(", bestClosingAskPrice=").append(bestClosingAskPrice());
        builder.append(", bestClosingBidSize=").append(Long.toUnsignedString(bestClosingBidSize()));
        builder.append(", bestClosingAskSize=").append(Long.toUnsignedString(bestClosingAskSize()));
        builder.append(", tradeHighOffBook=").append(tradeHighOffBook());
        builder.append(", tradeLowOffBook=").append(tradeLowOffBook());
        builder.append(", auctionType=").append(auctionType());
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
