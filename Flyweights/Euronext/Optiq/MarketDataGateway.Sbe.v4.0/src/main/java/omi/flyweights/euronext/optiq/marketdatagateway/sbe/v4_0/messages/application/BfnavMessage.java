package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_0.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_0.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_0.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_0.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_0.types.TextView;

/**
 * Represents the BfnavMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * BFNAVMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BfnavMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bfnav Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 109;

    /**
     * Where {@link #mdSeqNumOptional()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #bidOfferDateTimeOptional()} starts, from the message's start.
     */
    public static final int BID_OFFER_DATE_TIME_OPTIONAL_OFFSET = 13;

    /**
     * Where {@link #mifidTransactionId()} starts, from the message's start.
     */
    public static final int MIFID_TRANSACTION_ID_OFFSET = 21;

    /**
     * Where {@link #mmtModificationIndicator()} starts, from the message's start.
     */
    public static final int MMT_MODIFICATION_INDICATOR_OFFSET = 73;

    /**
     * Where {@link #navPrice()} starts, from the message's start.
     */
    public static final int NAV_PRICE_OFFSET = 77;

    /**
     * Where {@link #eventTimeOptional()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OPTIONAL_OFFSET = 85;

    /**
     * Where {@link #navBidPrice()} starts, from the message's start.
     */
    public static final int NAV_BID_PRICE_OFFSET = 93;

    /**
     * Where {@link #navOfferPrice()} starts, from the message's start.
     */
    public static final int NAV_OFFER_PRICE_OFFSET = 101;

    private final TextView mifidTransactionIdView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView mmtModificationIndicatorView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BfnavMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNumOptional() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OPTIONAL_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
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
     * bidOfferDateTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidOfferDateTimeOptional() {
        return Codec.getLongLE(buffer, offset + BID_OFFER_DATE_TIME_OPTIONAL_OFFSET);
    }

    /**
     * miFIDTransactionID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidTransactionId() {
        return mifidTransactionIdView.wrap(buffer, offset + MIFID_TRANSACTION_ID_OFFSET);
    }

    /**
     * mMTModificationIndicator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mmtModificationIndicator() {
        return mmtModificationIndicatorView.wrap(buffer, offset + MMT_MODIFICATION_INDICATOR_OFFSET);
    }

    /**
     * mMTModificationIndicator
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mmtModificationIndicatorRaw() {
        return (Codec.getIntBE(buffer, offset + MMT_MODIFICATION_INDICATOR_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * nAVPrice
     *
     * @return the value
     */
    public long navPrice() {
        return Codec.getLongLE(buffer, offset + NAV_PRICE_OFFSET);
    }

    /**
     * eventTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventTimeOptional() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * nAVBidPrice
     *
     * @return the value
     */
    public long navBidPrice() {
        return Codec.getLongLE(buffer, offset + NAV_BID_PRICE_OFFSET);
    }

    /**
     * nAVOfferPrice
     *
     * @return the value
     */
    public long navOfferPrice() {
        return Codec.getLongLE(buffer, offset + NAV_OFFER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNumOptional=").append(Long.toUnsignedString(mdSeqNumOptional()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", bidOfferDateTimeOptional=").append(Long.toUnsignedString(bidOfferDateTimeOptional()));
        builder.append(", mifidTransactionId=").append(mifidTransactionId());
        builder.append(", mmtModificationIndicator=").append(mmtModificationIndicator());
        builder.append(", navPrice=").append(navPrice());
        builder.append(", eventTimeOptional=").append(Long.toUnsignedString(eventTimeOptional()));
        builder.append(", navBidPrice=").append(navBidPrice());
        builder.append(", navOfferPrice=").append(navOfferPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
