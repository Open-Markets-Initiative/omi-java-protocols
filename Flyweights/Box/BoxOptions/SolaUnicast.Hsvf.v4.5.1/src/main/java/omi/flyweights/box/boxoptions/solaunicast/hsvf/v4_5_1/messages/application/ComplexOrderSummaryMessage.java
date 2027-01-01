package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.messages.application;

import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.AskPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.AskPriceSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.BidPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.HighPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.HighPriceSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.LastPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.LowPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.LowPriceSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.NetChangeFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.NetChangeSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.OpenPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.OpenPriceSign;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Codec;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Message;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.TextView;

/**
 * Represents the ComplexOrderSummaryMessage message from the SolaUnicast protocol.
 *
 * <p>
 * Complex Order Summary
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #complexOrderInstrumentSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #bidPriceSign()} starts, from the message's start.
     */
    public static final int BID_PRICE_SIGN_OFFSET = 31;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 32;

    /**
     * Where {@link #bidPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int BID_PRICE_FRACTION_INDICATOR_OFFSET = 38;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 39;

    /**
     * The codes the last character of {@link #bidSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String BID_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of BID_SIZE_CODES raises the digits before it by.
     */
    private static final long[] BID_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #askPriceSign()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SIGN_OFFSET = 44;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 45;

    /**
     * Where {@link #askPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int ASK_PRICE_FRACTION_INDICATOR_OFFSET = 51;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 52;

    /**
     * The codes the last character of {@link #askSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String ASK_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of ASK_SIZE_CODES raises the digits before it by.
     */
    private static final long[] ASK_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #lastPriceSign()} starts, from the message's start.
     */
    public static final int LAST_PRICE_SIGN_OFFSET = 57;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 58;

    /**
     * Where {@link #lastPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int LAST_PRICE_FRACTION_INDICATOR_OFFSET = 64;

    /**
     * Where {@link #openPriceSign()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_SIGN_OFFSET = 65;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 66;

    /**
     * Where {@link #openPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_FRACTION_INDICATOR_OFFSET = 72;

    /**
     * Where {@link #highPriceSign()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_SIGN_OFFSET = 73;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 74;

    /**
     * Where {@link #highPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_FRACTION_INDICATOR_OFFSET = 80;

    /**
     * Where {@link #lowPriceSign()} starts, from the message's start.
     */
    public static final int LOW_PRICE_SIGN_OFFSET = 81;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 82;

    /**
     * Where {@link #lowPriceFractionIndicator()} starts, from the message's start.
     */
    public static final int LOW_PRICE_FRACTION_INDICATOR_OFFSET = 88;

    /**
     * Where {@link #netChangeSign()} starts, from the message's start.
     */
    public static final int NET_CHANGE_SIGN_OFFSET = 89;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 90;

    /**
     * Where {@link #netChangeFractionIndicator()} starts, from the message's start.
     */
    public static final int NET_CHANGE_FRACTION_INDICATOR_OFFSET = 96;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 97;

    /**
     * The codes the last character of {@link #volume()} may be, each raising the digits before it by a power of ten.
     */
    public static final String VOLUME_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of VOLUME_CODES raises the digits before it by.
     */
    private static final long[] VOLUME_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    private final TextView complexOrderInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderSummaryMessage() {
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
     * Complex Order Instrument symbol. The individual legs are defined in message type JS.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexOrderInstrumentSymbol() {
        return complexOrderInstrumentSymbolView.wrap(buffer, offset + COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET);
    }

    /**
     * For Bid Price field
     *
     * @return the character
     */
    public char bidPriceSign() {
        return (char) (buffer.getByte(offset + BID_PRICE_SIGN_OFFSET) & 0xFF);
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
     * For Ask Price field
     *
     * @return the value, or null when the protocol declares none for {@link #askPriceSignRaw()}
     */
    public AskPriceSign askPriceSign() {
        return AskPriceSign.get(askPriceSignRaw());
    }

    /**
     * For Ask Price field
     *
     * @return the value as it was sent
     */
    public char askPriceSignRaw() {
        return (char) (buffer.getByte(offset + ASK_PRICE_SIGN_OFFSET) & 0xFF);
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
     * For the Last Price field
     *
     * @return the character
     */
    public char lastPriceSign() {
        return (char) (buffer.getByte(offset + LAST_PRICE_SIGN_OFFSET) & 0xFF);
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
     * + or - sign
     *
     * @return the value, or null when the protocol declares none for {@link #openPriceSignRaw()}
     */
    public OpenPriceSign openPriceSign() {
        return OpenPriceSign.get(openPriceSignRaw());
    }

    /**
     * + or - sign
     *
     * @return the value as it was sent
     */
    public char openPriceSignRaw() {
        return (char) (buffer.getByte(offset + OPEN_PRICE_SIGN_OFFSET) & 0xFF);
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
     * + or - sign
     *
     * @return the value, or null when the protocol declares none for {@link #highPriceSignRaw()}
     */
    public HighPriceSign highPriceSign() {
        return HighPriceSign.get(highPriceSignRaw());
    }

    /**
     * + or - sign
     *
     * @return the value as it was sent
     */
    public char highPriceSignRaw() {
        return (char) (buffer.getByte(offset + HIGH_PRICE_SIGN_OFFSET) & 0xFF);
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
     * + or - sign
     *
     * @return the value, or null when the protocol declares none for {@link #lowPriceSignRaw()}
     */
    public LowPriceSign lowPriceSign() {
        return LowPriceSign.get(lowPriceSignRaw());
    }

    /**
     * + or - sign
     *
     * @return the value as it was sent
     */
    public char lowPriceSignRaw() {
        return (char) (buffer.getByte(offset + LOW_PRICE_SIGN_OFFSET) & 0xFF);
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
     * Number of contracts for the trade
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long volume() {
        return Codec.getIndicated(buffer, offset + VOLUME_OFFSET, 8, VOLUME_CODES, VOLUME_SCALES);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", complexOrderInstrumentSymbol=").append(complexOrderInstrumentSymbol());
        builder.append(", bidPriceSign=").append(bidPriceSign());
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
        AskPriceSign askPriceSign = askPriceSign();
        if (askPriceSign == null) {
            builder.append(", askPriceSign=").append(askPriceSignRaw());
        }
        else {
            builder.append(", askPriceSign=").append(askPriceSign.name());
        }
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
        builder.append(", lastPriceSign=").append(lastPriceSign());
        builder.append(", lastPrice=");
        Codec.appendText(builder, buffer, offset + LAST_PRICE_OFFSET, 6);
        LastPriceFractionIndicator lastPriceFractionIndicator = lastPriceFractionIndicator();
        if (lastPriceFractionIndicator == null) {
            builder.append(", lastPriceFractionIndicator=").append(lastPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", lastPriceFractionIndicator=").append(lastPriceFractionIndicator.name());
        }
        OpenPriceSign openPriceSign = openPriceSign();
        if (openPriceSign == null) {
            builder.append(", openPriceSign=").append(openPriceSignRaw());
        }
        else {
            builder.append(", openPriceSign=").append(openPriceSign.name());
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
        HighPriceSign highPriceSign = highPriceSign();
        if (highPriceSign == null) {
            builder.append(", highPriceSign=").append(highPriceSignRaw());
        }
        else {
            builder.append(", highPriceSign=").append(highPriceSign.name());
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
        LowPriceSign lowPriceSign = lowPriceSign();
        if (lowPriceSign == null) {
            builder.append(", lowPriceSign=").append(lowPriceSignRaw());
        }
        else {
            builder.append(", lowPriceSign=").append(lowPriceSign.name());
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
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
