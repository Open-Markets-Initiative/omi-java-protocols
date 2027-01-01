package omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.TextView;

/**
 * Represents the EffectiveSpreadMessage message from the Product33 protocol.
 *
 * <p>
 * Transaction cost analysis benchmark.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EffectiveSpreadMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Effective Spread Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 0;

    /**
     * Where {@link #esMxn()} starts, from the message's start.
     */
    public static final int ES_MXN_OFFSET = 1;

    /**
     * The decimal places of {@link #esMxn()}: its raw integer is the value times ten to this power.
     */
    public static final int ES_MXN_DECIMALS = 4;

    /**
     * Where {@link #esBasisPoints()} starts, from the message's start.
     */
    public static final int ES_BASIS_POINTS_OFFSET = 5;

    /**
     * The decimal places of {@link #esBasisPoints()}: its raw integer is the value times ten to this power.
     */
    public static final int ES_BASIS_POINTS_DECIMALS = 4;

    /**
     * Where {@link #esMxnBid()} starts, from the message's start.
     */
    public static final int ES_MXN_BID_OFFSET = 9;

    /**
     * The decimal places of {@link #esMxnBid()}: its raw integer is the value times ten to this power.
     */
    public static final int ES_MXN_BID_DECIMALS = 4;

    /**
     * Where {@link #esBasisPointsBid()} starts, from the message's start.
     */
    public static final int ES_BASIS_POINTS_BID_OFFSET = 13;

    /**
     * The decimal places of {@link #esBasisPointsBid()}: its raw integer is the value times ten to this power.
     */
    public static final int ES_BASIS_POINTS_BID_DECIMALS = 4;

    /**
     * Where {@link #esMxnAsk()} starts, from the message's start.
     */
    public static final int ES_MXN_ASK_OFFSET = 17;

    /**
     * The decimal places of {@link #esMxnAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int ES_MXN_ASK_DECIMALS = 4;

    /**
     * Where {@link #esBasisPointsAsk()} starts, from the message's start.
     */
    public static final int ES_BASIS_POINTS_ASK_OFFSET = 21;

    /**
     * The decimal places of {@link #esBasisPointsAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int ES_BASIS_POINTS_ASK_DECIMALS = 4;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 25;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 26;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 27;

    /**
     * Where {@link #indices()} starts, from the message's start.
     */
    public static final int INDICES_OFFSET = 31;

    private final TextView indicesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EffectiveSpreadMessage() {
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
     * M-BMV I-BIVA
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * M-BMV I-BIVA
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Effective Spread expressed in monetary units (MXN)
     *
     * @return the raw integer, the value times ten to the power of ES_MXN_DECIMALS
     */
    public int esMxn() {
        return Codec.getIntBE(buffer, offset + ES_MXN_OFFSET);
    }

    /**
     * Effective Spread expressed in basis points
     *
     * @return the raw integer, the value times ten to the power of ES_BASIS_POINTS_DECIMALS
     */
    public int esBasisPoints() {
        return Codec.getIntBE(buffer, offset + ES_BASIS_POINTS_OFFSET);
    }

    /**
     * Bid effective spread expressed in monetary units (MXN)
     *
     * @return the raw integer, the value times ten to the power of ES_MXN_BID_DECIMALS
     */
    public int esMxnBid() {
        return Codec.getIntBE(buffer, offset + ES_MXN_BID_OFFSET);
    }

    /**
     * Bid effective spread expressed in basis points
     *
     * @return the raw integer, the value times ten to the power of ES_BASIS_POINTS_BID_DECIMALS
     */
    public int esBasisPointsBid() {
        return Codec.getIntBE(buffer, offset + ES_BASIS_POINTS_BID_OFFSET);
    }

    /**
     * Ask effective spread expressed in monetary units (MXN)
     *
     * @return the raw integer, the value times ten to the power of ES_MXN_ASK_DECIMALS
     */
    public int esMxnAsk() {
        return Codec.getIntBE(buffer, offset + ES_MXN_ASK_OFFSET);
    }

    /**
     * Ask effective spread expressed in basis points
     *
     * @return the raw integer, the value times ten to the power of ES_BASIS_POINTS_ASK_DECIMALS
     */
    public int esBasisPointsAsk() {
        return Codec.getIntBE(buffer, offset + ES_BASIS_POINTS_ASK_OFFSET);
    }

    /**
     * L-Local / G-Global / T-ETF’s / F-REIT’s
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * L-Local / G-Global / T-ETF’s / F-REIT’s
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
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
     * Unique code during instruments life
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * See Indices Samples Catalog on the Connections and Appendix document
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indices() {
        return indicesView.wrap(buffer, offset + INDICES_OFFSET);
    }

    /**
     * See Indices Samples Catalog on the Connections and Appendix document
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indicesRaw() {
        return (Codec.getShortBE(buffer, offset + INDICES_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Origin origin = origin();
        if (origin == null) {
            builder.append("origin=").append(originRaw());
        }
        else {
            builder.append("origin=").append(origin.name());
        }
        builder.append(", esMxn=").append(esMxn());
        builder.append(", esBasisPoints=").append(esBasisPoints());
        builder.append(", esMxnBid=").append(esMxnBid());
        builder.append(", esBasisPointsBid=").append(esBasisPointsBid());
        builder.append(", esMxnAsk=").append(esMxnAsk());
        builder.append(", esBasisPointsAsk=").append(esBasisPointsAsk());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", sector=").append(sector());
        builder.append(", instrumentNumber=").append(instrumentNumber());
        builder.append(", indices=").append(indices());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
