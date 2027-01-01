package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.messages.application;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OptionClosingType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OptionType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.PhlxTradable;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Message;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.TextView;

/**
 * Represents the OptionsDirectoryMessage message from the Orders protocol.
 *
 * <p>
 * At the start of each trading day, PHLX disseminates directory messages for all symbols trading on the PHLX option system.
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
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 8;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #expiration()} starts, from the message's start.
     */
    public static final int EXPIRATION_OFFSET = 17;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the message's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 23;

    /**
     * Where {@link #source()} starts, from the message's start.
     */
    public static final int SOURCE_OFFSET = 24;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 25;

    /**
     * Where {@link #optionClosingType()} starts, from the message's start.
     */
    public static final int OPTION_CLOSING_TYPE_OFFSET = 38;

    /**
     * Where {@link #phlxTradable()} starts, from the message's start.
     */
    public static final int PHLX_TRADABLE_OFFSET = 39;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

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
     * Seconds portion of the timestamp
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PHLX Option ID assigned daily, valid for the trading day
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the option symbol (security symbol) post-symbology rollout. Denotes the root portion of the OPRA symbol pre-symbology rollout
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes the option symbol (security symbol) post-symbology rollout. Denotes the root portion of the OPRA symbol pre-symbology rollout
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Expiration Year, Month and Day Bitfield
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short expiration() {
        return Codec.getShortBE(buffer, offset + EXPIRATION_OFFSET);
    }

    /**
     * Day bits
     *
     * @return bits 0 through 4 of {@link #expiration()}
     */
    public int expirationDay() {
        return (int) (expiration() & 0x1FL);
    }

    /**
     * Month bits
     *
     * @return bits 5 through 8 of {@link #expiration()}
     */
    public int expirationMonth() {
        return (int) ((expiration() >>> 5) & 0xFL);
    }

    /**
     * Year bits
     *
     * @return bits 9 through 15 of {@link #expiration()}
     */
    public int expirationYear() {
        return (int) ((expiration() >>> 9) & 0x7FL);
    }

    /**
     * Denotes the explicit strike price of the option. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of EXPLICIT_STRIKE_PRICE_DECIMALS
     */
    public long explicitStrikePrice() {
        return Codec.getIntBE(buffer, offset + EXPLICIT_STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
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
     * Underlying Symbol for the strategy. All legs in this strategy belong to this Underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Denotes the closing of the option.
     *
     * @return the value, or null when the protocol declares none for {@link #optionClosingTypeRaw()}
     */
    public OptionClosingType optionClosingType() {
        return OptionClosingType.get(optionClosingTypeRaw());
    }

    /**
     * Denotes the closing of the option.
     *
     * @return the value as it was sent
     */
    public char optionClosingTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes whether or not this option is tradable at the PHLX exchange.
     *
     * @return the value, or null when the protocol declares none for {@link #phlxTradableRaw()}
     */
    public PhlxTradable phlxTradable() {
        return PhlxTradable.get(phlxTradableRaw());
    }

    /**
     * Denotes whether or not this option is tradable at the PHLX exchange.
     *
     * @return the value as it was sent
     */
    public char phlxTradableRaw() {
        return (char) (buffer.getByte(offset + PHLX_TRADABLE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", optionId=").append(optionId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expiration=").append(expiration());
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
        OptionClosingType optionClosingType = optionClosingType();
        if (optionClosingType == null) {
            builder.append(", optionClosingType=").append(optionClosingTypeRaw());
        }
        else {
            builder.append(", optionClosingType=").append(optionClosingType.name());
        }
        PhlxTradable phlxTradable = phlxTradable();
        if (phlxTradable == null) {
            builder.append(", phlxTradable=").append(phlxTradableRaw());
        }
        else {
            builder.append(", phlxTradable=").append(phlxTradable.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
