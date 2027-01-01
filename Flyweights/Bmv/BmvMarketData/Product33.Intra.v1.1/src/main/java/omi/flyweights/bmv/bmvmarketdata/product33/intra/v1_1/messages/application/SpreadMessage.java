package omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product33.intra.v1_1.types.TextView;

/**
 * Represents the SpreadMessage message from the Product33 protocol.
 *
 * <p>
 * Evolution of the simple spread throughout the session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 0;

    /**
     * Where {@link #spreadMxn()} starts, from the message's start.
     */
    public static final int SPREAD_MXN_OFFSET = 1;

    /**
     * The decimal places of {@link #spreadMxn()}: its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_MXN_DECIMALS = 4;

    /**
     * Where {@link #spreadBasisPoints()} starts, from the message's start.
     */
    public static final int SPREAD_BASIS_POINTS_OFFSET = 5;

    /**
     * The decimal places of {@link #spreadBasisPoints()}: its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_BASIS_POINTS_DECIMALS = 4;

    /**
     * Where {@link #spreadAverage()} starts, from the message's start.
     */
    public static final int SPREAD_AVERAGE_OFFSET = 9;

    /**
     * The decimal places of {@link #spreadAverage()}: its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_AVERAGE_DECIMALS = 4;

    /**
     * Where {@link #numberOfSpreads()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SPREADS_OFFSET = 13;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 17;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 18;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 19;

    /**
     * Where {@link #indices()} starts, from the message's start.
     */
    public static final int INDICES_OFFSET = 23;

    private final TextView indicesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadMessage() {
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
     * Spread expressed in monetary units (MXN)
     *
     * @return the raw integer, the value times ten to the power of SPREAD_MXN_DECIMALS
     */
    public int spreadMxn() {
        return Codec.getIntBE(buffer, offset + SPREAD_MXN_OFFSET);
    }

    /**
     * Spread expressed in basis points
     *
     * @return the raw integer, the value times ten to the power of SPREAD_BASIS_POINTS_DECIMALS
     */
    public int spreadBasisPoints() {
        return Codec.getIntBE(buffer, offset + SPREAD_BASIS_POINTS_OFFSET);
    }

    /**
     * Average spread throughout the session, expressed in basis points
     *
     * @return the raw integer, the value times ten to the power of SPREAD_AVERAGE_DECIMALS
     */
    public int spreadAverage() {
        return Codec.getIntBE(buffer, offset + SPREAD_AVERAGE_OFFSET);
    }

    /**
     * Number of spreads
     *
     * @return the value
     */
    public int numberOfSpreads() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_SPREADS_OFFSET);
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
        builder.append(", spreadMxn=").append(spreadMxn());
        builder.append(", spreadBasisPoints=").append(spreadBasisPoints());
        builder.append(", spreadAverage=").append(spreadAverage());
        builder.append(", numberOfSpreads=").append(numberOfSpreads());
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
