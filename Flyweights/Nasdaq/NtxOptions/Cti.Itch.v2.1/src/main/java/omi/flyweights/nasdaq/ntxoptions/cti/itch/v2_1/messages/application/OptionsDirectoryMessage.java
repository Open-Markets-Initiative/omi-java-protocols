package omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.ClosingOnly;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.Mpv;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.OptionClosingType;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.OptionKind;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.enums.Tradable;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.Message;
import omi.flyweights.nasdaq.ntxoptions.cti.itch.v2_1.types.TextView;

/**
 * Represents the OptionsDirectoryMessage message from the Cti protocol.
 *
 * <p>
 * At the start of each trading day, the exchange disseminates directory messages for all symbols trading on a given ring. Sent once per symbol, typically before the Start of System Hours System Event; intra-day updates are sent as they occur. 48 bytes.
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
    public static final int BYTE_LENGTH = 47;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 8;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 9;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 13;

    /**
     * Where {@link #expiration()} starts, from the message's start.
     */
    public static final int EXPIRATION_OFFSET = 18;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionKind()} starts, from the message's start.
     */
    public static final int OPTION_KIND_OFFSET = 24;

    /**
     * Where {@link #source()} starts, from the message's start.
     */
    public static final int SOURCE_OFFSET = 25;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 26;

    /**
     * Where {@link #optionClosingType()} starts, from the message's start.
     */
    public static final int OPTION_CLOSING_TYPE_OFFSET = 39;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 40;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 41;

    /**
     * Where {@link #closingOnly()} starts, from the message's start.
     */
    public static final int CLOSING_ONLY_OFFSET = 42;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 43;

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
     * Seconds portion of timestamp: whole seconds after midnight US Eastern Time (0 to 86400)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CTI version, decoded as Mn (major, minor): currently set to 21
     *
     * @return the value
     */
    public short version() {
        return (short) (buffer.getByte(offset + VERSION_OFFSET) & 0xFF);
    }

    /**
     * Option id assigned by exchange daily
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option root symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option root symbol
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
     * Expiration date of the option packed into 2 bytes: Bits 0-6 = Year (0-99), Bits 7-10 = Month (1-12), Bits 11-15 = Day (1-31); bit 15 is the least significant bit
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short expiration() {
        return Codec.getShortBE(buffer, offset + EXPIRATION_OFFSET);
    }

    /**
     * Day (1-31): document bits 11-15
     *
     * @return bits 0 through 4 of {@link #expiration()}
     */
    public int expirationExpirationDay() {
        return (int) (expiration() & 0x1FL);
    }

    /**
     * Month (1-12): document bits 7-10
     *
     * @return bits 5 through 8 of {@link #expiration()}
     */
    public int expirationExpirationMonth() {
        return (int) ((expiration() >>> 5) & 0xFL);
    }

    /**
     * Year (0-99): document bits 0-6
     *
     * @return bits 9 through 15 of {@link #expiration()}
     */
    public int expirationExpirationYear() {
        return (int) ((expiration() >>> 9) & 0x7FL);
    }

    /**
     * Strike price of the option: fixed point with 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * C = Call, P = Put
     *
     * @return the value, or null when the protocol declares none for {@link #optionKindRaw()}
     */
    public OptionKind optionKind() {
        return OptionKind.get(optionKindRaw());
    }

    /**
     * C = Call, P = Put
     *
     * @return the value as it was sent
     */
    public char optionKindRaw() {
        return (char) (buffer.getByte(offset + OPTION_KIND_OFFSET) & 0xFF);
    }

    /**
     * Connection source: 0 = Away trade Connection, 1-N = Local trade connection
     *
     * @return the value
     */
    public short source() {
        return (short) (buffer.getByte(offset + SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Underlying stock symbol (left justified, space filled)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * N = Normal hours, L = Late hours, W = WCO Early Closing at 12:00 Noon (PHLX Only)
     *
     * @return the value, or null when the protocol declares none for {@link #optionClosingTypeRaw()}
     */
    public OptionClosingType optionClosingType() {
        return OptionClosingType.get(optionClosingTypeRaw());
    }

    /**
     * N = Normal hours, L = Late hours, W = WCO Early Closing at 12:00 Noon (PHLX Only)
     *
     * @return the value as it was sent
     */
    public char optionClosingTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_CLOSING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Y = Option is tradable, N = Option is not tradable
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Y = Option is tradable, N = Option is not tradable
     *
     * @return the value as it was sent
     */
    public char tradableRaw() {
        return (char) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Minimum Price Variation for this option: E = penny Everywhere, S = Scaled, P = penny Pilot
     *
     * @return the value, or null when the protocol declares none for {@link #mpvRaw()}
     */
    public Mpv mpv() {
        return Mpv.get(mpvRaw());
    }

    /**
     * Minimum Price Variation for this option: E = penny Everywhere, S = Scaled, P = penny Pilot
     *
     * @return the value as it was sent
     */
    public char mpvRaw() {
        return (char) (buffer.getByte(offset + MPV_OFFSET) & 0xFF);
    }

    /**
     * Y = Option is Closing Position Only (only MM origin orders can have open position in the series), N = Option is not Closing Position Only
     *
     * @return the value, or null when the protocol declares none for {@link #closingOnlyRaw()}
     */
    public ClosingOnly closingOnly() {
        return ClosingOnly.get(closingOnlyRaw());
    }

    /**
     * Y = Option is Closing Position Only (only MM origin orders can have open position in the series), N = Option is not Closing Position Only
     *
     * @return the value as it was sent
     */
    public char closingOnlyRaw() {
        return (char) (buffer.getByte(offset + CLOSING_ONLY_OFFSET) & 0xFF);
    }

    /**
     * Underlying Deliverable size
     *
     * @return the value
     */
    public long contractSize() {
        return Codec.getIntBE(buffer, offset + CONTRACT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", version=").append(version());
        builder.append(", optionId=").append(optionId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expiration=").append(expiration());
        builder.append(", strikePrice=").append(strikePrice());
        OptionKind optionKind = optionKind();
        if (optionKind == null) {
            builder.append(", optionKind=").append(optionKindRaw());
        }
        else {
            builder.append(", optionKind=").append(optionKind.name());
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
        builder.append(", contractSize=").append(contractSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
