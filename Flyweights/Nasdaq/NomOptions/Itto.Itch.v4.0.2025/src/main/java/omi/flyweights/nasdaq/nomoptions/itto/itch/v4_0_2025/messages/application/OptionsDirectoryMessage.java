package omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.messages.application;

import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.enums.Mpv;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.enums.OptionType;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.enums.OptionsClosingType;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.enums.Tradable;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Codec;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Flyweight;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.Message;
import omi.flyweights.nasdaq.nomoptions.itto.itch.v4_0_2025.types.TextView;

/**
 * Represents the OptionsDirectoryMessage message from the Itto protocol.
 *
 * <p>
 * At the start of each trading day, NASDAQ disseminates options symbol directory messages for all active options symbols in the NASDAQ option system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 8;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 18;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 19;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 20;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the message's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 25;

    /**
     * Where {@link #source()} starts, from the message's start.
     */
    public static final int SOURCE_OFFSET = 26;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 27;

    /**
     * Where {@link #optionsClosingType()} starts, from the message's start.
     */
    public static final int OPTIONS_CLOSING_TYPE_OFFSET = 40;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 41;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 42;

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsDirectoryMessage() {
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
     * Nasdaq Internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Option ID assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the security symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes the security symbol.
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
     * Expiration Month (1-12)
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
     * Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option Type
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the source of the Option, valid for the trading day
     *
     * @return the value
     */
    public short source() {
        return (short) (buffer.getByte(offset + SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Denotes the unique symbol assigned to the underlying security within exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Denotes which System Event is used to trigger the option closing process.
     *
     * @return the value, or null when the protocol declares none for {@link #optionsClosingTypeRaw()}
     */
    public OptionsClosingType optionsClosingType() {
        return OptionsClosingType.get(optionsClosingTypeRaw());
    }

    /**
     * Denotes which System Event is used to trigger the option closing process.
     *
     * @return the value as it was sent
     */
    public char optionsClosingTypeRaw() {
        return (char) (buffer.getByte(offset + OPTIONS_CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not this option is tradable at the exchange. The allowable values are:
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Denotes whether or not this option is tradable at the exchange. The allowable values are:
     *
     * @return the value as it was sent
     */
    public char tradableRaw() {
        return (char) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Variation for this option. See Notes below for further explanation:
     *
     * @return the value, or null when the protocol declares none for {@link #mpvRaw()}
     */
    public Mpv mpv() {
        return Mpv.get(mpvRaw());
    }

    /**
     * Minimum Price Variation for this option. See Notes below for further explanation:
     *
     * @return the value as it was sent
     */
    public char mpvRaw() {
        return (char) (buffer.getByte(offset + MPV_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", optionId=").append(optionId());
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
        builder.append(", source=").append(source());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        OptionsClosingType optionsClosingType = optionsClosingType();
        if (optionsClosingType == null) {
            builder.append(", optionsClosingType=").append(optionsClosingTypeRaw());
        }
        else {
            builder.append(", optionsClosingType=").append(optionsClosingType.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
