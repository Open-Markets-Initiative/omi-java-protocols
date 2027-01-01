package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.groups;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.LegSide;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Strategy Leg Definition.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StrategyLegDefinitionEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #legBodyLength()} starts, from the entry's start.
     */
    public static final int LEG_BODY_LENGTH_OFFSET = 0;

    /**
     * Where {@link #legMarketId()} starts, from the entry's start.
     */
    public static final int LEG_MARKET_ID_OFFSET = 1;

    /**
     * Where {@link #legUnderlyingMarketId()} starts, from the entry's start.
     */
    public static final int LEG_UNDERLYING_MARKET_ID_OFFSET = 5;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 9;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 11;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StrategyLegDefinitionEntry() {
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
     * Message length, including this field, for a leg
     *
     * @return the value
     */
    public short legBodyLength() {
        return (short) (buffer.getByte(offset + LEG_BODY_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Market Id of the futures leg market
     *
     * @return the value
     */
    public long legMarketId() {
        return Codec.getIntBE(buffer, offset + LEG_MARKET_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Futures market id of the underlying futures market
     *
     * @return the value
     */
    public long legUnderlyingMarketId() {
        return Codec.getIntBE(buffer, offset + LEG_UNDERLYING_MARKET_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of futures contracts per increment quantity
     *
     * @return the value
     */
    public int legRatio() {
        return Codec.getShortBE(buffer, offset + LEG_RATIO_OFFSET) & 0xFFFF;
    }

    /**
     * Side: Buy or Sell
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Side: Buy or Sell
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legBodyLength=").append(legBodyLength());
        builder.append(", legMarketId=").append(legMarketId());
        builder.append(", legUnderlyingMarketId=").append(legUnderlyingMarketId());
        builder.append(", legRatio=").append(legRatio());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
