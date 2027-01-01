package omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.TextView;

/**
 * Represents the TradingSniperMessage message from the Product29 protocol.
 *
 * <p>
 * Quotes composition analysis, full and first ten depth levels
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSniperMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Sniper Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 0;

    /**
     * Where {@link #depthBid()} starts, from the message's start.
     */
    public static final int DEPTH_BID_OFFSET = 1;

    /**
     * Where {@link #depthAsk()} starts, from the message's start.
     */
    public static final int DEPTH_ASK_OFFSET = 9;

    /**
     * Where {@link #depthBid10L()} starts, from the message's start.
     */
    public static final int DEPTH_BID_10L_OFFSET = 17;

    /**
     * Where {@link #depthAsk10L()} starts, from the message's start.
     */
    public static final int DEPTH_ASK_10L_OFFSET = 25;

    /**
     * Where {@link #vwpBid10L()} starts, from the message's start.
     */
    public static final int VWP_BID_10L_OFFSET = 33;

    /**
     * The decimal places of {@link #vwpBid10L()}: its raw integer is the value times ten to this power.
     */
    public static final int VWP_BID_10L_DECIMALS = 8;

    /**
     * Where {@link #vwpAsk10L()} starts, from the message's start.
     */
    public static final int VWP_ASK_10L_OFFSET = 41;

    /**
     * The decimal places of {@link #vwpAsk10L()}: its raw integer is the value times ten to this power.
     */
    public static final int VWP_ASK_10L_DECIMALS = 8;

    /**
     * Where {@link #vwpBid()} starts, from the message's start.
     */
    public static final int VWP_BID_OFFSET = 49;

    /**
     * The decimal places of {@link #vwpBid()}: its raw integer is the value times ten to this power.
     */
    public static final int VWP_BID_DECIMALS = 8;

    /**
     * Where {@link #vwpAsk()} starts, from the message's start.
     */
    public static final int VWP_ASK_OFFSET = 57;

    /**
     * The decimal places of {@link #vwpAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int VWP_ASK_DECIMALS = 8;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 65;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 66;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 67;

    /**
     * Where {@link #indices()} starts, from the message's start.
     */
    public static final int INDICES_OFFSET = 71;

    private final TextView indicesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSniperMessage() {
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
     * Total volume of bid’s full depth
     *
     * @return the value
     */
    public long depthBid() {
        return Codec.getLongBE(buffer, offset + DEPTH_BID_OFFSET);
    }

    /**
     * Total volume of ask’s full depth
     *
     * @return the value
     */
    public long depthAsk() {
        return Codec.getLongBE(buffer, offset + DEPTH_ASK_OFFSET);
    }

    /**
     * Total volume of bid’s first 10 levels
     *
     * @return the value
     */
    public long depthBid10L() {
        return Codec.getLongBE(buffer, offset + DEPTH_BID_10L_OFFSET);
    }

    /**
     * Total volume of ask’s first 10 levels
     *
     * @return the value
     */
    public long depthAsk10L() {
        return Codec.getLongBE(buffer, offset + DEPTH_ASK_10L_OFFSET);
    }

    /**
     * Bid’s first 10 levels volume weighted price
     *
     * @return the raw integer, the value times ten to the power of VWP_BID_10L_DECIMALS
     */
    public long vwpBid10L() {
        return Codec.getLongBE(buffer, offset + VWP_BID_10L_OFFSET);
    }

    /**
     * Ask’s first 10 levels volume weighted price
     *
     * @return the raw integer, the value times ten to the power of VWP_ASK_10L_DECIMALS
     */
    public long vwpAsk10L() {
        return Codec.getLongBE(buffer, offset + VWP_ASK_10L_OFFSET);
    }

    /**
     * Full bid’s depth volume weighted price
     *
     * @return the raw integer, the value times ten to the power of VWP_BID_DECIMALS
     */
    public long vwpBid() {
        return Codec.getLongBE(buffer, offset + VWP_BID_OFFSET);
    }

    /**
     * Full ask’s depth volume weighted price
     *
     * @return the raw integer, the value times ten to the power of VWP_ASK_DECIMALS
     */
    public long vwpAsk() {
        return Codec.getLongBE(buffer, offset + VWP_ASK_OFFSET);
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
        builder.append(", depthBid=").append(depthBid());
        builder.append(", depthAsk=").append(depthAsk());
        builder.append(", depthBid10L=").append(depthBid10L());
        builder.append(", depthAsk10L=").append(depthAsk10L());
        builder.append(", vwpBid10L=").append(vwpBid10L());
        builder.append(", vwpAsk10L=").append(vwpAsk10L());
        builder.append(", vwpBid=").append(vwpBid());
        builder.append(", vwpAsk=").append(vwpAsk());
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
