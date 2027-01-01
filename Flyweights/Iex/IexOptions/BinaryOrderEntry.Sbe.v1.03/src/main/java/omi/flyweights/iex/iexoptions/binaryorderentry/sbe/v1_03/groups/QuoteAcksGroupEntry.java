package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.groups;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AckType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ReasonCodeOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.Side;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Acks Group.
 *
 * <p>
 * quoteAcks
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteAcksGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #orderIdOptional()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 5;

    /**
     * Where {@link #ackType()} starts, from the entry's start.
     */
    public static final int ACK_TYPE_OFFSET = 13;

    /**
     * Where {@link #pricePrice4Optional()} starts, from the entry's start.
     */
    public static final int PRICE_PRICE_4_OPTIONAL_OFFSET = 14;

    /**
     * The decimal places of {@link #pricePrice4Optional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_PRICE_4_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #orderQtyOptional()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 18;

    /**
     * Where {@link #reasonCodeOptional()} starts, from the entry's start.
     */
    public static final int REASON_CODE_OPTIONAL_OFFSET = 22;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteAcksGroupEntry() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * ackType
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * ackType
     *
     * @return the value as it was sent
     */
    public byte ackTypeRaw() {
        return buffer.getByte(offset + ACK_TYPE_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_PRICE_4_OPTIONAL_DECIMALS
     */
    public int pricePrice4Optional() {
        return Codec.getIntLE(buffer, offset + PRICE_PRICE_4_OPTIONAL_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQtyOptional() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * reasonCode
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeOptionalRaw()}
     */
    public ReasonCodeOptional reasonCodeOptional() {
        return ReasonCodeOptional.get(reasonCodeOptionalRaw());
    }

    /**
     * reasonCode
     *
     * @return the value as it was sent
     */
    public short reasonCodeOptionalRaw() {
        return (short) (buffer.getByte(offset + REASON_CODE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("instrumentId=").append(instrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        builder.append(", pricePrice4Optional=").append(pricePrice4Optional());
        builder.append(", orderQtyOptional=").append(orderQtyOptional());
        ReasonCodeOptional reasonCodeOptional = reasonCodeOptional();
        if (reasonCodeOptional == null) {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptionalRaw());
        }
        else {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptional.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
