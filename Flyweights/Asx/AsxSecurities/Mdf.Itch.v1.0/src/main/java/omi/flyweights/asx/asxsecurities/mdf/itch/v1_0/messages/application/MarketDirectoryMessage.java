package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.IndexMarket;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.MarketType;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.TextView;

/**
 * Represents the MarketDirectoryMessage message from the Mdf protocol.
 *
 * <p>
 * Disseminated at the start of each trading day for all active Markets in the system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 4;

    /**
     * Where {@link #marketName()} starts, from the message's start.
     */
    public static final int MARKET_NAME_OFFSET = 8;

    /**
     * Where {@link #marketType()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_OFFSET = 40;

    /**
     * Where {@link #indexMarket()} starts, from the message's start.
     */
    public static final int INDEX_MARKET_OFFSET = 41;

    private final TextView marketNameView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDirectoryMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market ID
     *
     * @return the value
     */
    public long marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketName() {
        return marketNameView.wrap(buffer, offset + MARKET_NAME_OFFSET);
    }

    /**
     * Market type
     *
     * @return the value, or null when the protocol declares none for {@link #marketTypeRaw()}
     */
    public MarketType marketType() {
        return MarketType.get(marketTypeRaw());
    }

    /**
     * Market type
     *
     * @return the value as it was sent
     */
    public short marketTypeRaw() {
        return (short) (buffer.getByte(offset + MARKET_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the market is an Index Market.
     *
     * @return the value, or null when the protocol declares none for {@link #indexMarketRaw()}
     */
    public IndexMarket indexMarket() {
        return IndexMarket.get(indexMarketRaw());
    }

    /**
     * Indicates if the market is an Index Market.
     *
     * @return the value as it was sent
     */
    public short indexMarketRaw() {
        return (short) (buffer.getByte(offset + INDEX_MARKET_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", marketId=").append(marketId());
        builder.append(", marketName=").append(marketName());
        MarketType marketType = marketType();
        if (marketType == null) {
            builder.append(", marketType=").append(marketTypeRaw());
        }
        else {
            builder.append(", marketType=").append(marketType.name());
        }
        IndexMarket indexMarket = indexMarket();
        if (indexMarket == null) {
            builder.append(", indexMarket=").append(indexMarketRaw());
        }
        else {
            builder.append(", indexMarket=").append(indexMarket.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
