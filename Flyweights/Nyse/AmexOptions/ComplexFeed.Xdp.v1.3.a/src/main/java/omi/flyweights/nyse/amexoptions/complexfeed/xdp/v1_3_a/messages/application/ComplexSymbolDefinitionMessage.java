package omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.enums.MarketId;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.groups.LegDefinitionEntry;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.groups.LegDefinitionList;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.types.Message;
import omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.types.TextView;

/**
 * Represents the ComplexSymbolDefinitionMessage message from the ComplexFeed protocol.
 *
 * <p>
 * The Complex Symbol Definition message provides a description of the legs in a Complex symbol, and specifies its Complex symbol ID, which is unique for its stream. If the same symbol ID appears in a different stream, it represents a different Complex symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexSymbolDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Symbol Definition Message";

    /**
     * The least length of the message in bytes, with no Leg Definition entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * Where {@link #complexIndex()} starts, from the message's start.
     */
    public static final int COMPLEX_INDEX_OFFSET = 0;

    /**
     * Where {@link #complexSymbol()} starts, from the message's start.
     */
    public static final int COMPLEX_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 25;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 26;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 28;

    /**
     * Where {@link #streamId()} starts, from the message's start.
     */
    public static final int STREAM_ID_OFFSET = 30;

    /**
     * Where {@link #noOfLegs()} starts, from the message's start.
     */
    public static final int NO_OF_LEGS_OFFSET = 32;

    /**
     * Where {@link #legDefinition()} starts, from the message's start.
     */
    public static final int LEG_DEFINITION_OFFSET = 36;

    private final TextView complexSymbolView = new TextView(21, (byte) '\u0000', false, true);

    private final LegDefinitionList legDefinitionList = new LegDefinitionList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexSymbolDefinitionMessage() {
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
     * The unique ID of the symbol in the Complex Index msg
     *
     * @return the value
     */
    public long complexIndex() {
        return Codec.getIntLE(buffer, offset + COMPLEX_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Complex Symbol. This is an alpha numeric symbol which can be used for a unique strategy until one of the legs expire.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexSymbol() {
        return complexSymbolView.wrap(buffer, offset + COMPLEX_SYMBOL_OFFSET);
    }

    /**
     * Multicast channel ID of the symbols being provided.
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies originating market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * Identifies originating market
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies Trading unit (TU)
     *
     * @return the value
     */
    public short systemId() {
        return (short) (buffer.getByte(offset + SYSTEM_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies Stream on which this symbol will be updated
     *
     * @return the value
     */
    public int streamId() {
        return Codec.getShortLE(buffer, offset + STREAM_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Number of legs in complex symbol: 1 – 5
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
        builder.append("complexIndex=").append(complexIndex());
        builder.append(", complexSymbol=").append(complexSymbol());
        builder.append(", channelId=").append(channelId());
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        builder.append(", systemId=").append(systemId());
        builder.append(", streamId=").append(streamId());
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
