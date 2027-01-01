package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MarketModelType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the MarketStructure message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Messages defining the Trading Venue’s market structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStructure extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Structure";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #id()} starts, from the message's start.
     */
    public static final int ID_OFFSET = 0;

    /**
     * Where {@link #parentId()} starts, from the message's start.
     */
    public static final int PARENT_ID_OFFSET = 4;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 8;

    /**
     * Where {@link #nameField()} starts, from the message's start.
     */
    public static final int NAME_OFFSET = 12;

    /**
     * Where {@link #marketModelType()} starts, from the message's start.
     */
    public static final int MARKET_MODEL_TYPE_OFFSET = 62;

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    private final TextView nameFieldView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStructure() {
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
     * ID of the market structure
     *
     * @return the value
     */
    public long id() {
        return Codec.getIntLE(buffer, offset + ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the market structure's parent market structure if the market structure is a sub-structure
     *
     * @return the value
     */
    public long parentId() {
        return Codec.getIntLE(buffer, offset + PARENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Market structure name assigned by market operator
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameField() {
        return nameFieldView.wrap(buffer, offset + NAME_OFFSET);
    }

    /**
     * Market model type
     *
     * @return the value, or null when the protocol declares none for {@link #marketModelTypeRaw()}
     */
    public MarketModelType marketModelType() {
        return MarketModelType.get(marketModelTypeRaw());
    }

    /**
     * Market model type
     *
     * @return the value as it was sent
     */
    public short marketModelTypeRaw() {
        return (short) (buffer.getByte(offset + MARKET_MODEL_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("id=").append(id());
        builder.append(", parentId=").append(parentId());
        builder.append(", mic=").append(mic());
        builder.append(", nameField=").append(nameField());
        MarketModelType marketModelType = marketModelType();
        if (marketModelType == null) {
            builder.append(", marketModelType=").append(marketModelTypeRaw());
        }
        else {
            builder.append(", marketModelType=").append(marketModelType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
