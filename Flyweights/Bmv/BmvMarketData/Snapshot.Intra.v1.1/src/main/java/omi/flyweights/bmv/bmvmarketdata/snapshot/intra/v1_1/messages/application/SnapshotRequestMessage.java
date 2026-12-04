package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.MarketDataGroup;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.SnapshotType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the SnapshotRequestMessage message from the Snapshot protocol.
 *
 * <p>
 * Requests a snapshot of a multicast group.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #marketDataGroup()} starts, from the message's start.
     */
    public static final int MARKET_DATA_GROUP_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 1;

    /**
     * Where {@link #snapshotType()} starts, from the message's start.
     */
    public static final int SNAPSHOT_TYPE_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotRequestMessage() {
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
     * Instrument identifier to which request is related; zeros when not related to any instrument
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET);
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
        MarketDataGroup marketDataGroup = marketDataGroup();
        if (marketDataGroup == null) {
            builder.append("marketDataGroup=").append(marketDataGroupRaw());
        }
        else {
            builder.append("marketDataGroup=").append(marketDataGroup.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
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
