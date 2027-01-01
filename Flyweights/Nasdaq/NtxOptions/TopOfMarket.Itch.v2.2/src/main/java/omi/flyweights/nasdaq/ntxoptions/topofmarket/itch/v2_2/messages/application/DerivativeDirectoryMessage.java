package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.messages.application;

import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.enums.ClosingType;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.enums.Mpv;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.enums.OptionType;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.enums.Tradable;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.types.Message;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.types.TextView;

/**
 * Represents the DerivativeDirectoryMessage message from the TopOfMarket protocol.
 *
 * <p>
 * At the start of each trading day, Nasdaq disseminates options symbol directory messages for all active options symbols in the system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativeDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivative Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 86;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 14;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 20;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 21;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 22;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the message's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 27;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 28;

    /**
     * Where {@link #closingType()} starts, from the message's start.
     */
    public static final int CLOSING_TYPE_OFFSET = 41;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 42;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 43;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 44;

    /**
     * Where {@link #tickSizeTableId()} starts, from the message's start.
     */
    public static final int TICK_SIZE_TABLE_ID_OFFSET = 56;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 58;

    /**
     * Where {@link #volumeNotation()} starts, from the message's start.
     */
    public static final int VOLUME_NOTATION_OFFSET = 59;

    /**
     * Where {@link #financialProduct()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_OFFSET = 60;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 62;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 63;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 66;

    /**
     * Where {@link #instrumentLongName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_LONG_NAME_OFFSET = 70;

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentLongNameView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativeDirectoryMessage() {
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
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Integer ID of the option, as defined in the Options Directory Message.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the option root symbol (security symbol)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes the option root symbol (security symbol)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Last two digits of the year of the option expiration
     *
     * @return the value
     */
    public short expirationYear() {
        return (short) (buffer.getByte(offset + EXPIRATION_YEAR_OFFSET) & 0xFF);
    }

    /**
     * Expiration Month of the option (1-12)
     *
     * @return the value
     */
    public short expirationMonth() {
        return (short) (buffer.getByte(offset + EXPIRATION_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Day of the Month of expiration (1-31)
     *
     * @return the value
     */
    public short expirationDate() {
        return (short) (buffer.getByte(offset + EXPIRATION_DATE_OFFSET) & 0xFF);
    }

    /**
     * Explicit strike price. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of EXPLICIT_STRIKE_PRICE_DECIMALS
     */
    public int explicitStrikePrice() {
        return Codec.getIntBE(buffer, offset + EXPLICIT_STRIKE_PRICE_OFFSET);
    }

    /**
     * "C" = Call option, "P" = Put option, "N" = Not Applicable
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * "C" = Call option, "P" = Put option, "N" = Not Applicable
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes the unique symbol assigned to the underlying security within the Exchange System.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Denotes which System Event is used to determine when trading ceases in this symbol.
     *
     * @return the value, or null when the protocol declares none for {@link #closingTypeRaw()}
     */
    public ClosingType closingType() {
        return ClosingType.get(closingTypeRaw());
    }

    /**
     * Denotes which System Event is used to determine when trading ceases in this symbol.
     *
     * @return the value as it was sent
     */
    public char closingTypeRaw() {
        return (char) (buffer.getByte(offset + CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not this option is tradable at the exchange.
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Denotes whether or not this option is tradable at the exchange.
     *
     * @return the value as it was sent
     */
    public char tradableRaw() {
        return (char) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Variation for this option.
     *
     * @return the value, or null when the protocol declares none for {@link #mpvRaw()}
     */
    public Mpv mpv() {
        return Mpv.get(mpvRaw());
    }

    /**
     * Minimum Price Variation for this option.
     *
     * @return the value as it was sent
     */
    public char mpvRaw() {
        return (char) (buffer.getByte(offset + MPV_OFFSET) & 0xFF);
    }

    /**
     * International Securities Identification Number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Tick Size Table ID for the instrument.
     *
     * @return the value
     */
    public int tickSizeTableId() {
        return Codec.getShortBE(buffer, offset + TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Price notation for the instrument.
     *
     * @return the character
     */
    public char priceNotation() {
        return (char) (buffer.getByte(offset + PRICE_NOTATION_OFFSET) & 0xFF);
    }

    /**
     * Volume notation for the instrument.
     *
     * @return the character
     */
    public char volumeNotation() {
        return (char) (buffer.getByte(offset + VOLUME_NOTATION_OFFSET) & 0xFF);
    }

    /**
     * Financial product type.
     *
     * @return the value
     */
    public int financialProduct() {
        return Codec.getShortBE(buffer, offset + FINANCIAL_PRODUCT_OFFSET) & 0xFFFF;
    }

    /**
     * Market segment identifier.
     *
     * @return the character
     */
    public char marketSegmentId() {
        return (char) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * Trading currency for the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Trading currency for the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Market Identifier Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market Identifier Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Long name of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentLongName() {
        return instrumentLongNameView.wrap(buffer, offset + INSTRUMENT_LONG_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expirationYear=").append(expirationYear());
        builder.append(", expirationMonth=").append(expirationMonth());
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", explicitStrikePrice=").append(explicitStrikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        ClosingType closingType = closingType();
        if (closingType == null) {
            builder.append(", closingType=").append(closingTypeRaw());
        }
        else {
            builder.append(", closingType=").append(closingType.name());
        }
        Tradable tradable = tradable();
        if (tradable == null) {
            builder.append(", tradable=").append(tradableRaw());
        }
        else {
            builder.append(", tradable=").append(tradable.name());
        }
        Mpv mpv = mpv();
        if (mpv == null) {
            builder.append(", mpv=").append(mpvRaw());
        }
        else {
            builder.append(", mpv=").append(mpv.name());
        }
        builder.append(", isin=").append(isin());
        builder.append(", tickSizeTableId=").append(tickSizeTableId());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", volumeNotation=").append(volumeNotation());
        builder.append(", financialProduct=").append(financialProduct());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", mic=").append(mic());
        builder.append(", instrumentLongName=").append(instrumentLongName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
