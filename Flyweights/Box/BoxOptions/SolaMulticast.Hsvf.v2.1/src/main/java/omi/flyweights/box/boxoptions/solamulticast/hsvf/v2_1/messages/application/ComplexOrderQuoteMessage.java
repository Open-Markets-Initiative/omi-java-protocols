package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.AskPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.AskPriceSign;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.BidPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.enums.InstrumentStatusMarker;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.TextView;

/**
 * Represents the ComplexOrderQuoteMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Option Request for Quote
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Quote Message";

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
     * Where {@link #bidPriceSign()} starts, from the message's start.
     */
    public static final int BID_PRICE_SIGN_OFFSET = 31;

    /**
     * Where {@link #bidPriceQuoteNumeric()} starts, from the message's start.
     */
    public static final int BID_PRICE_QUOTE_NUMERIC_OFFSET = 32;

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
     * Where {@link #askPriceQuoteNumeric()} starts, from the message's start.
     */
    public static final int ASK_PRICE_QUOTE_NUMERIC_OFFSET = 45;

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
     * Where {@link #instrumentStatusMarker()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_MARKER_OFFSET = 57;

    /**
     * Where {@link #publicCustomerBidSize()} starts, from the message's start.
     */
    public static final int PUBLIC_CUSTOMER_BID_SIZE_OFFSET = 58;

    /**
     * The codes the last character of {@link #publicCustomerBidSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String PUBLIC_CUSTOMER_BID_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of PUBLIC_CUSTOMER_BID_SIZE_CODES raises the digits before it by.
     */
    private static final long[] PUBLIC_CUSTOMER_BID_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #publicCustomerAskSize()} starts, from the message's start.
     */
    public static final int PUBLIC_CUSTOMER_ASK_SIZE_OFFSET = 63;

    /**
     * The codes the last character of {@link #publicCustomerAskSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String PUBLIC_CUSTOMER_ASK_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of PUBLIC_CUSTOMER_ASK_SIZE_CODES raises the digits before it by.
     */
    private static final long[] PUBLIC_CUSTOMER_ASK_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    private final TextView complexOrderInstrumentSymbolView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderQuoteMessage() {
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
    public long bidPriceQuoteNumeric() {
        return Codec.getDigits(buffer, offset + BID_PRICE_QUOTE_NUMERIC_OFFSET, 6);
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
    public long askPriceQuoteNumeric() {
        return Codec.getDigits(buffer, offset + ASK_PRICE_QUOTE_NUMERIC_OFFSET, 6);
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
     * Indicates instrument status
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusMarkerRaw()}
     */
    public InstrumentStatusMarker instrumentStatusMarker() {
        return InstrumentStatusMarker.get(instrumentStatusMarkerRaw());
    }

    /**
     * Indicates instrument status
     *
     * @return the value as it was sent
     */
    public char instrumentStatusMarkerRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_STATUS_MARKER_OFFSET) & 0xFF);
    }

    /**
     * Number of option contracts represented by Public Customer orders on the bid side
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long publicCustomerBidSize() {
        return Codec.getIndicated(buffer, offset + PUBLIC_CUSTOMER_BID_SIZE_OFFSET, 5, PUBLIC_CUSTOMER_BID_SIZE_CODES, PUBLIC_CUSTOMER_BID_SIZE_SCALES);
    }

    /**
     * Number of option contracts represented by Public Customer orders on the ask side
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long publicCustomerAskSize() {
        return Codec.getIndicated(buffer, offset + PUBLIC_CUSTOMER_ASK_SIZE_OFFSET, 5, PUBLIC_CUSTOMER_ASK_SIZE_CODES, PUBLIC_CUSTOMER_ASK_SIZE_SCALES);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", complexOrderInstrumentSymbol=").append(complexOrderInstrumentSymbol());
        builder.append(", bidPriceSign=").append(bidPriceSign());
        builder.append(", bidPriceQuoteNumeric=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_QUOTE_NUMERIC_OFFSET, 6);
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
        builder.append(", askPriceQuoteNumeric=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_QUOTE_NUMERIC_OFFSET, 6);
        AskPriceFractionIndicator askPriceFractionIndicator = askPriceFractionIndicator();
        if (askPriceFractionIndicator == null) {
            builder.append(", askPriceFractionIndicator=").append(askPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", askPriceFractionIndicator=").append(askPriceFractionIndicator.name());
        }
        builder.append(", askSize=");
        Codec.appendText(builder, buffer, offset + ASK_SIZE_OFFSET, 5);
        InstrumentStatusMarker instrumentStatusMarker = instrumentStatusMarker();
        if (instrumentStatusMarker == null) {
            builder.append(", instrumentStatusMarker=").append(instrumentStatusMarkerRaw());
        }
        else {
            builder.append(", instrumentStatusMarker=").append(instrumentStatusMarker.name());
        }
        builder.append(", publicCustomerBidSize=");
        Codec.appendText(builder, buffer, offset + PUBLIC_CUSTOMER_BID_SIZE_OFFSET, 5);
        builder.append(", publicCustomerAskSize=");
        Codec.appendText(builder, buffer, offset + PUBLIC_CUSTOMER_ASK_SIZE_OFFSET, 5);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
