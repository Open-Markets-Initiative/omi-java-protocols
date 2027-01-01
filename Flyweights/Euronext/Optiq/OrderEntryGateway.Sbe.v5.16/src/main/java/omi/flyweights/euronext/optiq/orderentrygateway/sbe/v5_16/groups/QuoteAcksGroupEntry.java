package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums.BuyRevisionFlag;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums.SellRevisionFlag;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Acks Group.
 *
 * <p>
 * QuoteAcks
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteAcksGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #bidOrderId()} starts, from the entry's start.
     */
    public static final int BID_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #offerOrderId()} starts, from the entry's start.
     */
    public static final int OFFER_ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 16;

    /**
     * Where {@link #emm()} starts, from the entry's start.
     */
    public static final int EMM_OFFSET = 20;

    /**
     * Where {@link #buyRevisionFlag()} starts, from the entry's start.
     */
    public static final int BUY_REVISION_FLAG_OFFSET = 21;

    /**
     * Where {@link #sellRevisionFlag()} starts, from the entry's start.
     */
    public static final int SELL_REVISION_FLAG_OFFSET = 22;

    /**
     * Where {@link #bidErrorCode()} starts, from the entry's start.
     */
    public static final int BID_ERROR_CODE_OFFSET = 23;

    /**
     * Where {@link #offerErrorCode()} starts, from the entry's start.
     */
    public static final int OFFER_ERROR_CODE_OFFSET = 25;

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
     * bidOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidOrderId() {
        return Codec.getLongLE(buffer, offset + BID_ORDER_ID_OFFSET);
    }

    /**
     * offerOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerOrderId() {
        return Codec.getLongLE(buffer, offset + OFFER_ORDER_ID_OFFSET);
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
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * buyRevisionFlag
     *
     * @return the value, or null when the protocol declares none for {@link #buyRevisionFlagRaw()}
     */
    public BuyRevisionFlag buyRevisionFlag() {
        return BuyRevisionFlag.get(buyRevisionFlagRaw());
    }

    /**
     * buyRevisionFlag
     *
     * @return the value as it was sent
     */
    public short buyRevisionFlagRaw() {
        return (short) (buffer.getByte(offset + BUY_REVISION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * sellRevisionFlag
     *
     * @return the value, or null when the protocol declares none for {@link #sellRevisionFlagRaw()}
     */
    public SellRevisionFlag sellRevisionFlag() {
        return SellRevisionFlag.get(sellRevisionFlagRaw());
    }

    /**
     * sellRevisionFlag
     *
     * @return the value as it was sent
     */
    public short sellRevisionFlagRaw() {
        return (short) (buffer.getByte(offset + SELL_REVISION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * bidErrorCode
     *
     * @return the value
     */
    public int bidErrorCode() {
        return Codec.getShortLE(buffer, offset + BID_ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * offerErrorCode
     *
     * @return the value
     */
    public int offerErrorCode() {
        return Codec.getShortLE(buffer, offset + OFFER_ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("bidOrderId=").append(Long.toUnsignedString(bidOrderId()));
        builder.append(", offerOrderId=").append(Long.toUnsignedString(offerOrderId()));
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        BuyRevisionFlag buyRevisionFlag = buyRevisionFlag();
        if (buyRevisionFlag == null) {
            builder.append(", buyRevisionFlag=").append(buyRevisionFlagRaw());
        }
        else {
            builder.append(", buyRevisionFlag=").append(buyRevisionFlag.name());
        }
        SellRevisionFlag sellRevisionFlag = sellRevisionFlag();
        if (sellRevisionFlag == null) {
            builder.append(", sellRevisionFlag=").append(sellRevisionFlagRaw());
        }
        else {
            builder.append(", sellRevisionFlag=").append(sellRevisionFlag.name());
        }
        builder.append(", bidErrorCode=").append(bidErrorCode());
        builder.append(", offerErrorCode=").append(offerErrorCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
