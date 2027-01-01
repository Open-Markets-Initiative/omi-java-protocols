package omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product34.intra.v1_1.types.TextView;

/**
 * Represents the HourTrackerMessage message from the Product34 protocol.
 *
 * <p>
 * Trading performance evolution per hour.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HourTrackerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Hour Tracker Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 0;

    /**
     * Where {@link #trades()} starts, from the message's start.
     */
    public static final int TRADES_OFFSET = 1;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 5;

    /**
     * Where {@link #tradedValue()} starts, from the message's start.
     */
    public static final int TRADED_VALUE_OFFSET = 13;

    /**
     * The decimal places of {@link #tradedValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADED_VALUE_DECIMALS = 8;

    /**
     * Where {@link #spreadMxn()} starts, from the message's start.
     */
    public static final int SPREAD_MXN_OFFSET = 21;

    /**
     * The decimal places of {@link #spreadMxn()}: its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_MXN_DECIMALS = 4;

    /**
     * Where {@link #spreadBasisPoints()} starts, from the message's start.
     */
    public static final int SPREAD_BASIS_POINTS_OFFSET = 25;

    /**
     * The decimal places of {@link #spreadBasisPoints()}: its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_BASIS_POINTS_DECIMALS = 4;

    /**
     * Where {@link #averageVolume()} starts, from the message's start.
     */
    public static final int AVERAGE_VOLUME_OFFSET = 29;

    /**
     * Where {@link #averageTradedValue()} starts, from the message's start.
     */
    public static final int AVERAGE_TRADED_VALUE_OFFSET = 37;

    /**
     * The decimal places of {@link #averageTradedValue()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_TRADED_VALUE_DECIMALS = 8;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 45;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 46;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 47;

    /**
     * Where {@link #indices()} starts, from the message's start.
     */
    public static final int INDICES_OFFSET = 51;

    private final TextView indicesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HourTrackerMessage() {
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
     * Total number of trades
     *
     * @return the value
     */
    public int trades() {
        return Codec.getIntBE(buffer, offset + TRADES_OFFSET);
    }

    /**
     * Volume sum
     *
     * @return the value
     */
    public long volume() {
        return Codec.getLongBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Traded value sum
     *
     * @return the raw integer, the value times ten to the power of TRADED_VALUE_DECIMALS
     */
    public long tradedValue() {
        return Codec.getLongBE(buffer, offset + TRADED_VALUE_OFFSET);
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
     * Average volume per trade
     *
     * @return the value
     */
    public long averageVolume() {
        return Codec.getLongBE(buffer, offset + AVERAGE_VOLUME_OFFSET);
    }

    /**
     * Average traded value per trade
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_TRADED_VALUE_DECIMALS
     */
    public long averageTradedValue() {
        return Codec.getLongBE(buffer, offset + AVERAGE_TRADED_VALUE_OFFSET);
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
        builder.append(", trades=").append(trades());
        builder.append(", volume=").append(volume());
        builder.append(", tradedValue=").append(tradedValue());
        builder.append(", spreadMxn=").append(spreadMxn());
        builder.append(", spreadBasisPoints=").append(spreadBasisPoints());
        builder.append(", averageVolume=").append(averageVolume());
        builder.append(", averageTradedValue=").append(averageTradedValue());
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
