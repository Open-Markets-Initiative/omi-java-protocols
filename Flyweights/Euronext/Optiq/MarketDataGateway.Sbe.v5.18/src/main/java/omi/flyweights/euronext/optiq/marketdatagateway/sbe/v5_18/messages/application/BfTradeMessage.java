package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.enums.MmtTradingMode;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.TextView;

/**
 * Represents the BfTradeMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * BFTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BfTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bf Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 148;

    /**
     * Where {@link #mdSeqNumOptional()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #mifidTransactionId()} starts, from the message's start.
     */
    public static final int MIFID_TRANSACTION_ID_OFFSET = 13;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 65;

    /**
     * Where {@link #bidOfferDateTime()} starts, from the message's start.
     */
    public static final int BID_OFFER_DATE_TIME_OFFSET = 73;

    /**
     * Where {@link #mmtModificationIndicator()} starts, from the message's start.
     */
    public static final int MMT_MODIFICATION_INDICATOR_OFFSET = 81;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 85;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 93;

    /**
     * Where {@link #offerPrice()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_OFFSET = 101;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 109;

    /**
     * Where {@link #mmtAgencyCrossTradeIndicator()} starts, from the message's start.
     */
    public static final int MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET = 117;

    /**
     * Where {@link #mmtBenchmarkIndicator()} starts, from the message's start.
     */
    public static final int MMT_BENCHMARK_INDICATOR_OFFSET = 121;

    /**
     * Where {@link #mmtSpecialDividendIndicator()} starts, from the message's start.
     */
    public static final int MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET = 125;

    /**
     * Where {@link #mmtTradingMode()} starts, from the message's start.
     */
    public static final int MMT_TRADING_MODE_OFFSET = 129;

    /**
     * Where {@link #mifidPriceNotation()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_NOTATION_OFFSET = 130;

    /**
     * Where {@link #quantityNotation()} starts, from the message's start.
     */
    public static final int QUANTITY_NOTATION_OFFSET = 134;

    /**
     * Where {@link #notionalAmountTraded()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_TRADED_OFFSET = 137;

    /**
     * Where {@link #tradingCurrencyOptional()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OPTIONAL_OFFSET = 145;

    private final TextView mifidTransactionIdView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView mmtModificationIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtAgencyCrossTradeIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtBenchmarkIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mmtSpecialDividendIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mifidPriceNotationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView quantityNotationView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView tradingCurrencyOptionalView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BfTradeMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNumOptional() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OPTIONAL_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * miFIDTransactionID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidTransactionId() {
        return mifidTransactionIdView.wrap(buffer, offset + MIFID_TRANSACTION_ID_OFFSET);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * bidOfferDateTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bidOfferDateTime() {
        return Codec.getLongLE(buffer, offset + BID_OFFER_DATE_TIME_OFFSET);
    }

    /**
     * mMTModificationIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtModificationIndicator() {
        return mmtModificationIndicatorView.wrap(buffer, offset + MMT_MODIFICATION_INDICATOR_OFFSET);
    }

    /**
     * mMTModificationIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtModificationIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_MODIFICATION_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * price
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * bidPrice
     *
     * @return the value
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * offerPrice
     *
     * @return the value
     */
    public long offerPrice() {
        return Codec.getLongLE(buffer, offset + OFFER_PRICE_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * mMTAgencyCrossTradeIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtAgencyCrossTradeIndicator() {
        return mmtAgencyCrossTradeIndicatorView.wrap(buffer, offset + MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET);
    }

    /**
     * mMTAgencyCrossTradeIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtAgencyCrossTradeIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTBenchmarkIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtBenchmarkIndicator() {
        return mmtBenchmarkIndicatorView.wrap(buffer, offset + MMT_BENCHMARK_INDICATOR_OFFSET);
    }

    /**
     * mMTBenchmarkIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtBenchmarkIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_BENCHMARK_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTSpecialDividendIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtSpecialDividendIndicator() {
        return mmtSpecialDividendIndicatorView.wrap(buffer, offset + MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET);
    }

    /**
     * mMTSpecialDividendIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtSpecialDividendIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mMTTradingMode
     *
     * @return the value, or null when the protocol declares none for {@link #mmtTradingModeRaw()}
     */
    public MmtTradingMode mmtTradingMode() {
        return MmtTradingMode.get(mmtTradingModeRaw());
    }

    /**
     * mMTTradingMode
     *
     * @return the value as it was sent
     */
    public char mmtTradingModeRaw() {
        return (char) (buffer.getByte(offset + MMT_TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * mifidPriceNotation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidPriceNotation() {
        return mifidPriceNotationView.wrap(buffer, offset + MIFID_PRICE_NOTATION_OFFSET);
    }

    /**
     * mifidPriceNotation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidPriceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * quantityNotation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityNotation() {
        return quantityNotationView.wrap(buffer, offset + QUANTITY_NOTATION_OFFSET);
    }

    /**
     * quantityNotation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quantityNotationRaw() {
        return Codec.getUnsigned3BE(buffer, offset + QUANTITY_NOTATION_OFFSET);
    }

    /**
     * notionalAmountTraded
     *
     * @return the value
     */
    public long notionalAmountTraded() {
        return Codec.getLongLE(buffer, offset + NOTIONAL_AMOUNT_TRADED_OFFSET);
    }

    /**
     * tradingCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrencyOptional() {
        return tradingCurrencyOptionalView.wrap(buffer, offset + TRADING_CURRENCY_OPTIONAL_OFFSET);
    }

    /**
     * tradingCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyOptionalRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNumOptional=").append(Long.toUnsignedString(mdSeqNumOptional()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", mifidTransactionId=").append(mifidTransactionId());
        builder.append(", eventTime=").append(eventTime());
        builder.append(", bidOfferDateTime=").append(bidOfferDateTime());
        builder.append(", mmtModificationIndicator=").append(mmtModificationIndicator());
        builder.append(", price=").append(price());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", offerPrice=").append(offerPrice());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", mmtAgencyCrossTradeIndicator=").append(mmtAgencyCrossTradeIndicator());
        builder.append(", mmtBenchmarkIndicator=").append(mmtBenchmarkIndicator());
        builder.append(", mmtSpecialDividendIndicator=").append(mmtSpecialDividendIndicator());
        MmtTradingMode mmtTradingMode = mmtTradingMode();
        if (mmtTradingMode == null) {
            builder.append(", mmtTradingMode=").append(mmtTradingModeRaw());
        }
        else {
            builder.append(", mmtTradingMode=").append(mmtTradingMode.name());
        }
        builder.append(", mifidPriceNotation=").append(mifidPriceNotation());
        builder.append(", quantityNotation=").append(quantityNotation());
        builder.append(", notionalAmountTraded=").append(notionalAmountTraded());
        builder.append(", tradingCurrencyOptional=").append(tradingCurrencyOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
