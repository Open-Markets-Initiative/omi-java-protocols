package omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.enums.IndicesStatus;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.enums.Trend;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product18.intra.v1_1.types.TextView;

/**
 * Represents the GeneralIndicesMessage message from the Product18 protocol.
 *
 * <p>
 * Information about the MSE Indices.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GeneralIndicesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "General Indices Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #component()} starts, from the message's start.
     */
    public static final int COMPONENT_OFFSET = 0;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 2;

    /**
     * Where {@link #indicesHour()} starts, from the message's start.
     */
    public static final int INDICES_HOUR_OFFSET = 3;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 11;

    /**
     * Where {@link #indices()} starts, from the message's start.
     */
    public static final int INDICES_OFFSET = 19;

    /**
     * The decimal places of {@link #indices()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICES_DECIMALS = 4;

    /**
     * Where {@link #variation()} starts, from the message's start.
     */
    public static final int VARIATION_OFFSET = 23;

    /**
     * The decimal places of {@link #variation()}: its raw integer is the value times ten to this power.
     */
    public static final int VARIATION_DECIMALS = 4;

    /**
     * Where {@link #percentage()} starts, from the message's start.
     */
    public static final int PERCENTAGE_OFFSET = 27;

    /**
     * The decimal places of {@link #percentage()}: its raw integer is the value times ten to this power.
     */
    public static final int PERCENTAGE_DECIMALS = 4;

    /**
     * Where {@link #trend()} starts, from the message's start.
     */
    public static final int TREND_OFFSET = 31;

    /**
     * Where {@link #indicesStatus()} starts, from the message's start.
     */
    public static final int INDICES_STATUS_OFFSET = 32;

    private final TextView componentView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GeneralIndicesMessage() {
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
     * See Indices Components Catalog on the Connections and Appendix document
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView component() {
        return componentView.wrap(buffer, offset + COMPONENT_OFFSET);
    }

    /**
     * See Indices Components Catalog on the Connections and Appendix document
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
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the value
     */
    public byte sector() {
        return buffer.getByte(offset + SECTOR_OFFSET);
    }

    /**
     * Time Indices was calculated
     *
     * @return the value
     */
    public long indicesHour() {
        return Codec.getLongBE(buffer, offset + INDICES_HOUR_OFFSET);
    }

    /**
     * Traded volume
     *
     * @return the value
     */
    public long volumeLong() {
        return Codec.getLongBE(buffer, offset + VOLUME_LONG_OFFSET);
    }

    /**
     * Indices value
     *
     * @return the raw integer, the value times ten to the power of INDICES_DECIMALS
     */
    public int indices() {
        return Codec.getIntBE(buffer, offset + INDICES_OFFSET);
    }

    /**
     * Variation points
     *
     * @return the raw integer, the value times ten to the power of VARIATION_DECIMALS
     */
    public int variation() {
        return Codec.getIntBE(buffer, offset + VARIATION_OFFSET);
    }

    /**
     * Percentage points
     *
     * @return the raw integer, the value times ten to the power of PERCENTAGE_DECIMALS
     */
    public int percentage() {
        return Codec.getIntBE(buffer, offset + PERCENTAGE_OFFSET);
    }

    /**
     * See Trend Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #trendRaw()}
     */
    public Trend trend() {
        return Trend.get(trendRaw());
    }

    /**
     * See Trend Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char trendRaw() {
        return (char) (buffer.getByte(offset + TREND_OFFSET) & 0xFF);
    }

    /**
     * See Indices Status Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #indicesStatusRaw()}
     */
    public IndicesStatus indicesStatus() {
        return IndicesStatus.get(indicesStatusRaw());
    }

    /**
     * See Indices Status Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char indicesStatusRaw() {
        return (char) (buffer.getByte(offset + INDICES_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("component=").append(component());
        builder.append(", sector=").append(sector());
        builder.append(", indicesHour=").append(indicesHour());
        builder.append(", volumeLong=").append(volumeLong());
        builder.append(", indices=").append(indices());
        builder.append(", variation=").append(variation());
        builder.append(", percentage=").append(percentage());
        Trend trend = trend();
        if (trend == null) {
            builder.append(", trend=").append(trendRaw());
        }
        else {
            builder.append(", trend=").append(trend.name());
        }
        IndicesStatus indicesStatus = indicesStatus();
        if (indicesStatus == null) {
            builder.append(", indicesStatus=").append(indicesStatusRaw());
        }
        else {
            builder.append(", indicesStatus=").append(indicesStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
