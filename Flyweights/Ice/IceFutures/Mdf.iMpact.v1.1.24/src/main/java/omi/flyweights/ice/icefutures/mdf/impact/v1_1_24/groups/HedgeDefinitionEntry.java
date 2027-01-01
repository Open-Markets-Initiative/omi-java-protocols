package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.groups;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.HedgeSide;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Hedge Definition.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class HedgeDefinitionEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #hedgeBodyLength()} starts, from the entry's start.
     */
    public static final int HEDGE_BODY_LENGTH_OFFSET = 0;

    /**
     * Where {@link #hedgeMarketId()} starts, from the entry's start.
     */
    public static final int HEDGE_MARKET_ID_OFFSET = 1;

    /**
     * Where {@link #hedgeSecurityType()} starts, from the entry's start.
     */
    public static final int HEDGE_SECURITY_TYPE_OFFSET = 5;

    /**
     * Where {@link #hedgeSide()} starts, from the entry's start.
     */
    public static final int HEDGE_SIDE_OFFSET = 6;

    /**
     * Where {@link #hedgePrice()} starts, from the entry's start.
     */
    public static final int HEDGE_PRICE_OFFSET = 7;

    /**
     * Where {@link #hedgePriceDenominator()} starts, from the entry's start.
     */
    public static final int HEDGE_PRICE_DENOMINATOR_OFFSET = 15;

    /**
     * Where {@link #hedgeDelta()} starts, from the entry's start.
     */
    public static final int HEDGE_DELTA_OFFSET = 16;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public HedgeDefinitionEntry() {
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
     * Message length, including this field, for a hedge
     *
     * @return the value
     */
    public short hedgeBodyLength() {
        return (short) (buffer.getByte(offset + HEDGE_BODY_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Future’s market id of the hedge
     *
     * @return the value
     */
    public long hedgeMarketId() {
        return Codec.getIntBE(buffer, offset + HEDGE_MARKET_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Hedge security Type
     *
     * @return the character
     */
    public char hedgeSecurityType() {
        return (char) (buffer.getByte(offset + HEDGE_SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Hedge Side
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeSideRaw()}
     */
    public HedgeSide hedgeSide() {
        return HedgeSide.get(hedgeSideRaw());
    }

    /**
     * Hedge Side
     *
     * @return the value as it was sent
     */
    public char hedgeSideRaw() {
        return (char) (buffer.getByte(offset + HEDGE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Hedge Price
     *
     * @return the value
     */
    public long hedgePrice() {
        return Codec.getLongBE(buffer, offset + HEDGE_PRICE_OFFSET);
    }

    /**
     * Hedge Price Denominator
     *
     * @return the character
     */
    public char hedgePriceDenominator() {
        return (char) (buffer.getByte(offset + HEDGE_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * Hedge Delta
     *
     * @return the value
     */
    public int hedgeDelta() {
        return Codec.getShortBE(buffer, offset + HEDGE_DELTA_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("hedgeBodyLength=").append(hedgeBodyLength());
        builder.append(", hedgeMarketId=").append(hedgeMarketId());
        builder.append(", hedgeSecurityType=").append(hedgeSecurityType());
        HedgeSide hedgeSide = hedgeSide();
        if (hedgeSide == null) {
            builder.append(", hedgeSide=").append(hedgeSideRaw());
        }
        else {
            builder.append(", hedgeSide=").append(hedgeSide.name());
        }
        builder.append(", hedgePrice=").append(hedgePrice());
        builder.append(", hedgePriceDenominator=").append(hedgePriceDenominator());
        builder.append(", hedgeDelta=").append(hedgeDelta());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
