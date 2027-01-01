package omi.flyweights.bmv.bmvmarketdata.product12.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product12.intra.v1_1.enums.Type;
import omi.flyweights.bmv.bmvmarketdata.product12.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product12.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product12.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product12.intra.v1_1.types.TextView;

/**
 * Represents the IndicesComponentsMessage message from the Product12 protocol.
 *
 * <p>
 * Indices components obtained during the day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicesComponentsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indices Components Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 0;

    /**
     * Where {@link #component()} starts, from the message's start.
     */
    public static final int COMPONENT_OFFSET = 8;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 10;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 11;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 12;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 19;

    /**
     * Where {@link #indicesStocks()} starts, from the message's start.
     */
    public static final int INDICES_STOCKS_OFFSET = 25;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 8;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #influence()} starts, from the message's start.
     */
    public static final int INFLUENCE_OFFSET = 49;

    /**
     * The decimal places of {@link #influence()}: its raw integer is the value times ten to this power.
     */
    public static final int INFLUENCE_DECIMALS = 8;

    private final TextView componentView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicesComponentsMessage() {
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
     * Date
     *
     * @return the value
     */
    public long date() {
        return Codec.getLongBE(buffer, offset + DATE_OFFSET);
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
     * See Equity’s Indices Components Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * See Equity’s Indices Components Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char typeRaw() {
        return (char) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
    }

    /**
     * Issuer code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Issuer code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuerRaw() {
        return Codec.getUnsigned7BE(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Series code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Number of stocks of the issuer that making up the component
     *
     * @return the value
     */
    public long indicesStocks() {
        return Codec.getLongBE(buffer, offset + INDICES_STOCKS_OFFSET);
    }

    /**
     * Last price
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Closing price
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_DECIMALS
     */
    public long closingPrice() {
        return Codec.getLongBE(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    /**
     * Issuer weight inside the Indices
     *
     * @return the raw integer, the value times ten to the power of INFLUENCE_DECIMALS
     */
    public long influence() {
        return Codec.getLongBE(buffer, offset + INFLUENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("date=").append(date());
        builder.append(", component=").append(component());
        builder.append(", sector=").append(sector());
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        builder.append(", issuer=").append(issuer());
        builder.append(", series=").append(series());
        builder.append(", indicesStocks=").append(indicesStocks());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", influence=").append(influence());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
