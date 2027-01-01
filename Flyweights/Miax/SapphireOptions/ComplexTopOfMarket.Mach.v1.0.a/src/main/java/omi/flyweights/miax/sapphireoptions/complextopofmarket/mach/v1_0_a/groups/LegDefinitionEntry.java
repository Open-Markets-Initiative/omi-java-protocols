package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.groups;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums.LegSide;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Leg Definition.
 *
 * <p>
 * Complex Strategy Number of Legs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegDefinitionEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #productId()} starts, from the entry's start.
     */
    public static final int PRODUCT_ID_OFFSET = 0;

    /**
     * Where {@link #legRatioQty()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_OFFSET = 4;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegDefinitionEntry() {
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
     * Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ratio of this individual leg. Number of option contracts or Number of stock shares for this leg is: LegRatioQty * OrderQty
     *
     * @return the value
     */
    public long legRatioQty() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The side of this individual leg
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * The side of this individual leg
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
        builder.append("productId=").append(productId());
        builder.append(", legRatioQty=").append(legRatioQty());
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
