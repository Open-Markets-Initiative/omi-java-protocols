package omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.messages.application;

import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums.MarketId;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.groups.ComplexSeriesIndexMappingLegEntry;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.groups.ComplexSeriesIndexMappingLegList;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Codec;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Flyweight;
import omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.types.Message;

/**
 * Represents the ComplexSeriesIndexMappingMessage message from the ComplexFeed protocol.
 *
 * <p>
 * Published over the real-time data channels at system startup or in the context of a refresh sequence. Provides referential data for a single specified options complex series.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexSeriesIndexMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Series Index Mapping Message";

    /**
     * The least length of the message in bytes, with no Complex Series Index Mapping Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 9;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 0;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 4;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 6;

    /**
     * Where {@link #noOfLegs()} starts, from the message's start.
     */
    public static final int NO_OF_LEGS_OFFSET = 7;

    /**
     * Where {@link #complexSeriesIndexMappingLeg()} starts, from the message's start.
     */
    public static final int COMPLEX_SERIES_INDEX_MAPPING_LEG_OFFSET = 9;

    private final ComplexSeriesIndexMappingLegList complexSeriesIndexMappingLegList = new ComplexSeriesIndexMappingLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexSeriesIndexMappingMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Series Index Mapping Leg entries as {@link #noOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_SERIES_INDEX_MAPPING_LEG_OFFSET + (long) noOfLegs() * ComplexSeriesIndexMappingLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The unique ID of this series within this market.
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the Originating Market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * ID of the Originating Market.
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * ID of the Originating matching engine server.
     *
     * @return the value
     */
    public short systemId() {
        return (short) (buffer.getByte(offset + SYSTEM_ID_OFFSET) & 0xFF);
    }

    /**
     * Number of legs in complex symbol. 2 - 12
     *
     * @return the value
     */
    public int noOfLegs() {
        return Codec.getShortLE(buffer, offset + NO_OF_LEGS_OFFSET) & 0xFFFF;
    }

    /**
     * Complex Series Index Mapping Leg
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOfLegs()} counts
     */
    public ComplexSeriesIndexMappingLegList complexSeriesIndexMappingLeg() {
        return complexSeriesIndexMappingLegList.wrap(buffer, offset + COMPLEX_SERIES_INDEX_MAPPING_LEG_OFFSET, noOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seriesIndex=").append(seriesIndex());
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        builder.append(", systemId=").append(systemId());
        builder.append(", noOfLegs=").append(noOfLegs());
        builder.append(", complexSeriesIndexMappingLeg=[");
        ComplexSeriesIndexMappingLegList entries = complexSeriesIndexMappingLeg();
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
