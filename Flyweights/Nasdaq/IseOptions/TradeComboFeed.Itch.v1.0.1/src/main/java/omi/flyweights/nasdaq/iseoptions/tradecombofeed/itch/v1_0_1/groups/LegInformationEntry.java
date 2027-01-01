package omi.flyweights.nasdaq.iseoptions.tradecombofeed.itch.v1_0_1.groups;

import omi.flyweights.nasdaq.iseoptions.tradecombofeed.itch.v1_0_1.enums.OptionType;
import omi.flyweights.nasdaq.iseoptions.tradecombofeed.itch.v1_0_1.enums.Side;
import omi.flyweights.nasdaq.iseoptions.tradecombofeed.itch.v1_0_1.types.Codec;
import omi.flyweights.nasdaq.iseoptions.tradecombofeed.itch.v1_0_1.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.tradecombofeed.itch.v1_0_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Leg Information.
 *
 * <p>
 * Leg information, legs repeated. n = 0, 1 and so on...
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegInformationEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #optionId()} starts, from the entry's start.
     */
    public static final int OPTION_ID_OFFSET = 0;

    /**
     * Where {@link #securitySymbol()} starts, from the entry's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #legId()} starts, from the entry's start.
     */
    public static final int LEG_ID_OFFSET = 10;

    /**
     * Where {@link #expirationYear()} starts, from the entry's start.
     */
    public static final int EXPIRATION_YEAR_OFFSET = 11;

    /**
     * Where {@link #expirationMonth()} starts, from the entry's start.
     */
    public static final int EXPIRATION_MONTH_OFFSET = 12;

    /**
     * Where {@link #expirationDay()} starts, from the entry's start.
     */
    public static final int EXPIRATION_DAY_OFFSET = 13;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the entry's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #optionType()} starts, from the entry's start.
     */
    public static final int OPTION_TYPE_OFFSET = 22;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 23;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 24;

    private final TextView securitySymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegInformationEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * ISE’s Option ID for this leg, valid for the trading day. The same ID as the corresponding Option in the Options Directory Message. Zero (0) for Stock Leg.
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
     * Leg identifier within this strategy. This is an exchange-assigned 0-based index. E.g. Nth leg has LegId=N-1.
     *
     * @return the value
     */
    public short legId() {
        return (short) (buffer.getByte(offset + LEG_ID_OFFSET) & 0xFF);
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
     * Denotes the explicit strike price of the option. Refer to Data Types for field processing notes. Zero (0) for Stock Leg.
     *
     * @return the raw integer, the value times ten to the power of EXPLICIT_STRIKE_PRICE_DECIMALS
     */
    public long explicitStrikePrice() {
        return Codec.getLongBE(buffer, offset + EXPLICIT_STRIKE_PRICE_OFFSET);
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
     * Indicates the side of the leg
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the side of the leg
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg Ratio
     *
     * @return the value
     */
    public long legRatio() {
        return Codec.getIntBE(buffer, offset + LEG_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("optionId=").append(optionId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", legId=").append(legId());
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", legRatio=").append(legRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
