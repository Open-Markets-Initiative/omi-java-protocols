package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.groups;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.LegOpenCloseIndicator;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OptionType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.Side;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Order Leg.
 *
 * <p>
 * Complex Order Leg Information
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexOrderLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #legOpenCloseIndicator()} starts, from the entry's start.
     */
    public static final int LEG_OPEN_CLOSE_INDICATOR_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the entry's start.
     */
    public static final int OPTION_ID_OFFSET = 1;

    /**
     * Where {@link #securitySymbol()} starts, from the entry's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 5;

    /**
     * Where {@link #expiration()} starts, from the entry's start.
     */
    public static final int EXPIRATION_OFFSET = 10;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the entry's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the entry's start.
     */
    public static final int OPTION_TYPE_OFFSET = 16;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 17;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 18;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ComplexOrderLegEntry() {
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
     * Indicates whether this Order opens or closes a position for leg:
     *
     * @return the value, or null when the protocol declares none for {@link #legOpenCloseIndicatorRaw()}
     */
    public LegOpenCloseIndicator legOpenCloseIndicator() {
        return LegOpenCloseIndicator.get(legOpenCloseIndicatorRaw());
    }

    /**
     * Indicates whether this Order opens or closes a position for leg:
     *
     * @return the value as it was sent
     */
    public char legOpenCloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + LEG_OPEN_CLOSE_INDICATOR_OFFSET) & 0xFF);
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
     * Indicates the side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Strategy Leg Ratio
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
        LegOpenCloseIndicator legOpenCloseIndicator = legOpenCloseIndicator();
        if (legOpenCloseIndicator == null) {
            builder.append("legOpenCloseIndicator=").append(legOpenCloseIndicatorRaw());
        }
        else {
            builder.append("legOpenCloseIndicator=").append(legOpenCloseIndicator.name());
        }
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
