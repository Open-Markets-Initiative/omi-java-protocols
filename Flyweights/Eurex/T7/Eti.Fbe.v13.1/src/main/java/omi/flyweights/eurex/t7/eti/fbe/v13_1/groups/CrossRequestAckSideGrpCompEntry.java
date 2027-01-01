package omi.flyweights.eurex.t7.eti.fbe.v13_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.InputSource;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Cross Request Ack Side Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CrossRequestAckSideGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #orderId()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the entry's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #inputSource()} starts, from the entry's start.
     */
    public static final int INPUT_SOURCE_OFFSET = 16;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 17;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CrossRequestAckSideGrpCompEntry() {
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
     * Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Input Source
     *
     * @return the value, or null when the protocol declares none for {@link #inputSourceRaw()}
     */
    public InputSource inputSource() {
        return InputSource.get(inputSourceRaw());
    }

    /**
     * Input Source
     *
     * @return the value as it was sent
     */
    public short inputSourceRaw() {
        return (short) (buffer.getByte(offset + INPUT_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        InputSource inputSource = inputSource();
        if (inputSource == null) {
            builder.append(", inputSource=").append(inputSourceRaw());
        }
        else {
            builder.append(", inputSource=").append(inputSource.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
