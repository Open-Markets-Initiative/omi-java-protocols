package omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.enums.ClosingType;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.enums.Mpv;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.enums.OptionType;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.enums.Tradable;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.types.Message;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.itch.v2_1.types.TextView;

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
    public static final int BYTE_LENGTH = 62;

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
    public static final int EXPIRATION_YEAR_OFFSET = 22;

    /**
     * Where {@link #expirationMonth()} starts, from the message's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 23;

    /**
     * Where {@link #expirationDay()} starts, from the message's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 24;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the message's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 29;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 30;

    /**
     * Where {@link #closingType()} starts, from the message's start.
     */
    public static final int CLOSING_TYPE_OFFSET = 43;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 44;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 45;

    private final TextView securitySymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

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
        return Codec.getLongBE(buffer, offset + SECURITY_SYMBOL_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expirationYear=").append(expirationYear());
        builder.append(", expirationMonth=").append(expirationMonth());
        builder.append(", expirationDay=").append(expirationDay());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
