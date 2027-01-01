package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.messages.application;

import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums.ExchangeId;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums.FlatPricing;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums.QuoteCondition;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums.SecurityType;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums.TradingAction;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Codec;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Flyweight;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.Message;
import omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.types.TextView;

/**
 * Represents the RefreshQuoteMessage message from the Quote protocol.
 *
 * <p>
 * Sent in response to a Refresh Quote Request, and automatically when there are intraday symbol additions. The same body as a Quote message with the symbol and Cusip appended.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RefreshQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Refresh Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #quoteLinkId()} starts, from the message's start.
     */
    public static final int QUOTE_LINK_ID_OFFSET = 8;

    /**
     * Where {@link #askPriceNumerator()} starts, from the message's start.
     */
    public static final int ASK_PRICE_NUMERATOR_OFFSET = 12;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 16;

    /**
     * Where {@link #bidPriceNumerator()} starts, from the message's start.
     */
    public static final int BID_PRICE_NUMERATOR_OFFSET = 20;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 24;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 28;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 29;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 30;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 31;

    /**
     * Where {@link #flatPricing()} starts, from the message's start.
     */
    public static final int FLAT_PRICING_OFFSET = 32;

    /**
     * Where {@link #tradingAction()} starts, from the message's start.
     */
    public static final int TRADING_ACTION_OFFSET = 33;

    /**
     * Where {@link #fillerAscii()} starts, from the message's start.
     */
    public static final int FILLER_ASCII_OFFSET = 34;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 36;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 58;

    private final TextView fillerAsciiView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView cusipView = new TextView(14, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RefreshQuoteMessage() {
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
     * The numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The quote generation time, in milliseconds since midnight of the same day.
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies a unique quote, allowing quotes to be correlated to the last sale. For future use.
     *
     * @return the value
     */
    public long quoteLinkId() {
        return Codec.getIntBE(buffer, offset + QUOTE_LINK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask price for the quote, scaled by the PriceScaleCode.
     *
     * @return the value
     */
    public long askPriceNumerator() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_NUMERATOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Size of the quote on the ask side, in shares.
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid price for the quote, scaled by the PriceScaleCode.
     *
     * @return the value
     */
    public long bidPriceNumerator() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_NUMERATOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Size of the quote on the bid side, in shares.
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The power of ten that is the common denominator for the price numerators in this message. A price of 27.56 is a numerator of 2756 with a PriceScaleCode of 2.
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * The originating exchange of the quote.
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * The originating exchange of the quote.
     *
     * @return the value as it was sent
     */
    public char exchangeIdRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * The security type for this message.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * The security type for this message.
     *
     * @return the value as it was sent
     */
    public char securityTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The condition of the quote. Nyse Arca will only send quote condition R.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * The condition of the quote. Nyse Arca will only send quote condition R.
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Whether flat pricing or interest pricing is in effect.
     *
     * @return the value, or null when the protocol declares none for {@link #flatPricingRaw()}
     */
    public FlatPricing flatPricing() {
        return FlatPricing.get(flatPricingRaw());
    }

    /**
     * Whether flat pricing or interest pricing is in effect.
     *
     * @return the value as it was sent
     */
    public char flatPricingRaw() {
        return (char) (buffer.getByte(offset + FLAT_PRICING_OFFSET) & 0xFF);
    }

    /**
     * The current state of trading for this bond.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingActionRaw()}
     */
    public TradingAction tradingAction() {
        return TradingAction.get(tradingActionRaw());
    }

    /**
     * The current state of trading for this bond.
     *
     * @return the value as it was sent
     */
    public short tradingActionRaw() {
        return (short) (buffer.getByte(offset + TRADING_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillerAscii() {
        return fillerAsciiView.wrap(buffer, offset + FILLER_ASCII_OFFSET);
    }

    /**
     * Reserved for future use.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerAsciiRaw() {
        return (Codec.getShortBE(buffer, offset + FILLER_ASCII_OFFSET) & 0xFFFFL);
    }

    /**
     * The bond symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The bond Cusip.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", quoteLinkId=").append(quoteLinkId());
        builder.append(", askPriceNumerator=").append(askPriceNumerator());
        builder.append(", askSize=").append(askSize());
        builder.append(", bidPriceNumerator=").append(bidPriceNumerator());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        FlatPricing flatPricing = flatPricing();
        if (flatPricing == null) {
            builder.append(", flatPricing=").append(flatPricingRaw());
        }
        else {
            builder.append(", flatPricing=").append(flatPricing.name());
        }
        TradingAction tradingAction = tradingAction();
        if (tradingAction == null) {
            builder.append(", tradingAction=").append(tradingActionRaw());
        }
        else {
            builder.append(", tradingAction=").append(tradingAction.name());
        }
        builder.append(", fillerAscii=").append(fillerAscii());
        builder.append(", symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
