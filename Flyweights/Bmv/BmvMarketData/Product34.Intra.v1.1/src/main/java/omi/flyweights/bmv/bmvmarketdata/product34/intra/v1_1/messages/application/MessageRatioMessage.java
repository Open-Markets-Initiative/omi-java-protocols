package omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.TextView;

/**
 * Represents the MessageRatioMessage message from the Product34 protocol.
 *
 * <p>
 * Message to trade ratio conversion.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MessageRatioMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Message Ratio Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 0;

    /**
     * Where {@link #messages()} starts, from the message's start.
     */
    public static final int MESSAGES_OFFSET = 1;

    /**
     * Where {@link #messagesBid()} starts, from the message's start.
     */
    public static final int MESSAGES_BID_OFFSET = 5;

    /**
     * Where {@link #messagesAsk()} starts, from the message's start.
     */
    public static final int MESSAGES_ASK_OFFSET = 9;

    /**
     * Where {@link #messagesModified()} starts, from the message's start.
     */
    public static final int MESSAGES_MODIFIED_OFFSET = 13;

    /**
     * Where {@link #messagesCanceled()} starts, from the message's start.
     */
    public static final int MESSAGES_CANCELED_OFFSET = 17;

    /**
     * Where {@link #trades()} starts, from the message's start.
     */
    public static final int TRADES_OFFSET = 21;

    /**
     * Where {@link #ratio()} starts, from the message's start.
     */
    public static final int RATIO_OFFSET = 25;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 29;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 30;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 31;

    /**
     * Where {@link #indices()} starts, from the message's start.
     */
    public static final int INDICES_OFFSET = 35;

    private final TextView indicesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MessageRatioMessage() {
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
     * M-BMV I-BIVA
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * M-BMV I-BIVA
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Number of messages received
     *
     * @return the value
     */
    public int messages() {
        return Codec.getIntBE(buffer, offset + MESSAGES_OFFSET);
    }

    /**
     * Bid quotes messages received
     *
     * @return the value
     */
    public int messagesBid() {
        return Codec.getIntBE(buffer, offset + MESSAGES_BID_OFFSET);
    }

    /**
     * Ask quotes messages received
     *
     * @return the value
     */
    public int messagesAsk() {
        return Codec.getIntBE(buffer, offset + MESSAGES_ASK_OFFSET);
    }

    /**
     * Number of modified messages
     *
     * @return the value
     */
    public int messagesModified() {
        return Codec.getIntBE(buffer, offset + MESSAGES_MODIFIED_OFFSET);
    }

    /**
     * Number of canceled messages
     *
     * @return the value
     */
    public int messagesCanceled() {
        return Codec.getIntBE(buffer, offset + MESSAGES_CANCELED_OFFSET);
    }

    /**
     * Total number of trades
     *
     * @return the value
     */
    public int trades() {
        return Codec.getIntBE(buffer, offset + TRADES_OFFSET);
    }

    /**
     * Message to trade conversion ratio
     *
     * @return the value
     */
    public int ratio() {
        return Codec.getIntBE(buffer, offset + RATIO_OFFSET);
    }

    /**
     * L-Local / G-Global / T-ETF’s / F-REIT’s
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * L-Local / G-Global / T-ETF’s / F-REIT’s
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the value
     */
    public byte sector() {
        return buffer.getByte(offset + SECTOR_OFFSET);
    }

    /**
     * Unique code during instruments life
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * See Indices Samples Catalog on the Connections and Appendix document
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indices() {
        return indicesView.wrap(buffer, offset + INDICES_OFFSET);
    }

    /**
     * See Indices Samples Catalog on the Connections and Appendix document
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indicesRaw() {
        return (Codec.getShortBE(buffer, offset + INDICES_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Origin origin = origin();
        if (origin == null) {
            builder.append("origin=").append(originRaw());
        }
        else {
            builder.append("origin=").append(origin.name());
        }
        builder.append(", messages=").append(messages());
        builder.append(", messagesBid=").append(messagesBid());
        builder.append(", messagesAsk=").append(messagesAsk());
        builder.append(", messagesModified=").append(messagesModified());
        builder.append(", messagesCanceled=").append(messagesCanceled());
        builder.append(", trades=").append(trades());
        builder.append(", ratio=").append(ratio());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", sector=").append(sector());
        builder.append(", instrumentNumber=").append(instrumentNumber());
        builder.append(", indices=").append(indices());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
