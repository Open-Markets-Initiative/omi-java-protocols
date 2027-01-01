package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.groups;

import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums.LegOptionKind;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums.LegSide;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Strategy Legs.
 *
 * <p>
 * Leg information of the Complex Order Strategy message, 32 bytes per leg at offset 32n + 45
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StrategyLegsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #legOptionId()} starts, from the entry's start.
     */
    public static final int LEG_OPTION_ID_OFFSET = 0;

    /**
     * Where {@link #legSecuritySymbol()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #legExpiration()} starts, from the entry's start.
     */
    public static final int LEG_EXPIRATION_OFFSET = 12;

    /**
     * Where {@link #legStrikePrice()} starts, from the entry's start.
     */
    public static final int LEG_STRIKE_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #legStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #legOptionKind()} starts, from the entry's start.
     */
    public static final int LEG_OPTION_KIND_OFFSET = 18;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 19;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 20;

    private final TextView legSecuritySymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StrategyLegsEntry() {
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
     * Option id for this leg (matches with id in the options directory message). Zero for stock leg.
     *
     * @return the value
     */
    public long legOptionId() {
        return Codec.getIntBE(buffer, offset + LEG_OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option root symbol. Blank for a stock leg (use underlying symbol instead).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView legSecuritySymbol() {
        return legSecuritySymbolView.wrap(buffer, offset + LEG_SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Option root symbol. Blank for a stock leg (use underlying symbol instead).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long legSecuritySymbolRaw() {
        return Codec.getLongBE(buffer, offset + LEG_SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Leg expiration date packed into 2 bytes: Bits 0-6 = Year (0-99), Bits 7-10 = Month (1-12), Bits 11-15 = Day (1-31); bit 15 is the least significant bit
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short legExpiration() {
        return Codec.getShortBE(buffer, offset + LEG_EXPIRATION_OFFSET);
    }

    /**
     * Day (1-31): document bits 11-15
     *
     * @return bits 0 through 4 of {@link #legExpiration()}
     */
    public int legExpirationLegExpirationDay() {
        return (int) (legExpiration() & 0x1FL);
    }

    /**
     * Month (1-12): document bits 7-10
     *
     * @return bits 5 through 8 of {@link #legExpiration()}
     */
    public int legExpirationLegExpirationMonth() {
        return (int) ((legExpiration() >>> 5) & 0xFL);
    }

    /**
     * Year (0-99): document bits 0-6
     *
     * @return bits 9 through 15 of {@link #legExpiration()}
     */
    public int legExpirationLegExpirationYear() {
        return (int) ((legExpiration() >>> 9) & 0x7FL);
    }

    /**
     * Strike price of the option: fixed point with 4 decimal digits. Zero for stock leg.
     *
     * @return the raw integer, the value times ten to the power of LEG_STRIKE_PRICE_DECIMALS
     */
    public long legStrikePrice() {
        return Codec.getIntBE(buffer, offset + LEG_STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * C = Call, P = Put, space = Stock leg
     *
     * @return the value, or null when the protocol declares none for {@link #legOptionKindRaw()}
     */
    public LegOptionKind legOptionKind() {
        return LegOptionKind.get(legOptionKindRaw());
    }

    /**
     * C = Call, P = Put, space = Stock leg
     *
     * @return the value as it was sent
     */
    public char legOptionKindRaw() {
        return (char) (buffer.getByte(offset + LEG_OPTION_KIND_OFFSET) & 0xFF);
    }

    /**
     * B = Leg is on buy side, S = Leg is on sell side
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * B = Leg is on buy side, S = Leg is on sell side
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Strategy leg ratio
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
        builder.append("legOptionId=").append(legOptionId());
        builder.append(", legSecuritySymbol=").append(legSecuritySymbol());
        builder.append(", legExpiration=").append(legExpiration());
        builder.append(", legStrikePrice=").append(legStrikePrice());
        LegOptionKind legOptionKind = legOptionKind();
        if (legOptionKind == null) {
            builder.append(", legOptionKind=").append(legOptionKindRaw());
        }
        else {
            builder.append(", legOptionKind=").append(legOptionKind.name());
        }
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legRatio=").append(legRatio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
