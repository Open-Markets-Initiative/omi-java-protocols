package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.enums.ImbalanceQtySide;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.enums.PriceQualifier;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.enums.PriceType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_18.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Price Updates Group.
 *
 * <p>
 * Prices
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PriceUpdatesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #priceType()} starts, from the entry's start.
     */
    public static final int PRICE_TYPE_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 1;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 5;

    /**
     * Where {@link #quantityOptional()} starts, from the entry's start.
     */
    public static final int QUANTITY_OPTIONAL_OFFSET = 13;

    /**
     * Where {@link #imbalanceQty()} starts, from the entry's start.
     */
    public static final int IMBALANCE_QTY_OFFSET = 21;

    /**
     * Where {@link #imbalanceQtySide()} starts, from the entry's start.
     */
    public static final int IMBALANCE_QTY_SIDE_OFFSET = 29;

    /**
     * Where {@link #priceQualifier()} starts, from the entry's start.
     */
    public static final int PRICE_QUALIFIER_OFFSET = 30;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PriceUpdatesGroupEntry() {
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
     * priceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * priceType
     *
     * @return the value as it was sent
     */
    public short priceTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * price
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantityOptional() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OPTIONAL_OFFSET);
    }

    /**
     * imbalanceQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long imbalanceQty() {
        return Codec.getLongLE(buffer, offset + IMBALANCE_QTY_OFFSET);
    }

    /**
     * imbalanceQtySide
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceQtySideRaw()}
     */
    public ImbalanceQtySide imbalanceQtySide() {
        return ImbalanceQtySide.get(imbalanceQtySideRaw());
    }

    /**
     * imbalanceQtySide
     *
     * @return the value as it was sent
     */
    public short imbalanceQtySideRaw() {
        return (short) (buffer.getByte(offset + IMBALANCE_QTY_SIDE_OFFSET) & 0xFF);
    }

    /**
     * priceQualifier
     *
     * @return the value, or null when the protocol declares none for {@link #priceQualifierRaw()}
     */
    public PriceQualifier priceQualifier() {
        return PriceQualifier.get(priceQualifierRaw());
    }

    /**
     * priceQualifier
     *
     * @return the value as it was sent
     */
    public short priceQualifierRaw() {
        return (short) (buffer.getByte(offset + PRICE_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append("priceType=").append(priceTypeRaw());
        }
        else {
            builder.append("priceType=").append(priceType.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", price=").append(price());
        builder.append(", quantityOptional=").append(Long.toUnsignedString(quantityOptional()));
        builder.append(", imbalanceQty=").append(Long.toUnsignedString(imbalanceQty()));
        ImbalanceQtySide imbalanceQtySide = imbalanceQtySide();
        if (imbalanceQtySide == null) {
            builder.append(", imbalanceQtySide=").append(imbalanceQtySideRaw());
        }
        else {
            builder.append(", imbalanceQtySide=").append(imbalanceQtySide.name());
        }
        PriceQualifier priceQualifier = priceQualifier();
        if (priceQualifier == null) {
            builder.append(", priceQualifier=").append(priceQualifierRaw());
        }
        else {
            builder.append(", priceQualifier=").append(priceQualifier.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
