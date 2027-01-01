package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.NetChangeFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.NetChangeSign;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.PriceIndicatorMarker;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.TradePriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.TextView;

/**
 * Represents the StrategyTradeMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Strategy Trade Trade
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StrategyTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Strategy Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #complexOrderInstrumentSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_INSTRUMENT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 31;

    /**
     * The codes the last character of {@link #volume()} may be, each raising the digits before it by a power of ten.
     */
    public static final String VOLUME_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of VOLUME_CODES raises the digits before it by.
     */
    private static final long[] VOLUME_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #tradePriceSign()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_SIGN_OFFSET = 39;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 40;

    /**
     * Where {@link #tradePriceFractionIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_FRACTION_INDICATOR_OFFSET = 46;

    /**
     * Where {@link #netChangeSign()} starts, from the message's start.
     */
    public static final int NET_CHANGE_SIGN_OFFSET = 47;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 48;

    /**
     * Where {@link #netChangeFractionIndicator()} starts, from the message's start.
     */
    public static final int NET_CHANGE_FRACTION_INDICATOR_OFFSET = 54;

    /**
     * Where {@link #opraTradeMarker()} starts, from the message's start.
     */
    public static final int OPRA_TRADE_MARKER_OFFSET = 55;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 61;

    /**
     * Where {@link #priceIndicatorMarker()} starts, from the message's start.
     */
    public static final int PRICE_INDICATOR_MARKER_OFFSET = 67;

    private final TextView complexOrderInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StrategyTradeMessage() {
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
     * Number of contracts for the trade
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long volume() {
        return Codec.getIndicated(buffer, offset + VOLUME_OFFSET, 8, VOLUME_CODES, VOLUME_SCALES);
    }

    /**
     * For Trade Price field (sign)
     *
     * @return the character
     */
    public char tradePriceSign() {
        return (char) (buffer.getByte(offset + TRADE_PRICE_SIGN_OFFSET) & 0xFF);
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
     * Contains the OPRA Trade Marker for both Non FLEX Single-Leg Floor (QOO) and FLEX Single-Leg Floor (FOO)
     *
     * @return the character
     */
    public char opraTradeMarker() {
        return (char) (buffer.getByte(offset + OPRA_TRADE_MARKER_OFFSET) & 0xFF);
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
        builder.append(", complexOrderInstrumentSymbol=").append(complexOrderInstrumentSymbol());
        builder.append(", volume=");
        Codec.appendText(builder, buffer, offset + VOLUME_OFFSET, 8);
        builder.append(", tradePriceSign=").append(tradePriceSign());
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
        builder.append(", opraTradeMarker=").append(opraTradeMarker());
        builder.append(", timestamp=");
        Codec.appendText(builder, buffer, offset + TIMESTAMP_OFFSET, 6);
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
