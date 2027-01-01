package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.AskPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.BidPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.ExpiryMonthCode;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.HighPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.LastPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.LowPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.NetChangeFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.NetChangeSign;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.OpenPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.ReferencePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.StrikePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.Tick;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.TypeOfOptions;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.TextView;

/**
 * Represents the OptionSummaryMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Option Summary
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 116;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #expiryMonthCode()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_CODE_OFFSET = 7;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 9;

    /**
     * Where {@link #strikePriceFractionIndicator()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_FRACTION_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 17;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 19;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 21;

    /**
     * Where {@link #bidPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int BID_PRICE_FRACTION_INDICATOR_OFFSET = 27;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 28;

    /**
     * The codes the last character of {@link #bidSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String BID_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of BID_SIZE_CODES raises the digits before it by.
     */
    private static final long[] BID_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 33;

    /**
     * Where {@link #askPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int ASK_PRICE_FRACTION_INDICATOR_OFFSET = 39;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 40;

    /**
     * The codes the last character of {@link #askSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String ASK_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of ASK_SIZE_CODES raises the digits before it by.
     */
    private static final long[] ASK_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 45;

    /**
     * Where {@link #lastPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int LAST_PRICE_FRACTION_INDICATOR_OFFSET = 51;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 52;

    /**
     * The codes the last character of {@link #openInterest()} may be, each raising the digits before it by a power of ten.
     */
    public static final String OPEN_INTEREST_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of OPEN_INTEREST_CODES raises the digits before it by.
     */
    private static final long[] OPEN_INTEREST_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #tick()} starts, from the message's start.
     */
    public static final int TICK_OFFSET = 59;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 60;

    /**
     * The codes the last character of {@link #volume()} may be, each raising the digits before it by a power of ten.
     */
    public static final String VOLUME_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of VOLUME_CODES raises the digits before it by.
     */
    private static final long[] VOLUME_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #netChangeSign()} starts, from the message's start.
     */
    public static final int NET_CHANGE_SIGN_OFFSET = 68;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 69;

    /**
     * Where {@link #netChangeFractionIndicator()} starts, from the message's start.
     */
    public static final int NET_CHANGE_FRACTION_INDICATOR_OFFSET = 75;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 76;

    /**
     * Where {@link #openPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_FRACTION_INDICATOR_OFFSET = 82;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 83;

    /**
     * Where {@link #highPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_FRACTION_INDICATOR_OFFSET = 89;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 90;

    /**
     * Where {@link #lowPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int LOW_PRICE_FRACTION_INDICATOR_OFFSET = 96;

    /**
     * Where {@link #typeOfMarket()} starts, from the message's start.
     */
    public static final int TYPE_OF_MARKET_OFFSET = 97;

    /**
     * Where {@link #typeOfOptions()} starts, from the message's start.
     */
    public static final int TYPE_OF_OPTIONS_OFFSET = 98;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 99;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 109;

    /**
     * Where {@link #referencePriceFractionIndicator()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_FRACTION_INDICATOR_OFFSET = 115;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionSummaryMessage() {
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
     * Q by default
     *
     * @return the character
     */
    public char exchangeId() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Root of the instrument group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Root of the instrument group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Delivery month for the contract
     *
     * @return the value, or null when the protocol declares none for {@link #expiryMonthCodeRaw()}
     */
    public ExpiryMonthCode expiryMonthCode() {
        return ExpiryMonthCode.get(expiryMonthCodeRaw());
    }

    /**
     * Delivery month for the contract
     *
     * @return the value as it was sent
     */
    public char expiryMonthCodeRaw() {
        return (char) (buffer.getByte(offset + EXPIRY_MONTH_CODE_OFFSET) & 0xFF);
    }

    /**
     * Strike Price of the option in full
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long strikePrice() {
        return Codec.getDigits(buffer, offset + STRIKE_PRICE_OFFSET, 7);
    }

    /**
     * Defines the number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #strikePriceFractionIndicatorRaw()}
     */
    public StrikePriceFractionIndicator strikePriceFractionIndicator() {
        return StrikePriceFractionIndicator.get(strikePriceFractionIndicatorRaw());
    }

    /**
     * Defines the number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char strikePriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + STRIKE_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Expiration year of the leg of the Complex Order Instrument expiring first. Format is YY.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expiryYear() {
        return Codec.getDigits(buffer, offset + EXPIRY_YEAR_OFFSET, 2);
    }

    /**
     * Expiry day of the leg of the Complex Order Instrument expiring first
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expiryDay() {
        return Codec.getDigits(buffer, offset + EXPIRY_DAY_OFFSET, 2);
    }

    /**
     * Bid price for the option series
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPrice() {
        return Codec.getDigits(buffer, offset + BID_PRICE_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #bidPriceFractionIndicatorRaw()}
     */
    public BidPriceFractionIndicator bidPriceFractionIndicator() {
        return BidPriceFractionIndicator.get(bidPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char bidPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + BID_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of option contracts represented by the Bid Price
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long bidSize() {
        return Codec.getIndicated(buffer, offset + BID_SIZE_OFFSET, 5, BID_SIZE_CODES, BID_SIZE_SCALES);
    }

    /**
     * Ask price for the option series
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPrice() {
        return Codec.getDigits(buffer, offset + ASK_PRICE_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions.
     *
     * @return the value, or null when the protocol declares none for {@link #askPriceFractionIndicatorRaw()}
     */
    public AskPriceFractionIndicator askPriceFractionIndicator() {
        return AskPriceFractionIndicator.get(askPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions.
     *
     * @return the value as it was sent
     */
    public char askPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + ASK_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of option contracts represented by the Ask Price
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long askSize() {
        return Codec.getIndicated(buffer, offset + ASK_SIZE_OFFSET, 5, ASK_SIZE_CODES, ASK_SIZE_SCALES);
    }

    /**
     * Closing or most recent trade price
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastPrice() {
        return Codec.getDigits(buffer, offset + LAST_PRICE_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #lastPriceFractionIndicatorRaw()}
     */
    public LastPriceFractionIndicator lastPriceFractionIndicator() {
        return LastPriceFractionIndicator.get(lastPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char lastPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + LAST_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Contains the outstanding number of contracts in the series
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long openInterest() {
        return Codec.getIndicated(buffer, offset + OPEN_INTEREST_OFFSET, 7, OPEN_INTEREST_CODES, OPEN_INTEREST_SCALES);
    }

    /**
     * Determined by the difference between last price and the previous different trade price
     *
     * @return the value, or null when the protocol declares none for {@link #tickRaw()}
     */
    public Tick tick() {
        return Tick.get(tickRaw());
    }

    /**
     * Determined by the difference between last price and the previous different trade price
     *
     * @return the value as it was sent
     */
    public char tickRaw() {
        return (char) (buffer.getByte(offset + TICK_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts for the trade
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long volume() {
        return Codec.getIndicated(buffer, offset + VOLUME_OFFSET, 8, VOLUME_CODES, VOLUME_SCALES);
    }

    /**
     * For the net change field
     *
     * @return the value, or null when the protocol declares none for {@link #netChangeSignRaw()}
     */
    public NetChangeSign netChangeSign() {
        return NetChangeSign.get(netChangeSignRaw());
    }

    /**
     * For the net change field
     *
     * @return the value as it was sent
     */
    public char netChangeSignRaw() {
        return (char) (buffer.getByte(offset + NET_CHANGE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Net change equals last trade price minus previous close
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long netChange() {
        return Codec.getDigits(buffer, offset + NET_CHANGE_OFFSET, 6);
    }

    /**
     * Fraction indicator for the net change price
     *
     * @return the value, or null when the protocol declares none for {@link #netChangeFractionIndicatorRaw()}
     */
    public NetChangeFractionIndicator netChangeFractionIndicator() {
        return NetChangeFractionIndicator.get(netChangeFractionIndicatorRaw());
    }

    /**
     * Fraction indicator for the net change price
     *
     * @return the value as it was sent
     */
    public char netChangeFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + NET_CHANGE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Price of the first trade of the day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long openPrice() {
        return Codec.getDigits(buffer, offset + OPEN_PRICE_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #openPriceFractionIndicatorRaw()}
     */
    public OpenPriceFractionIndicator openPriceFractionIndicator() {
        return OpenPriceFractionIndicator.get(openPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char openPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Highest trade price of the day or current high price if sent after a cancellation
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long highPrice() {
        return Codec.getDigits(buffer, offset + HIGH_PRICE_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #highPriceFractionIndicatorRaw()}
     */
    public HighPriceFractionIndicator highPriceFractionIndicator() {
        return HighPriceFractionIndicator.get(highPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char highPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + HIGH_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Lowest trade price of the day or current low price if sent after a cancellation
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowPrice() {
        return Codec.getDigits(buffer, offset + LOW_PRICE_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #lowPriceFractionIndicatorRaw()}
     */
    public LowPriceFractionIndicator lowPriceFractionIndicator() {
        return LowPriceFractionIndicator.get(lowPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char lowPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + LOW_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Type Of Market
     *
     * @return the character
     */
    public char typeOfMarket() {
        return (char) (buffer.getByte(offset + TYPE_OF_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Type Of Options
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfOptionsRaw()}
     */
    public TypeOfOptions typeOfOptions() {
        return TypeOfOptions.get(typeOfOptionsRaw());
    }

    /**
     * Type Of Options
     *
     * @return the value as it was sent
     */
    public char typeOfOptionsRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_OPTIONS_OFFSET) & 0xFF);
    }

    /**
     * Symbol root for the underlying security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Reference Price of the Option
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long referencePrice() {
        return Codec.getDigits(buffer, offset + REFERENCE_PRICE_OFFSET, 6);
    }

    /**
     * Number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceFractionIndicatorRaw()}
     */
    public ReferencePriceFractionIndicator referencePriceFractionIndicator() {
        return ReferencePriceFractionIndicator.get(referencePriceFractionIndicatorRaw());
    }

    /**
     * Number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char referencePriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", rootSymbol=").append(rootSymbol());
        ExpiryMonthCode expiryMonthCode = expiryMonthCode();
        if (expiryMonthCode == null) {
            builder.append(", expiryMonthCode=").append(expiryMonthCodeRaw());
        }
        else {
            builder.append(", expiryMonthCode=").append(expiryMonthCode.name());
        }
        builder.append(", strikePrice=");
        Codec.appendText(builder, buffer, offset + STRIKE_PRICE_OFFSET, 7);
        StrikePriceFractionIndicator strikePriceFractionIndicator = strikePriceFractionIndicator();
        if (strikePriceFractionIndicator == null) {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicatorRaw());
        }
        else {
            builder.append(", strikePriceFractionIndicator=").append(strikePriceFractionIndicator.name());
        }
        builder.append(", expiryYear=");
        Codec.appendText(builder, buffer, offset + EXPIRY_YEAR_OFFSET, 2);
        builder.append(", expiryDay=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DAY_OFFSET, 2);
        builder.append(", bidPrice=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_OFFSET, 6);
        BidPriceFractionIndicator bidPriceFractionIndicator = bidPriceFractionIndicator();
        if (bidPriceFractionIndicator == null) {
            builder.append(", bidPriceFractionIndicator=").append(bidPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", bidPriceFractionIndicator=").append(bidPriceFractionIndicator.name());
        }
        builder.append(", bidSize=");
        Codec.appendText(builder, buffer, offset + BID_SIZE_OFFSET, 5);
        builder.append(", askPrice=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_OFFSET, 6);
        AskPriceFractionIndicator askPriceFractionIndicator = askPriceFractionIndicator();
        if (askPriceFractionIndicator == null) {
            builder.append(", askPriceFractionIndicator=").append(askPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", askPriceFractionIndicator=").append(askPriceFractionIndicator.name());
        }
        builder.append(", askSize=");
        Codec.appendText(builder, buffer, offset + ASK_SIZE_OFFSET, 5);
        builder.append(", lastPrice=");
        Codec.appendText(builder, buffer, offset + LAST_PRICE_OFFSET, 6);
        LastPriceFractionIndicator lastPriceFractionIndicator = lastPriceFractionIndicator();
        if (lastPriceFractionIndicator == null) {
            builder.append(", lastPriceFractionIndicator=").append(lastPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", lastPriceFractionIndicator=").append(lastPriceFractionIndicator.name());
        }
        builder.append(", openInterest=");
        Codec.appendText(builder, buffer, offset + OPEN_INTEREST_OFFSET, 7);
        Tick tick = tick();
        if (tick == null) {
            builder.append(", tick=").append(tickRaw());
        }
        else {
            builder.append(", tick=").append(tick.name());
        }
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 8);
        NetChangeSign netChangeSign = netChangeSign();
        if (netChangeSign == null) {
            builder.append(", netChangeSign=").append(netChangeSignRaw());
        }
        else {
            builder.append(", netChangeSign=").append(netChangeSign.name());
        }
        builder.append(", netChange=");
        Codec.appendText(builder, buffer, offset + NET_CHANGE_OFFSET, 6);
        NetChangeFractionIndicator netChangeFractionIndicator = netChangeFractionIndicator();
        if (netChangeFractionIndicator == null) {
            builder.append(", netChangeFractionIndicator=").append(netChangeFractionIndicatorRaw());
        }
        else {
            builder.append(", netChangeFractionIndicator=").append(netChangeFractionIndicator.name());
        }
        builder.append(", openPrice=");
        Codec.appendText(builder, buffer, offset + OPEN_PRICE_OFFSET, 6);
        OpenPriceFractionIndicator openPriceFractionIndicator = openPriceFractionIndicator();
        if (openPriceFractionIndicator == null) {
            builder.append(", openPriceFractionIndicator=").append(openPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", openPriceFractionIndicator=").append(openPriceFractionIndicator.name());
        }
        builder.append(", highPrice=");
        Codec.appendText(builder, buffer, offset + HIGH_PRICE_OFFSET, 6);
        HighPriceFractionIndicator highPriceFractionIndicator = highPriceFractionIndicator();
        if (highPriceFractionIndicator == null) {
            builder.append(", highPriceFractionIndicator=").append(highPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", highPriceFractionIndicator=").append(highPriceFractionIndicator.name());
        }
        builder.append(", lowPrice=");
        Codec.appendText(builder, buffer, offset + LOW_PRICE_OFFSET, 6);
        LowPriceFractionIndicator lowPriceFractionIndicator = lowPriceFractionIndicator();
        if (lowPriceFractionIndicator == null) {
            builder.append(", lowPriceFractionIndicator=").append(lowPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", lowPriceFractionIndicator=").append(lowPriceFractionIndicator.name());
        }
        builder.append(", typeOfMarket=").append(typeOfMarket());
        TypeOfOptions typeOfOptions = typeOfOptions();
        if (typeOfOptions == null) {
            builder.append(", typeOfOptions=").append(typeOfOptionsRaw());
        }
        else {
            builder.append(", typeOfOptions=").append(typeOfOptions.name());
        }
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", referencePrice=");
        Codec.appendText(builder, buffer, offset + REFERENCE_PRICE_OFFSET, 6);
        ReferencePriceFractionIndicator referencePriceFractionIndicator = referencePriceFractionIndicator();
        if (referencePriceFractionIndicator == null) {
            builder.append(", referencePriceFractionIndicator=").append(referencePriceFractionIndicatorRaw());
        }
        else {
            builder.append(", referencePriceFractionIndicator=").append(referencePriceFractionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
