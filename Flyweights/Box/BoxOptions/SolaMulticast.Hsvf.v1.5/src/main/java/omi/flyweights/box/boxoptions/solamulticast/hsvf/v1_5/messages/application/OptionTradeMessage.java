package omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.ExpiryMonthCode;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.NetChangeFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.NetChangeSign;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.PriceIndicatorMarker;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.StrikePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.enums.TradePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v1_5.types.TextView;

/**
 * Represents the OptionTradeMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Option Trade Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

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
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 21;

    /**
     * The codes the last character of {@link #volume()} may be, each raising the digits before it by a power of ten.
     */
    public static final String VOLUME_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of VOLUME_CODES raises the digits before it by.
     */
    private static final long[] VOLUME_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 29;

    /**
     * Where {@link #tradePriceFractionIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_FRACTION_INDICATOR_OFFSET = 35;

    /**
     * Where {@link #netChangeSign()} starts, from the message's start.
     */
    public static final int NET_CHANGE_SIGN_OFFSET = 36;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 37;

    /**
     * Where {@link #netChangeFractionIndicator()} starts, from the message's start.
     */
    public static final int NET_CHANGE_FRACTION_INDICATOR_OFFSET = 43;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 50;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 56;

    /**
     * The codes the last character of {@link #openInterest()} may be, each raising the digits before it by a power of ten.
     */
    public static final String OPEN_INTEREST_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of OPEN_INTEREST_CODES raises the digits before it by.
     */
    private static final long[] OPEN_INTEREST_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #priceIndicatorMarker()} starts, from the message's start.
     */
    public static final int PRICE_INDICATOR_MARKER_OFFSET = 64;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionTradeMessage() {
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
     * Number of contracts for the trade
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long volume() {
        return Codec.getIndicated(buffer, offset + VOLUME_OFFSET, 8, VOLUME_CODES, VOLUME_SCALES);
    }

    /**
     * Price at which the transaction took place
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradePrice() {
        return Codec.getDigits(buffer, offset + TRADE_PRICE_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #tradePriceFractionIndicatorRaw()}
     */
    public TradePriceFractionIndicator tradePriceFractionIndicator() {
        return TradePriceFractionIndicator.get(tradePriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char tradePriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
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
     * Time of transaction:HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timestamp() {
        return Codec.getClock(buffer, offset + TIMESTAMP_OFFSET, 6, "hhiiss");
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
     * Identifies the type of transaction
     *
     * @return the value, or null when the protocol declares none for {@link #priceIndicatorMarkerRaw()}
     */
    public PriceIndicatorMarker priceIndicatorMarker() {
        return PriceIndicatorMarker.get(priceIndicatorMarkerRaw());
    }

    /**
     * Identifies the type of transaction
     *
     * @return the value as it was sent
     */
    public char priceIndicatorMarkerRaw() {
        return (char) (buffer.getByte(offset + PRICE_INDICATOR_MARKER_OFFSET) & 0xFF);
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
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 8);
        builder.append(", tradePrice=");
        Codec.appendText(builder, buffer, offset + TRADE_PRICE_OFFSET, 6);
        TradePriceFractionIndicator tradePriceFractionIndicator = tradePriceFractionIndicator();
        if (tradePriceFractionIndicator == null) {
            builder.append(", tradePriceFractionIndicator=").append(tradePriceFractionIndicatorRaw());
        }
        else {
            builder.append(", tradePriceFractionIndicator=").append(tradePriceFractionIndicator.name());
        }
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
        builder.append(", timestamp=");
        Codec.appendText(builder, buffer, offset + TIMESTAMP_OFFSET, 6);
        builder.append(", openInterest=");
        Codec.appendText(builder, buffer, offset + OPEN_INTEREST_OFFSET, 7);
        PriceIndicatorMarker priceIndicatorMarker = priceIndicatorMarker();
        if (priceIndicatorMarker == null) {
            builder.append(", priceIndicatorMarker=").append(priceIndicatorMarkerRaw());
        }
        else {
            builder.append(", priceIndicatorMarker=").append(priceIndicatorMarker.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
