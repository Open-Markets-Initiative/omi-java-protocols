package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.MarketDataGroup;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.SnapshotType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the SnapshotCompleteMessage message from the Snapshot protocol.
 *
 * <p>
 * Ends a snapshot with the sequence number it synchronizes with on the online channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #marketDataGroup()} starts, from the message's start.
     */
    public static final int MARKET_DATA_GROUP_OFFSET = 4;

    /**
     * Where {@link #snapshotType()} starts, from the message's start.
     */
    public static final int SNAPSHOT_TYPE_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotCompleteMessage() {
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
     * Sequence number on to which the snapshot synchronizes with respect to the online channel
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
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
     * See Snapshot Type Catalog
     *
     * @return the value, or null when the protocol declares none for {@link #snapshotTypeRaw()}
     */
    public SnapshotType snapshotType() {
        return SnapshotType.get(snapshotTypeRaw());
    }

    /**
     * See Snapshot Type Catalog
     *
     * @return the value as it was sent
     */
    public byte snapshotTypeRaw() {
        return buffer.getByte(offset + SNAPSHOT_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        MarketDataGroup marketDataGroup = marketDataGroup();
        if (marketDataGroup == null) {
            builder.append(", marketDataGroup=").append(marketDataGroupRaw());
        }
        else {
            builder.append(", marketDataGroup=").append(marketDataGroup.name());
        }
        SnapshotType snapshotType = snapshotType();
        if (snapshotType == null) {
            builder.append(", snapshotType=").append(snapshotTypeRaw());
        }
        else {
            builder.append(", snapshotType=").append(snapshotType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
