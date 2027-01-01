package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.MarketDataGroup;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the SnapshotIndicesRequestMessage message from the Snapshot protocol.
 *
 * <p>
 * Requests a snapshot of an index.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotIndicesRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Indices Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #marketDataGroup()} starts, from the message's start.
     */
    public static final int MARKET_DATA_GROUP_OFFSET = 0;

    /**
     * Where {@link #component()} starts, from the message's start.
     */
    public static final int COMPONENT_OFFSET = 1;

    /**
     * Where {@link #recoveryHour()} starts, from the message's start.
     */
    public static final int RECOVERY_HOUR_OFFSET = 3;

    private final TextView componentView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotIndicesRequestMessage() {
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
     * Component
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView component() {
        return componentView.wrap(buffer, offset + COMPONENT_OFFSET);
    }

    /**
     * Component
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long componentRaw() {
        return (Codec.getShortBE(buffer, offset + COMPONENT_OFFSET) & 0xFFFFL);
    }

    /**
     * Hour from which to recover the index; zero sends all the information of the sample of the day
     *
     * @return the value
     */
    public long recoveryHour() {
        return Codec.getLongBE(buffer, offset + RECOVERY_HOUR_OFFSET);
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
        builder.append(", component=").append(component());
        builder.append(", recoveryHour=").append(recoveryHour());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
