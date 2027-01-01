package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application;

import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.ClosingOnly;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.Mpv;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.OptionClosingType;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.OptionType;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.Tradable;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.TradingType;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Codec;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Message;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.TextView;

/**
 * Represents the OptionDirectoryMessage message from the OrderFeed protocol.
 *
 * <p>
 * At the start of each trading day, the options system disseminates directory messages for all symbols eligible for trading in the options system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 6;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 10;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 16;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 17;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 18;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 27;

    /**
     * Where {@link #source()} starts, from the message's start.
     */
    public static final int SOURCE_OFFSET = 28;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 29;

    /**
     * Where {@link #tradingType()} starts, from the message's start.
     */
    public static final int TRADING_TYPE_OFFSET = 42;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 43;

    /**
     * Where {@link #optionClosingType()} starts, from the message's start.
     */
    public static final int OPTION_CLOSING_TYPE_OFFSET = 45;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 46;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 47;

    /**
     * Where {@link #closingOnly()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_OFFSET = 48;

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionDirectoryMessage() {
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
     * The time, expressed as the number of nanoseconds after midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Option ID for this option, assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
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
    public short expirationDay() {
        return (short) (buffer.getByte(offset + EXPIRATION_DAY_OFFSET) & 0xFF);
    }

    /**
     * Explicit strike price in fixed point format with 12 whole number places followed by 8 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Option Type value
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option Type value
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the source of the option, valid for the trading day.
     *
     * @return the value
     */
    public short source() {
        return (short) (buffer.getByte(offset + SOURCE_OFFSET) & 0xFF);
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
     * Indicates what kind of option this is
     *
     * @return the value, or null when the protocol declares none for {@link #tradingTypeRaw()}
     */
    public TradingType tradingType() {
        return TradingType.get(tradingTypeRaw());
    }

    /**
     * Indicates what kind of option this is
     *
     * @return the value as it was sent
     */
    public char tradingTypeRaw() {
        return (char) (buffer.getByte(offset + TRADING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Underlying deliverable size
     *
     * @return the value
     */
    public int contractSize() {
        return Codec.getShortBE(buffer, offset + CONTRACT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Denotes which System Event is used to determine when trading ceases in this symbol.
     *
     * @return the value, or null when the protocol declares none for {@link #optionClosingTypeRaw()}
     */
    public OptionClosingType optionClosingType() {
        return OptionClosingType.get(optionClosingTypeRaw());
    }

    /**
     * Denotes which System Event is used to determine when trading ceases in this symbol.
     *
     * @return the value as it was sent
     */
    public char optionClosingTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not this option is tradable at the exchange
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Denotes whether or not this option is tradable at the exchange
     *
     * @return the value as it was sent
     */
    public char tradableRaw() {
        return (char) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Variation for this option
     *
     * @return the value, or null when the protocol declares none for {@link #mpvRaw()}
     */
    public Mpv mpv() {
        return Mpv.get(mpvRaw());
    }

    /**
     * Minimum Price Variation for this option
     *
     * @return the value as it was sent
     */
    public char mpvRaw() {
        return (char) (buffer.getByte(offset + MPV_OFFSET) & 0xFF);
    }

    /**
     * Closing position of the option
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlyRaw()}
     */
    public ClosingOnly closingOnly() {
        return ClosingOnly.get(closingOnlyRaw());
    }

    /**
     * Closing position of the option
     *
     * @return the value as it was sent
     */
    public char closingOnlyRaw() {
        return (char) (buffer.getByte(offset + CLOSING_ONLY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", optionId=").append(optionId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expirationYear=").append(expirationYear());
        builder.append(", expirationMonth=").append(expirationMonth());
        builder.append(", expirationDay=").append(expirationDay());
        builder.append(", strikePrice=").append(Long.toUnsignedString(strikePrice()));
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", source=").append(source());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        TradingType tradingType = tradingType();
        if (tradingType == null) {
            builder.append(", tradingType=").append(tradingTypeRaw());
        }
        else {
            builder.append(", tradingType=").append(tradingType.name());
        }
        builder.append(", contractSize=").append(contractSize());
        OptionClosingType optionClosingType = optionClosingType();
        if (optionClosingType == null) {
            builder.append(", optionClosingType=").append(optionClosingTypeRaw());
        }
        else {
            builder.append(", optionClosingType=").append(optionClosingType.name());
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
        ClosingOnly closingOnly = closingOnly();
        if (closingOnly == null) {
            builder.append(", closingOnly=").append(closingOnlyRaw());
        }
        else {
            builder.append(", closingOnly=").append(closingOnly.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
