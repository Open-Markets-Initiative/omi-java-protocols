package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.TextView;

/**
 * Represents the MarketIndexReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * Bhavcopy market index report
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketIndexReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Index Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #messageType()} starts, from the message's start.
     */
    public static final int MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #indexName()} starts, from the message's start.
     */
    public static final int INDEX_NAME_OFFSET = 1;

    /**
     * Where {@link #marketOpeningIndex()} starts, from the message's start.
     */
    public static final int MARKET_OPENING_INDEX_OFFSET = 16;

    /**
     * Where {@link #marketHighIndex()} starts, from the message's start.
     */
    public static final int MARKET_HIGH_INDEX_OFFSET = 18;

    /**
     * Where {@link #marketLowIndex()} starts, from the message's start.
     */
    public static final int MARKET_LOW_INDEX_OFFSET = 20;

    /**
     * Where {@link #marketClosingIndex()} starts, from the message's start.
     */
    public static final int MARKET_CLOSING_INDEX_OFFSET = 22;

    /**
     * Where {@link #marketStartIndex()} starts, from the message's start.
     */
    public static final int MARKET_START_INDEX_OFFSET = 24;

    private final TextView indexNameView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketIndexReportMessage() {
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
     * Selects the record carried and the trading session
     *
     * @return the character
     */
    public char messageType() {
        return (char) (buffer.getByte(offset + MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Name of the index
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexName() {
        return indexNameView.wrap(buffer, offset + INDEX_NAME_OFFSET);
    }

    /**
     * Opening index
     *
     * @return the value
     */
    public short marketOpeningIndex() {
        return Codec.getShortBE(buffer, offset + MARKET_OPENING_INDEX_OFFSET);
    }

    /**
     * Highest index
     *
     * @return the value
     */
    public short marketHighIndex() {
        return Codec.getShortBE(buffer, offset + MARKET_HIGH_INDEX_OFFSET);
    }

    /**
     * Lowest index
     *
     * @return the value
     */
    public short marketLowIndex() {
        return Codec.getShortBE(buffer, offset + MARKET_LOW_INDEX_OFFSET);
    }

    /**
     * Closing index
     *
     * @return the value
     */
    public short marketClosingIndex() {
        return Codec.getShortBE(buffer, offset + MARKET_CLOSING_INDEX_OFFSET);
    }

    /**
     * Index at start
     *
     * @return the value
     */
    public short marketStartIndex() {
        return Codec.getShortBE(buffer, offset + MARKET_START_INDEX_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageType=").append(messageType());
        builder.append(", indexName=").append(indexName());
        builder.append(", marketOpeningIndex=").append(marketOpeningIndex());
        builder.append(", marketHighIndex=").append(marketHighIndex());
        builder.append(", marketLowIndex=").append(marketLowIndex());
        builder.append(", marketClosingIndex=").append(marketClosingIndex());
        builder.append(", marketStartIndex=").append(marketStartIndex());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
