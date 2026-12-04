package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.enums.BqMoreFlag;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.enums.BrokerSide;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.groups.BqItemEntry;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.groups.BqItemList;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Message;

/**
 * Represents the BrokerQueueMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * The Broker Queue message contains the priority list of the (max) top 40 broker IDs for a given side, and is generated whenever any of the entries in the list are modified. Entries are ordered according to distance away from the best price. Spread level entries are marked with Type set to 'S'.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BrokerQueueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broker Queue Message";

    /**
     * The least length of the message in bytes, with no Bq Item entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #itemCount()} starts, from the message's start.
     */
    public static final int ITEM_COUNT_OFFSET = 4;

    /**
     * Where {@link #brokerSide()} starts, from the message's start.
     */
    public static final int BROKER_SIDE_OFFSET = 5;

    /**
     * Where {@link #bqMoreFlag()} starts, from the message's start.
     */
    public static final int BQ_MORE_FLAG_OFFSET = 7;

    /**
     * Where {@link #bqItem()} starts, from the message's start.
     */
    public static final int BQ_ITEM_OFFSET = 8;

    private final BqItemList bqItemList = new BqItemList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BrokerQueueMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Bq Item entries as {@link #itemCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = BQ_ITEM_OFFSET + (long) itemCount() * BqItemEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Uniquely identifies a security available for trading.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of items in the message. 0 to 40.
     *
     * @return the value
     */
    public short itemCount() {
        return (short) (buffer.getByte(offset + ITEM_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Side of the order (PDF field "Side"; renamed to BQSide to disambiguate from the Bid/Offer Side used in other order-book messages).
     *
     * @return the value, or null when the protocol declares none for {@link #brokerSideRaw()}
     */
    public BrokerSide brokerSide() {
        return BrokerSide.get(brokerSideRaw());
    }

    /**
     * Side of the order (PDF field "Side"; renamed to BQSide to disambiguate from the Bid/Offer Side used in other order-book messages).
     *
     * @return the value as it was sent
     */
    public int brokerSideRaw() {
        return Codec.getShortLE(buffer, offset + BROKER_SIDE_OFFSET) & 0xFFFF;
    }

    /**
     * Flag indicating if there are more broker numbers in the queue.
     *
     * @return the value, or null when the protocol declares none for {@link #bqMoreFlagRaw()}
     */
    public BqMoreFlag bqMoreFlag() {
        return BqMoreFlag.get(bqMoreFlagRaw());
    }

    /**
     * Flag indicating if there are more broker numbers in the queue.
     *
     * @return the value as it was sent
     */
    public char bqMoreFlagRaw() {
        return (char) (buffer.getByte(offset + BQ_MORE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Broker queue repeating item.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #itemCount()} counts
     */
    public BqItemList bqItem() {
        return bqItemList.wrap(buffer, offset + BQ_ITEM_OFFSET, (int) itemCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", itemCount=").append(itemCount());
        BrokerSide brokerSide = brokerSide();
        if (brokerSide == null) {
            builder.append(", brokerSide=").append(brokerSideRaw());
        }
        else {
            builder.append(", brokerSide=").append(brokerSide.name());
        }
        BqMoreFlag bqMoreFlag = bqMoreFlag();
        if (bqMoreFlag == null) {
            builder.append(", bqMoreFlag=").append(bqMoreFlagRaw());
        }
        else {
            builder.append(", bqMoreFlag=").append(bqMoreFlag.name());
        }
        builder.append(", bqItem=[");
        BqItemList entries = bqItem();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
