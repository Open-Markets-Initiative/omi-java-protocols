package omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.TextView;

/**
 * Represents the PriceLeaderboardMessage message from the Product29 protocol.
 *
 * <p>
 * Measures time proportion that a stock Exchange maintains the best bid and (or) ask throughout the session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceLeaderboardMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Leaderboard Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 0;

    /**
     * Where {@link #tBestBid()} starts, from the message's start.
     */
    public static final int T_BEST_BID_OFFSET = 1;

    /**
     * The decimal places of {@link #tBestBid()}: its raw integer is the value times ten to this power.
     */
    public static final int T_BEST_BID_DECIMALS = 4;

    /**
     * Where {@link #tTieBestBid()} starts, from the message's start.
     */
    public static final int T_TIE_BEST_BID_OFFSET = 5;

    /**
     * The decimal places of {@link #tTieBestBid()}: its raw integer is the value times ten to this power.
     */
    public static final int T_TIE_BEST_BID_DECIMALS = 4;

    /**
     * Where {@link #tWithoutBestBid()} starts, from the message's start.
     */
    public static final int T_WITHOUT_BEST_BID_OFFSET = 9;

    /**
     * The decimal places of {@link #tWithoutBestBid()}: its raw integer is the value times ten to this power.
     */
    public static final int T_WITHOUT_BEST_BID_DECIMALS = 4;

    /**
     * Where {@link #tBestAsk()} starts, from the message's start.
     */
    public static final int T_BEST_ASK_OFFSET = 13;

    /**
     * The decimal places of {@link #tBestAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int T_BEST_ASK_DECIMALS = 4;

    /**
     * Where {@link #tTieBestAsk()} starts, from the message's start.
     */
    public static final int T_TIE_BEST_ASK_OFFSET = 17;

    /**
     * The decimal places of {@link #tTieBestAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int T_TIE_BEST_ASK_DECIMALS = 4;

    /**
     * Where {@link #tWithoutBestAsk()} starts, from the message's start.
     */
    public static final int T_WITHOUT_BEST_ASK_OFFSET = 21;

    /**
     * The decimal places of {@link #tWithoutBestAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int T_WITHOUT_BEST_ASK_DECIMALS = 4;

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
    public PriceLeaderboardMessage() {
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
     * Time proportion of the session, having the best bid
     *
     * @return the raw integer, the value times ten to the power of T_BEST_BID_DECIMALS
     */
    public int tBestBid() {
        return Codec.getIntBE(buffer, offset + T_BEST_BID_OFFSET);
    }

    /**
     * Time proportion of the session with a tie on the best bid
     *
     * @return the raw integer, the value times ten to the power of T_TIE_BEST_BID_DECIMALS
     */
    public int tTieBestBid() {
        return Codec.getIntBE(buffer, offset + T_TIE_BEST_BID_OFFSET);
    }

    /**
     * Time proportion of the session without having the best bid
     *
     * @return the raw integer, the value times ten to the power of T_WITHOUT_BEST_BID_DECIMALS
     */
    public int tWithoutBestBid() {
        return Codec.getIntBE(buffer, offset + T_WITHOUT_BEST_BID_OFFSET);
    }

    /**
     * Time proportion of the session, having the best ask
     *
     * @return the raw integer, the value times ten to the power of T_BEST_ASK_DECIMALS
     */
    public int tBestAsk() {
        return Codec.getIntBE(buffer, offset + T_BEST_ASK_OFFSET);
    }

    /**
     * Time proportion of the session with a tie on the best ask
     *
     * @return the raw integer, the value times ten to the power of T_TIE_BEST_ASK_DECIMALS
     */
    public int tTieBestAsk() {
        return Codec.getIntBE(buffer, offset + T_TIE_BEST_ASK_OFFSET);
    }

    /**
     * Time proportion of the session without having the best ask
     *
     * @return the raw integer, the value times ten to the power of T_WITHOUT_BEST_ASK_DECIMALS
     */
    public int tWithoutBestAsk() {
        return Codec.getIntBE(buffer, offset + T_WITHOUT_BEST_ASK_OFFSET);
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
     * Sole code throughout the life on the instrument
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
        builder.append(", tBestBid=").append(tBestBid());
        builder.append(", tTieBestBid=").append(tTieBestBid());
        builder.append(", tWithoutBestBid=").append(tWithoutBestBid());
        builder.append(", tBestAsk=").append(tBestAsk());
        builder.append(", tTieBestAsk=").append(tTieBestAsk());
        builder.append(", tWithoutBestAsk=").append(tWithoutBestAsk());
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
