package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.enums.QuoteUpdateType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_31.types.TextView;

/**
 * Represents the ApaQuotesMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * APAQuotesMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApaQuotesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Apa Quotes Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * Where {@link #mdSeqNumOptional()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #mifidInstrumentIdType()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_TYPE_OFFSET = 9;

    /**
     * Where {@link #mifidInstrumentId()} starts, from the message's start.
     */
    public static final int MIFID_INSTRUMENT_ID_OFFSET = 13;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 25;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 29;

    /**
     * Where {@link #leiCode()} starts, from the message's start.
     */
    public static final int LEI_CODE_OFFSET = 32;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 52;

    /**
     * Where {@link #quoteUpdateType()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATE_TYPE_OFFSET = 60;

    /**
     * Where {@link #mifidPrice()} starts, from the message's start.
     */
    public static final int MIFID_PRICE_OFFSET = 61;

    /**
     * Where {@link #mifidQuantity()} starts, from the message's start.
     */
    public static final int MIFID_QUANTITY_OFFSET = 81;

    /**
     * Where {@link #apaOrigin()} starts, from the message's start.
     */
    public static final int APA_ORIGIN_OFFSET = 101;

    private final TextView mifidInstrumentIdTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView mifidInstrumentIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView leiCodeView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mifidPriceView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView mifidQuantityView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView apaOriginView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApaQuotesMessage() {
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
     * mifidInstrumentIdType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidInstrumentIdType() {
        return mifidInstrumentIdTypeView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OFFSET);
    }

    /**
     * mifidInstrumentIdType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mifidInstrumentIdTypeRaw() {
        return (Codec.getIntBE(buffer, offset + MIFID_INSTRUMENT_ID_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * mifidInstrumentID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidInstrumentId() {
        return mifidInstrumentIdView.wrap(buffer, offset + MIFID_INSTRUMENT_ID_OFFSET);
    }

    /**
     * mIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * mIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * lEICode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leiCode() {
        return leiCodeView.wrap(buffer, offset + LEI_CODE_OFFSET);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * quoteUpdateType
     *
     * @return the value, or null when the protocol declares none for {@link #quoteUpdateTypeRaw()}
     */
    public QuoteUpdateType quoteUpdateType() {
        return QuoteUpdateType.get(quoteUpdateTypeRaw());
    }

    /**
     * quoteUpdateType
     *
     * @return the value as it was sent
     */
    public short quoteUpdateTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_UPDATE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * mifidPrice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidPrice() {
        return mifidPriceView.wrap(buffer, offset + MIFID_PRICE_OFFSET);
    }

    /**
     * mifidQuantity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mifidQuantity() {
        return mifidQuantityView.wrap(buffer, offset + MIFID_QUANTITY_OFFSET);
    }

    /**
     * aPAOrigin
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView apaOrigin() {
        return apaOriginView.wrap(buffer, offset + APA_ORIGIN_OFFSET);
    }

    /**
     * aPAOrigin
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long apaOriginRaw() {
        return (Codec.getIntBE(buffer, offset + APA_ORIGIN_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNumOptional=").append(Long.toUnsignedString(mdSeqNumOptional()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", mifidInstrumentIdType=").append(mifidInstrumentIdType());
        builder.append(", mifidInstrumentId=").append(mifidInstrumentId());
        builder.append(", mic=").append(mic());
        builder.append(", currency=").append(currency());
        builder.append(", leiCode=").append(leiCode());
        builder.append(", eventTime=").append(eventTime());
        QuoteUpdateType quoteUpdateType = quoteUpdateType();
        if (quoteUpdateType == null) {
            builder.append(", quoteUpdateType=").append(quoteUpdateTypeRaw());
        }
        else {
            builder.append(", quoteUpdateType=").append(quoteUpdateType.name());
        }
        builder.append(", mifidPrice=").append(mifidPrice());
        builder.append(", mifidQuantity=").append(mifidQuantity());
        builder.append(", apaOrigin=").append(apaOrigin());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
