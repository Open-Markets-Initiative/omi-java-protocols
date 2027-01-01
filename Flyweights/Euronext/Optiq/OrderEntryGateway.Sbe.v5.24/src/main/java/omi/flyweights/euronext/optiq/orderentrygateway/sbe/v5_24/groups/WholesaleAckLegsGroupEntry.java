package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.LegSideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Wholesale Ack Legs Group.
 *
 * <p>
 * WholesaleAckLegsRep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class WholesaleAckLegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #legSymbolIndex()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #legBidOrderId()} starts, from the entry's start.
     */
    public static final int LEG_BID_ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #legOfferOrderId()} starts, from the entry's start.
     */
    public static final int LEG_OFFER_ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #legSideOptional()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #legErrorCode()} starts, from the entry's start.
     */
    public static final int LEG_ERROR_CODE_OFFSET = 21;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public WholesaleAckLegsGroupEntry() {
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
     * legSymbolIndex
     *
     * @return the value
     */
    public long legSymbolIndex() {
        return Codec.getIntLE(buffer, offset + LEG_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * legBidOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legBidOrderId() {
        return Codec.getLongLE(buffer, offset + LEG_BID_ORDER_ID_OFFSET);
    }

    /**
     * legOfferOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legOfferOrderId() {
        return Codec.getLongLE(buffer, offset + LEG_OFFER_ORDER_ID_OFFSET);
    }

    /**
     * legSide
     *
     * @return the value, or null when the protocol declares none for {@link #legSideOptionalRaw()}
     */
    public LegSideOptional legSideOptional() {
        return LegSideOptional.get(legSideOptionalRaw());
    }

    /**
     * legSide
     *
     * @return the value as it was sent
     */
    public short legSideOptionalRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * legErrorCode
     *
     * @return the value
     */
    public int legErrorCode() {
        return Codec.getShortLE(buffer, offset + LEG_ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSymbolIndex=").append(legSymbolIndex());
        builder.append(", legBidOrderId=").append(Long.toUnsignedString(legBidOrderId()));
        builder.append(", legOfferOrderId=").append(Long.toUnsignedString(legOfferOrderId()));
        LegSideOptional legSideOptional = legSideOptional();
        if (legSideOptional == null) {
            builder.append(", legSideOptional=").append(legSideOptionalRaw());
        }
        else {
            builder.append(", legSideOptional=").append(legSideOptional.name());
        }
        builder.append(", legErrorCode=").append(legErrorCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
