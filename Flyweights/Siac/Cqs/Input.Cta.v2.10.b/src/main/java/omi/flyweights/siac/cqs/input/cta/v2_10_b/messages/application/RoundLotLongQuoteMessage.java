package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.ClearPriorOddLotQuotes;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.FinraBboIndicator;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.MarketCondition;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.QuoteCondition;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.RetailInterestIndicator;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.SettlementCondition;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidLongQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotBidLongQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferLongQuoteAppendageEntry;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferLongQuoteAppendageList;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.TextView;

/**
 * Represents the RoundLotLongQuoteMessage message from the Input protocol.
 *
 * <p>
 * Reports round lot quotes for a symbol using Long Quote format. May be used by FINRA ADF for round lot quotes when no FINRA BBO exists or no FINRA BBO change. Odd lot bids and/or offers can be included via optional Odd Lot Long Quote Appendages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RoundLotLongQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Round Lot Long Quote Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 55;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 11;

    /**
     * Where {@link #roundLotBidPrice()} starts, from the message's start.
     */
    public static final int ROUND_LOT_BID_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #roundLotBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ROUND_LOT_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #roundLotBidSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_BID_SIZE_OFFSET = 20;

    /**
     * Where {@link #roundLotOfferPrice()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFER_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #roundLotOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ROUND_LOT_OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #roundLotOfferSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFER_SIZE_OFFSET = 32;

    /**
     * Where {@link #retailInterestIndicator()} starts, from the message's start.
     */
    public static final int RETAIL_INTEREST_INDICATOR_OFFSET = 36;

    /**
     * Where {@link #settlementCondition()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CONDITION_OFFSET = 37;

    /**
     * Where {@link #marketCondition()} starts, from the message's start.
     */
    public static final int MARKET_CONDITION_OFFSET = 38;

    /**
     * Where {@link #finraMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_MARKET_MAKER_ID_OFFSET = 39;

    /**
     * Where {@link #finraBboIndicator()} starts, from the message's start.
     */
    public static final int FINRA_BBO_INDICATOR_OFFSET = 43;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 44;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 48;

    /**
     * Where {@link #clearPriorOddLotQuotes()} starts, from the message's start.
     */
    public static final int CLEAR_PRIOR_ODD_LOT_QUOTES_OFFSET = 52;

    /**
     * Where {@link #countOfOddLotBidAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_BID_APPENDAGES_OFFSET = 53;

    /**
     * Where {@link #countOfOddLotOfferAppendages()} starts, from the message's start.
     */
    public static final int COUNT_OF_ODD_LOT_OFFER_APPENDAGES_OFFSET = 54;

    /**
     * Where {@link #oddLotBidLongQuoteAppendage()} starts, from the message's start.
     */
    public static final int ODD_LOT_BID_LONG_QUOTE_APPENDAGE_OFFSET = 55;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView finraMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    private final OddLotBidLongQuoteAppendageList oddLotBidLongQuoteAppendageList = new OddLotBidLongQuoteAppendageList();

    private final OddLotOfferLongQuoteAppendageList oddLotOfferLongQuoteAppendageList = new OddLotOfferLongQuoteAppendageList();

    private int oddLotBidLongQuoteAppendageStart;

    private int oddLotBidLongQuoteAppendageCount;

    private int oddLotBidLongQuoteAppendageStride;

    private int oddLotBidLongQuoteAppendageEnd;

    private int oddLotOfferLongQuoteAppendageStart;

    private int oddLotOfferLongQuoteAppendageCount;

    private int oddLotOfferLongQuoteAppendageStride;

    private int oddLotOfferLongQuoteAppendageEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RoundLotLongQuoteMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = ODD_LOT_BID_LONG_QUOTE_APPENDAGE_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotBidAppendages();
        stride = OddLotBidLongQuoteAppendageEntry.BYTE_LENGTH;
        oddLotBidLongQuoteAppendageStart = (int) at;
        oddLotBidLongQuoteAppendageCount = (int) count;
        oddLotBidLongQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotBidLongQuoteAppendageEnd = (int) at;

        at = oddLotBidLongQuoteAppendageEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = countOfOddLotOfferAppendages();
        stride = OddLotOfferLongQuoteAppendageEntry.BYTE_LENGTH;
        oddLotOfferLongQuoteAppendageStart = (int) at;
        oddLotOfferLongQuoteAppendageCount = (int) count;
        oddLotOfferLongQuoteAppendageStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotOfferLongQuoteAppendageEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes a particular condition applicable to the quote. Used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Denotes a particular condition applicable to the quote. Used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Round Lot bid price. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of ROUND_LOT_BID_PRICE_DECIMALS
     */
    public long roundLotBidPrice() {
        return Codec.getLongBE(buffer, offset + ROUND_LOT_BID_PRICE_OFFSET);
    }

    /**
     * Round Lot bid size in shares
     *
     * @return the value
     */
    public long roundLotBidSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Round Lot offer price. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of ROUND_LOT_OFFER_PRICE_DECIMALS
     */
    public long roundLotOfferPrice() {
        return Codec.getLongBE(buffer, offset + ROUND_LOT_OFFER_PRICE_OFFSET);
    }

    /**
     * Round Lot offer size in shares
     *
     * @return the value
     */
    public long roundLotOfferSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies Retail Price Improvement (RPI) interest priced better than the Protected BBO
     *
     * @return the value, or null when the protocol declares none for {@link #retailInterestIndicatorRaw()}
     */
    public RetailInterestIndicator retailInterestIndicator() {
        return RetailInterestIndicator.get(retailInterestIndicatorRaw());
    }

    /**
     * Identifies Retail Price Improvement (RPI) interest priced better than the Protected BBO
     *
     * @return the value as it was sent
     */
    public char retailInterestIndicatorRaw() {
        return (char) (buffer.getByte(offset + RETAIL_INTEREST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the settlement condition for a security
     *
     * @return the value, or null when the protocol declares none for {@link #settlementConditionRaw()}
     */
    public SettlementCondition settlementCondition() {
        return SettlementCondition.get(settlementConditionRaw());
    }

    /**
     * Identifies the settlement condition for a security
     *
     * @return the value as it was sent
     */
    public char settlementConditionRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Identifies the market condition of a quote for a security (Normal, Crossed, or Locked)
     *
     * @return the value, or null when the protocol declares none for {@link #marketConditionRaw()}
     */
    public MarketCondition marketCondition() {
        return MarketCondition.get(marketConditionRaw());
    }

    /**
     * Identifies the market condition of a quote for a security (Normal, Crossed, or Locked)
     *
     * @return the value as it was sent
     */
    public char marketConditionRaw() {
        return (char) (buffer.getByte(offset + MARKET_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * FINRA Market Maker ID of the quoting participant on FINRA's Alternative Display Facility, or the FINRA ADF Identifier FNRA. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView finraMarketMakerId() {
        return finraMarketMakerIdView.wrap(buffer, offset + FINRA_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * FINRA Market Maker ID of the quoting participant on FINRA's Alternative Display Facility, or the FINRA ADF Identifier FNRA. Left justified, space-filled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long finraMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + FINRA_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * For FINRA ADF, represents the FINRA BBO state of the FINRA ADF quote
     *
     * @return the value, or null when the protocol declares none for {@link #finraBboIndicatorRaw()}
     */
    public FinraBboIndicator finraBboIndicator() {
        return FinraBboIndicator.get(finraBboIndicatorRaw());
    }

    /**
     * For FINRA ADF, represents the FINRA BBO state of the FINRA ADF quote
     *
     * @return the value as it was sent
     */
    public char finraBboIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINRA_BBO_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of seconds since Unix epoch 1/1/1970 00:00:00 UTC
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     *
     * @return the value, or null when the protocol declares none for {@link #clearPriorOddLotQuotesRaw()}
     */
    public ClearPriorOddLotQuotes clearPriorOddLotQuotes() {
        return ClearPriorOddLotQuotes.get(clearPriorOddLotQuotesRaw());
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     *
     * @return the value as it was sent
     */
    public char clearPriorOddLotQuotesRaw() {
        return (char) (buffer.getByte(offset + CLEAR_PRIOR_ODD_LOT_QUOTES_OFFSET) & 0xFF);
    }

    /**
     * Number of odd lot bid appendages on a quote message. Optional set to zero. Bid appendages are populated before any offer appendage
     *
     * @return the value
     */
    public short countOfOddLotBidAppendages() {
        return (short) (buffer.getByte(offset + COUNT_OF_ODD_LOT_BID_APPENDAGES_OFFSET) & 0xFF);
    }

    /**
     * Number of odd lot offer appendages on a quote message. Optional set to zero. Offer appendages are populated after any odd lot bid appendages
     *
     * @return the value
     */
    public short countOfOddLotOfferAppendages() {
        return (short) (buffer.getByte(offset + COUNT_OF_ODD_LOT_OFFER_APPENDAGES_OFFSET) & 0xFF);
    }

    /**
     * Repeating Odd Lot Long Quote Appendage for the bid side
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotBidAppendages()} counts
     */
    public OddLotBidLongQuoteAppendageList oddLotBidLongQuoteAppendage() {
        return oddLotBidLongQuoteAppendageList.wrap(buffer, offset + oddLotBidLongQuoteAppendageStart, oddLotBidLongQuoteAppendageCount);
    }

    /**
     * Repeating Odd Lot Long Quote Appendage for the offer side
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #countOfOddLotOfferAppendages()} counts
     */
    public OddLotOfferLongQuoteAppendageList oddLotOfferLongQuoteAppendage() {
        return oddLotOfferLongQuoteAppendageList.wrap(buffer, offset + oddLotOfferLongQuoteAppendageStart, oddLotOfferLongQuoteAppendageCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", roundLotBidPrice=").append(Long.toUnsignedString(roundLotBidPrice()));
        builder.append(", roundLotBidSize=").append(roundLotBidSize());
        builder.append(", roundLotOfferPrice=").append(Long.toUnsignedString(roundLotOfferPrice()));
        builder.append(", roundLotOfferSize=").append(roundLotOfferSize());
        RetailInterestIndicator retailInterestIndicator = retailInterestIndicator();
        if (retailInterestIndicator == null) {
            builder.append(", retailInterestIndicator=").append(retailInterestIndicatorRaw());
        }
        else {
            builder.append(", retailInterestIndicator=").append(retailInterestIndicator.name());
        }
        SettlementCondition settlementCondition = settlementCondition();
        if (settlementCondition == null) {
            builder.append(", settlementCondition=").append(settlementConditionRaw());
        }
        else {
            builder.append(", settlementCondition=").append(settlementCondition.name());
        }
        MarketCondition marketCondition = marketCondition();
        if (marketCondition == null) {
            builder.append(", marketCondition=").append(marketConditionRaw());
        }
        else {
            builder.append(", marketCondition=").append(marketCondition.name());
        }
        builder.append(", finraMarketMakerId=").append(finraMarketMakerId());
        FinraBboIndicator finraBboIndicator = finraBboIndicator();
        if (finraBboIndicator == null) {
            builder.append(", finraBboIndicator=").append(finraBboIndicatorRaw());
        }
        else {
            builder.append(", finraBboIndicator=").append(finraBboIndicator.name());
        }
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        ClearPriorOddLotQuotes clearPriorOddLotQuotes = clearPriorOddLotQuotes();
        if (clearPriorOddLotQuotes == null) {
            builder.append(", clearPriorOddLotQuotes=").append(clearPriorOddLotQuotesRaw());
        }
        else {
            builder.append(", clearPriorOddLotQuotes=").append(clearPriorOddLotQuotes.name());
        }
        builder.append(", countOfOddLotBidAppendages=").append(countOfOddLotBidAppendages());
        builder.append(", countOfOddLotOfferAppendages=").append(countOfOddLotOfferAppendages());
        builder.append(", oddLotBidLongQuoteAppendage=[");
        OddLotBidLongQuoteAppendageList entries = oddLotBidLongQuoteAppendage();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oddLotOfferLongQuoteAppendage=[");
        OddLotOfferLongQuoteAppendageList entries1 = oddLotOfferLongQuoteAppendage();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
