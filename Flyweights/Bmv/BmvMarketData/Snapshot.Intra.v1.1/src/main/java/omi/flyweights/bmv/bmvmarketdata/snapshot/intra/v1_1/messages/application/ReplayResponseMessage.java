package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.MarketDataGroup;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.ReplayResponseStatus;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the ReplayResponseMessage message from the Snapshot protocol.
 *
 * <p>
 * Answers a replay request; the replayed messages follow an accepted one.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #marketDataGroup()} starts, from the message's start.
     */
    public static final int MARKET_DATA_GROUP_OFFSET = 0;

    /**
     * Where {@link #firstMessage()} starts, from the message's start.
     */
    public static final int FIRST_MESSAGE_OFFSET = 1;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 5;

    /**
     * Where {@link #replayResponseStatus()} starts, from the message's start.
     */
    public static final int REPLAY_RESPONSE_STATUS_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayResponseMessage() {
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
     * See Market Data Groups Catalog
     *
     * @return the value, or null when the protocol declares none for {@link #marketDataGroupRaw()}
     */
    public MarketDataGroup marketDataGroup() {
        return MarketDataGroup.get(marketDataGroupRaw());
    }

    /**
     * See Market Data Groups Catalog
     *
     * @return the value as it was sent
     */
    public byte marketDataGroupRaw() {
        return buffer.getByte(offset + MARKET_DATA_GROUP_OFFSET);
    }

    /**
     * Sequence number of the first message intended to recover
     *
     * @return the value
     */
    public int firstMessage() {
        return Codec.getIntBE(buffer, offset + FIRST_MESSAGE_OFFSET);
    }

    /**
     * Quantity of requested messages
     *
     * @return the value
     */
    public short quantity() {
        return Codec.getShortBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Replay status (Document label: Status)
     *
     * @return the value, or null when the protocol declares none for {@link #replayResponseStatusRaw()}
     */
    public ReplayResponseStatus replayResponseStatus() {
        return ReplayResponseStatus.get(replayResponseStatusRaw());
    }

    /**
     * Replay status (Document label: Status)
     *
     * @return the value as it was sent
     */
    public char replayResponseStatusRaw() {
        return (char) (buffer.getByte(offset + REPLAY_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketDataGroup marketDataGroup = marketDataGroup();
        if (marketDataGroup == null) {
            builder.append("marketDataGroup=").append(marketDataGroupRaw());
        }
        else {
            builder.append("marketDataGroup=").append(marketDataGroup.name());
        }
        builder.append(", firstMessage=").append(firstMessage());
        builder.append(", quantity=").append(quantity());
        ReplayResponseStatus replayResponseStatus = replayResponseStatus();
        if (replayResponseStatus == null) {
            builder.append(", replayResponseStatus=").append(replayResponseStatusRaw());
        }
        else {
            builder.append(", replayResponseStatus=").append(replayResponseStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
