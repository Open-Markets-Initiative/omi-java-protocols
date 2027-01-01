package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.messages.application;

import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.enums.MinimumPriceVariation;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.enums.OptionType;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.enums.Tradable;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.Message;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v1_2.types.TextView;

/**
 * Represents the OptionsDirectoryMessage message from the TopOfMarket protocol.
 *
 * <p>
 * At the start of each trading day, the options system disseminates directory messages for all symbols eligible for the auction process in the options system.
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
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 4;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #expirationYear()} starts, from the message's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 14;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 15;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 16;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 21;

    /**
     * Where {@link #source()} starts, from the message's start.
     */
    public static final int SOURCE_OFFSET = 22;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 23;

    /**
     * Where {@link #optionClosingType()} starts, from the message's start.
     */
    public static final int OPTION_CLOSING_TYPE_OFFSET = 36;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 37;

    /**
     * Where {@link #minimumPriceVariation()} starts, from the message's start.
     */
    public static final int MINIMUM_PRICE_VARIATION_OFFSET = 38;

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
     * The sub-second portion of the time, in nanoseconds (0-999999999). The second portion of the time is obtained from the most recent timestamp message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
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
     * Explicit strike price. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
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
     * Denotes which System Event is used to determine when trading ceases in this symbol.
     *
     * @return the character
     */
    public char optionClosingType() {
        return (char) (buffer.getByte(offset + OPTION_CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not this option is tradable at the exchange:
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Denotes whether or not this option is tradable at the exchange:
     *
     * @return the value as it was sent
     */
    public char tradableRaw() {
        return (char) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Variation for this option:
     *
     * @return the value, or null when the protocol declares none for {@link #minimumPriceVariationRaw()}
     */
    public MinimumPriceVariation minimumPriceVariation() {
        return MinimumPriceVariation.get(minimumPriceVariationRaw());
    }

    /**
     * Minimum Price Variation for this option:
     *
     * @return the value as it was sent
     */
    public char minimumPriceVariationRaw() {
        return (char) (buffer.getByte(offset + MINIMUM_PRICE_VARIATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", optionId=").append(optionId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expirationYear=").append(expirationYear());
        builder.append(", expirationMonth=").append(expirationMonth());
        builder.append(", expirationDay=").append(expirationDay());
        builder.append(", strikePrice=").append(strikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", source=").append(source());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", optionClosingType=").append(optionClosingType());
        Tradable tradable = tradable();
        if (tradable == null) {
            builder.append(", tradable=").append(tradableRaw());
        }
        else {
            builder.append(", tradable=").append(tradable.name());
        }
        MinimumPriceVariation minimumPriceVariation = minimumPriceVariation();
        if (minimumPriceVariation == null) {
            builder.append(", minimumPriceVariation=").append(minimumPriceVariationRaw());
        }
        else {
            builder.append(", minimumPriceVariation=").append(minimumPriceVariation.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
