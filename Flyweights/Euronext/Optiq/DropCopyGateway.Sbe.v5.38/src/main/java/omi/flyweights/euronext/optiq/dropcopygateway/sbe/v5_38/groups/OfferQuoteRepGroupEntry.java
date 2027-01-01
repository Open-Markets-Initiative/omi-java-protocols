package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.SellRevisionFlag;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Offer Quote Rep Group.
 *
 * <p>
 * OfferQuoterep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OfferQuoteRepGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #offerSize()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_OFFSET = 0;

    /**
     * Where {@link #offerPx()} starts, from the entry's start.
     */
    public static final int OFFER_PX_OFFSET = 8;

    /**
     * Where {@link #offerQuotePriority()} starts, from the entry's start.
     */
    public static final int OFFER_QUOTE_PRIORITY_OFFSET = 16;

    /**
     * Where {@link #offerOrderId()} starts, from the entry's start.
     */
    public static final int OFFER_ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #sellRevisionFlag()} starts, from the entry's start.
     */
    public static final int SELL_REVISION_FLAG_OFFSET = 32;

    /**
     * Where {@link #offerErrorCode()} starts, from the entry's start.
     */
    public static final int OFFER_ERROR_CODE_OFFSET = 33;

    /**
     * Where {@link #offerOeSessionId()} starts, from the entry's start.
     */
    public static final int OFFER_OE_SESSION_ID_OFFSET = 35;

    /**
     * Where {@link #rfeAnswerOptional()} starts, from the entry's start.
     */
    public static final int RFE_ANSWER_OPTIONAL_OFFSET = 43;

    /**
     * Where {@link #offerLeavesQuantity()} starts, from the entry's start.
     */
    public static final int OFFER_LEAVES_QUANTITY_OFFSET = 44;

    /**
     * Where {@link #offerPreviousSize()} starts, from the entry's start.
     */
    public static final int OFFER_PREVIOUS_SIZE_OFFSET = 52;

    /**
     * Where {@link #offerPreviousPx()} starts, from the entry's start.
     */
    public static final int OFFER_PREVIOUS_PX_OFFSET = 60;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OfferQuoteRepGroupEntry() {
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
     * offerSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerSize() {
        return Codec.getLongLE(buffer, offset + OFFER_SIZE_OFFSET);
    }

    /**
     * offerPx
     *
     * @return the value
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * offerQuotePriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerQuotePriority() {
        return Codec.getLongLE(buffer, offset + OFFER_QUOTE_PRIORITY_OFFSET);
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
     * offerErrorCode
     *
     * @return the value
     */
    public int offerErrorCode() {
        return Codec.getShortLE(buffer, offset + OFFER_ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * offerOESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerOeSessionId() {
        return Codec.getLongLE(buffer, offset + OFFER_OE_SESSION_ID_OFFSET);
    }

    /**
     * rFEAnswer
     *
     * @return the value
     */
    public short rfeAnswerOptional() {
        return (short) (buffer.getByte(offset + RFE_ANSWER_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * offerLeavesQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerLeavesQuantity() {
        return Codec.getLongLE(buffer, offset + OFFER_LEAVES_QUANTITY_OFFSET);
    }

    /**
     * offerPreviousSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerPreviousSize() {
        return Codec.getLongLE(buffer, offset + OFFER_PREVIOUS_SIZE_OFFSET);
    }

    /**
     * offerPreviousPx
     *
     * @return the value
     */
    public long offerPreviousPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PREVIOUS_PX_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("offerSize=").append(Long.toUnsignedString(offerSize()));
        builder.append(", offerPx=").append(offerPx());
        builder.append(", offerQuotePriority=").append(Long.toUnsignedString(offerQuotePriority()));
        builder.append(", offerOrderId=").append(Long.toUnsignedString(offerOrderId()));
        SellRevisionFlag sellRevisionFlag = sellRevisionFlag();
        if (sellRevisionFlag == null) {
            builder.append(", sellRevisionFlag=").append(sellRevisionFlagRaw());
        }
        else {
            builder.append(", sellRevisionFlag=").append(sellRevisionFlag.name());
        }
        builder.append(", offerErrorCode=").append(offerErrorCode());
        builder.append(", offerOeSessionId=").append(Long.toUnsignedString(offerOeSessionId()));
        builder.append(", rfeAnswerOptional=").append(rfeAnswerOptional());
        builder.append(", offerLeavesQuantity=").append(Long.toUnsignedString(offerLeavesQuantity()));
        builder.append(", offerPreviousSize=").append(Long.toUnsignedString(offerPreviousSize()));
        builder.append(", offerPreviousPx=").append(offerPreviousPx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
