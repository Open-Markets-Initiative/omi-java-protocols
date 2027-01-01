package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums.RfqSide;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Related Sym Group.
 *
 * <p>
 * Specifies the number of repeating symbols specified.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RelatedSymGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #orderQtyOptional()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 4;

    /**
     * Where {@link #rfqSide()} starts, from the entry's start.
     */
    public static final int RFQ_SIDE_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RelatedSymGroupEntry() {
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
     * Security ID as defined by CME. For the security ID list, see the security definition messages
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Order quantity. Mandatory for buy or sell but not required for cross
     *
     * @return the value
     */
    public long orderQtyOptional() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order side
     *
     * @return the value, or null when the protocol declares none for {@link #rfqSideRaw()}
     */
    public RfqSide rfqSide() {
        return RfqSide.get(rfqSideRaw());
    }

    /**
     * Order side
     *
     * @return the value as it was sent
     */
    public short rfqSideRaw() {
        return (short) (buffer.getByte(offset + RFQ_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", orderQtyOptional=").append(orderQtyOptional());
        RfqSide rfqSide = rfqSide();
        if (rfqSide == null) {
            builder.append(", rfqSide=").append(rfqSideRaw());
        }
        else {
            builder.append(", rfqSide=").append(rfqSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
