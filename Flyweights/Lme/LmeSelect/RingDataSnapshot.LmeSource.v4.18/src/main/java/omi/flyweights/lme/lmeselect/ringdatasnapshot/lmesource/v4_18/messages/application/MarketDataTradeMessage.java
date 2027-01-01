package omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.enums.SubTypeOfTrade;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.enums.TradeAtReferencePriceType;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.enums.TradeCancelFlag;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.groups.TradeLegsEntry;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.groups.TradeLegsList;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the MarketDataTradeMessage message from the RingDataSnapshot protocol.
 *
 * <p>
 * Generated each time a trade has been performed in the Electronic, Inter Office or Ring venues. When an incoming order matches against multiple resting orders there is one Market Data Trade published for each matched trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Trade Message";

    /**
     * The least length of the message in bytes, with no Trade Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 59;

    /**
     * Where {@link #timeofEvent()} starts, from the message's start.
     */
    public static final int TIMEOF_EVENT_OFFSET = 0;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 16;

    /**
     * Where {@link #matchedTime()} starts, from the message's start.
     */
    public static final int MATCHED_TIME_OFFSET = 18;

    /**
     * Where {@link #ringSession()} starts, from the message's start.
     */
    public static final int RING_SESSION_OFFSET = 26;

    /**
     * Where {@link #tradeCancelFlag()} starts, from the message's start.
     */
    public static final int TRADE_CANCEL_FLAG_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 37;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 41;

    /**
     * Where {@link #tradeAtReferencePriceType()} starts, from the message's start.
     */
    public static final int TRADE_AT_REFERENCE_PRICE_TYPE_OFFSET = 49;

    /**
     * Where {@link #subTypeOfTrade()} starts, from the message's start.
     */
    public static final int SUB_TYPE_OF_TRADE_OFFSET = 50;

    /**
     * Where {@link #remainingRecords()} starts, from the message's start.
     */
    public static final int REMAINING_RECORDS_OFFSET = 51;

    /**
     * Where {@link #recordCount()} starts, from the message's start.
     */
    public static final int RECORD_COUNT_OFFSET = 53;

    /**
     * Where {@link #strategyLegCount()} starts, from the message's start.
     */
    public static final int STRATEGY_LEG_COUNT_OFFSET = 55;

    /**
     * Where {@link #tradeLegs()} starts, from the message's start.
     */
    public static final int TRADE_LEGS_OFFSET = 59;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView ringSessionView = new TextView(2, (byte) ' ', false, true);

    private final TradeLegsList tradeLegsList = new TradeLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataTradeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Trade Legs entries as {@link #recordCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = TRADE_LEGS_OFFSET + (long) recordCount() * TradeLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Time of event. The specification spells this field TimeofEvent, where every other message spells it TimeOfEvent; the name is carried as the specification gives it.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeofEvent() {
        return Codec.getLongLE(buffer, offset + TIMEOF_EVENT_OFFSET);
    }

    /**
     * Tradable Instrument ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVenue() {
        return tradingVenueView.wrap(buffer, offset + TRADING_VENUE_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingVenueRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_VENUE_OFFSET) & 0xFFFFL);
    }

    /**
     * Time the trade was matched in LMEsmart. Null until such time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long matchedTime() {
        return Codec.getLongLE(buffer, offset + MATCHED_TIME_OFFSET);
    }

    /**
     * This identifies the ring trading session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ringSession() {
        return ringSessionView.wrap(buffer, offset + RING_SESSION_OFFSET);
    }

    /**
     * This identifies the ring trading session.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ringSessionRaw() {
        return (Codec.getShortBE(buffer, offset + RING_SESSION_OFFSET) & 0xFFFFL);
    }

    /**
     * Trade Cancel Flag.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCancelFlagRaw()}
     */
    public TradeCancelFlag tradeCancelFlag() {
        return TradeCancelFlag.get(tradeCancelFlagRaw());
    }

    /**
     * Trade Cancel Flag.
     *
     * @return the value as it was sent
     */
    public short tradeCancelFlagRaw() {
        return (short) (buffer.getByte(offset + TRADE_CANCEL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Price of the order, in implicit six decimal place format. Can be null for a strategy market data order originating from LMEsmart.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order quantity. Can be null for a strategy market data order originating from LMEsmart.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Assigned trade match identifier for the matched trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * For a TaR, indicates whether the price is differential or substituted. Defaults to space, meaning not applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAtReferencePriceTypeRaw()}
     */
    public TradeAtReferencePriceType tradeAtReferencePriceType() {
        return TradeAtReferencePriceType.get(tradeAtReferencePriceTypeRaw());
    }

    /**
     * For a TaR, indicates whether the price is differential or substituted. Defaults to space, meaning not applicable.
     *
     * @return the value as it was sent
     */
    public char tradeAtReferencePriceTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_AT_REFERENCE_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Sub type of trade.
     *
     * @return the value, or null when the protocol declares none for {@link #subTypeOfTradeRaw()}
     */
    public SubTypeOfTrade subTypeOfTrade() {
        return SubTypeOfTrade.get(subTypeOfTradeRaw());
    }

    /**
     * Sub type of trade.
     *
     * @return the value as it was sent
     */
    public short subTypeOfTradeRaw() {
        return (short) (buffer.getByte(offset + SUB_TYPE_OF_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Number of remaining records to be published. When the value of RemainingRecords equals RecordCount this is the last message.
     *
     * @return the value
     */
    public int remainingRecords() {
        return Codec.getShortLE(buffer, offset + REMAINING_RECORDS_OFFSET) & 0xFFFF;
    }

    /**
     * The number of records in this message.
     *
     * @return the value
     */
    public int recordCount() {
        return Codec.getShortLE(buffer, offset + RECORD_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of legs present.
     *
     * @return the value
     */
    public long strategyLegCount() {
        return Codec.getIntLE(buffer, offset + STRATEGY_LEG_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * One leg record of a strategy trade, counted by RecordCount rather than by StrategyLegCount, which states the total legs of the strategy
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #recordCount()} counts
     */
    public TradeLegsList tradeLegs() {
        return tradeLegsList.wrap(buffer, offset + TRADE_LEGS_OFFSET, recordCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeofEvent=").append(timeofEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", tradingVenue=").append(tradingVenue());
        builder.append(", matchedTime=").append(matchedTime());
        builder.append(", ringSession=").append(ringSession());
        TradeCancelFlag tradeCancelFlag = tradeCancelFlag();
        if (tradeCancelFlag == null) {
            builder.append(", tradeCancelFlag=").append(tradeCancelFlagRaw());
        }
        else {
            builder.append(", tradeCancelFlag=").append(tradeCancelFlag.name());
        }
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        TradeAtReferencePriceType tradeAtReferencePriceType = tradeAtReferencePriceType();
        if (tradeAtReferencePriceType == null) {
            builder.append(", tradeAtReferencePriceType=").append(tradeAtReferencePriceTypeRaw());
        }
        else {
            builder.append(", tradeAtReferencePriceType=").append(tradeAtReferencePriceType.name());
        }
        SubTypeOfTrade subTypeOfTrade = subTypeOfTrade();
        if (subTypeOfTrade == null) {
            builder.append(", subTypeOfTrade=").append(subTypeOfTradeRaw());
        }
        else {
            builder.append(", subTypeOfTrade=").append(subTypeOfTrade.name());
        }
        builder.append(", remainingRecords=").append(remainingRecords());
        builder.append(", recordCount=").append(recordCount());
        builder.append(", strategyLegCount=").append(strategyLegCount());
        builder.append(", tradeLegs=[");
        TradeLegsList entries = tradeLegs();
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
