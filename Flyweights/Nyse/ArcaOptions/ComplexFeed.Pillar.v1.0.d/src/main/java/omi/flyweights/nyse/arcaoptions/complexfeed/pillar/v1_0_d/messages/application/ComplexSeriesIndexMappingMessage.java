package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.messages.application;

import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.enums.MarketId;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.groups.LegDefinitionEntry;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.groups.LegDefinitionList;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.types.Codec;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.types.Flyweight;
import omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.types.Message;

/**
 * Represents the ComplexSeriesIndexMappingMessage message from the ComplexFeed protocol.
 *
 * <p>
 * This message informs clients of changes in the status of a specific option outright series and complex series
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
     * The least length of the message in bytes, with no Leg Definition entries.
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
     * Where {@link #legDefinition()} starts, from the message's start.
     */
    public static final int LEG_DEFINITION_OFFSET = 9;

    private final LegDefinitionList legDefinitionList = new LegDefinitionList();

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
     * Gets the message's length: its fixed members and as many Leg Definition entries as {@link #noOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LEG_DEFINITION_OFFSET + (long) noOfLegs() * LegDefinitionEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The unique ID of this series for all products within this market
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * ID of the Originating Market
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
     * Number of legs in complex symbol 2 - 12
     *
     * @return the value
     */
    public int noOfLegs() {
        return Codec.getShortLE(buffer, offset + NO_OF_LEGS_OFFSET) & 0xFFFF;
    }

    /**
     * Leg definition
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOfLegs()} counts
     */
    public LegDefinitionList legDefinition() {
        return legDefinitionList.wrap(buffer, offset + LEG_DEFINITION_OFFSET, noOfLegs());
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
        builder.append(", legDefinition=[");
        LegDefinitionList entries = legDefinition();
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
