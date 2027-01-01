package omi.flyweights.siac.cqs.input.cta.v2_9_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_9_b.enums.InstrumentType;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.enums.MarketCondition;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.enums.QuoteCondition;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.enums.RetailInterestIndicator;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.enums.SettlementCondition;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.types.Message;
import omi.flyweights.siac.cqs.input.cta.v2_9_b.types.TextView;

/**
 * Represents the SpecialLongQuoteMessage message from the Input protocol.
 *
 * <p>
 * Used only by FINRA ADF for CTA eligible Equity, Local Issue or Bond to identify the FINRA Best Bid and Best Offer at the Bid and/or Offer side. Will be discontinued in favor of Round Lot FINRA ADF Quote.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpecialLongQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Special Long Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 12;

    /**
     * Where {@link #securityStatusIndicator()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_INDICATOR_OFFSET = 13;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 22;

    /**
     * Where {@link #offerPrice()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #offerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #offerSize()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_OFFSET = 34;

    /**
     * Where {@link #retailInterestIndicator()} starts, from the message's start.
     */
    public static final int RETAIL_INTEREST_INDICATOR_OFFSET = 38;

    /**
     * Where {@link #settlementCondition()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CONDITION_OFFSET = 39;

    /**
     * Where {@link #marketCondition()} starts, from the message's start.
     */
    public static final int MARKET_CONDITION_OFFSET = 40;

    /**
     * Where {@link #finraMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_MARKET_MAKER_ID_OFFSET = 41;

    /**
     * Where {@link #finraBestBidQuoteCondition()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_QUOTE_CONDITION_OFFSET = 45;

    /**
     * Where {@link #finraBestBidPrice()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #finraBestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FINRA_BEST_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #finraBestBidSize()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_SIZE_OFFSET = 54;

    /**
     * Where {@link #finraBestBidMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET = 58;

    /**
     * Where {@link #finraBestOfferQuoteCondition()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_QUOTE_CONDITION_OFFSET = 62;

    /**
     * Where {@link #finraBestOfferPrice()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_PRICE_OFFSET = 63;

    /**
     * The decimal places of {@link #finraBestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FINRA_BEST_OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #finraBestOfferSize()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_SIZE_OFFSET = 71;

    /**
     * Where {@link #finraBestOfferMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET = 75;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 79;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 83;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 87;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView finraMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView finraBestBidMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView finraBestOfferMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpecialLongQuoteMessage() {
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
     * Identifies the instrument type relevant to the quote
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the quote
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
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
     * Security Status Indicator codes in input Quote messages are not supported by CQS. Must be Space
     *
     * @return the character
     */
    public char securityStatusIndicator() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Bid price. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Bid size in shares
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Offer price. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_DECIMALS
     */
    public long offerPrice() {
        return Codec.getLongBE(buffer, offset + OFFER_PRICE_OFFSET);
    }

    /**
     * Offer size in shares
     *
     * @return the value
     */
    public long offerSize() {
        return Codec.getIntBE(buffer, offset + OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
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
     * FINRA ADF provided Quote Condition associated with the FINRA Best Bid Price. Space-filled when not applicable
     *
     * @return the character
     */
    public char finraBestBidQuoteCondition() {
        return (char) (buffer.getByte(offset + FINRA_BEST_BID_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * FINRA ADF provided Best Bid Price that is the FINRA Best Bid (FBBO). Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of FINRA_BEST_BID_PRICE_DECIMALS
     */
    public long finraBestBidPrice() {
        return Codec.getLongBE(buffer, offset + FINRA_BEST_BID_PRICE_OFFSET);
    }

    /**
     * FINRA ADF provided Best Bid Size in shares. Optional set to zero
     *
     * @return the value
     */
    public long finraBestBidSize() {
        return Codec.getIntBE(buffer, offset + FINRA_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Bid (FBBO). Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView finraBestBidMarketMakerId() {
        return finraBestBidMarketMakerIdView.wrap(buffer, offset + FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Bid (FBBO). Left justified, space-filled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long finraBestBidMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * FINRA ADF provided Quote Condition associated with the FINRA Best Offer Price. Space-filled when not applicable
     *
     * @return the character
     */
    public char finraBestOfferQuoteCondition() {
        return (char) (buffer.getByte(offset + FINRA_BEST_OFFER_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * FINRA ADF provided Best Offer Price that is the FINRA Best Offer (FBBO). Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of FINRA_BEST_OFFER_PRICE_DECIMALS
     */
    public long finraBestOfferPrice() {
        return Codec.getLongBE(buffer, offset + FINRA_BEST_OFFER_PRICE_OFFSET);
    }

    /**
     * FINRA ADF provided Best Offer Size in shares. Optional set to zero
     *
     * @return the value
     */
    public long finraBestOfferSize() {
        return Codec.getIntBE(buffer, offset + FINRA_BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Offer (FBBO). Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView finraBestOfferMarketMakerId() {
        return finraBestOfferMarketMakerIdView.wrap(buffer, offset + FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * FINRA ADF provided Market Maker ID that had the FINRA Best Offer (FBBO). Left justified, space-filled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long finraBestOfferMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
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
     * Identifies whether or not a Short Sale Restriction is in effect
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionIndicatorRaw()}
     */
    public ShortSaleRestrictionIndicator shortSaleRestrictionIndicator() {
        return ShortSaleRestrictionIndicator.get(shortSaleRestrictionIndicatorRaw());
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect
     *
     * @return the value as it was sent
     */
    public char shortSaleRestrictionIndicatorRaw() {
        return (char) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", securityStatusIndicator=").append(securityStatusIndicator());
        builder.append(", bidPrice=").append(Long.toUnsignedString(bidPrice()));
        builder.append(", bidSize=").append(bidSize());
        builder.append(", offerPrice=").append(Long.toUnsignedString(offerPrice()));
        builder.append(", offerSize=").append(offerSize());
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
        builder.append(", finraBestBidQuoteCondition=").append(finraBestBidQuoteCondition());
        builder.append(", finraBestBidPrice=").append(Long.toUnsignedString(finraBestBidPrice()));
        builder.append(", finraBestBidSize=").append(finraBestBidSize());
        builder.append(", finraBestBidMarketMakerId=").append(finraBestBidMarketMakerId());
        builder.append(", finraBestOfferQuoteCondition=").append(finraBestOfferQuoteCondition());
        builder.append(", finraBestOfferPrice=").append(Long.toUnsignedString(finraBestOfferPrice()));
        builder.append(", finraBestOfferSize=").append(finraBestOfferSize());
        builder.append(", finraBestOfferMarketMakerId=").append(finraBestOfferMarketMakerId());
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        ShortSaleRestrictionIndicator shortSaleRestrictionIndicator = shortSaleRestrictionIndicator();
        if (shortSaleRestrictionIndicator == null) {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicatorRaw());
        }
        else {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
