package omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product29.intra.v1_1.types.TextView;

/**
 * Represents the DepthAtBestPricesMessage message from the Product29 protocol.
 *
 * <p>
 * Identify the deepest quotes depth for the national best bid and offer.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DepthAtBestPricesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Depth At Best Prices Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 0;

    /**
     * Where {@link #instrumentsBb()} starts, from the message's start.
     */
    public static final int INSTRUMENTS_BB_OFFSET = 1;

    /**
     * Where {@link #instrumentsGvBb()} starts, from the message's start.
     */
    public static final int INSTRUMENTS_GV_BB_OFFSET = 3;

    /**
     * Where {@link #ratioVAtBb()} starts, from the message's start.
     */
    public static final int RATIO_V_AT_BB_OFFSET = 5;

    /**
     * Where {@link #instrumentsBa()} starts, from the message's start.
     */
    public static final int INSTRUMENTS_BA_OFFSET = 9;

    /**
     * Where {@link #instrumentsGvBa()} starts, from the message's start.
     */
    public static final int INSTRUMENTS_GV_BA_OFFSET = 11;

    /**
     * Where {@link #ratioVAtBa()} starts, from the message's start.
     */
    public static final int RATIO_V_AT_BA_OFFSET = 13;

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
    public DepthAtBestPricesMessage() {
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
     * Number of instruments at which the Exchange has quotes at the national best bid up to the message reception
     *
     * @return the value
     */
    public short instrumentsBb() {
        return Codec.getShortBE(buffer, offset + INSTRUMENTS_BB_OFFSET);
    }

    /**
     * Number of instruments at which the Exchange has greater volume at the national best bid up to the message reception
     *
     * @return the value
     */
    public short instrumentsGvBb() {
        return Codec.getShortBE(buffer, offset + INSTRUMENTS_GV_BB_OFFSET);
    }

    /**
     * Volume ratio between the total volume of the Exchange at the best bid and the national total volume at the best bid
     *
     * @return the value
     */
    public int ratioVAtBb() {
        return Codec.getIntBE(buffer, offset + RATIO_V_AT_BB_OFFSET);
    }

    /**
     * Number of instruments at which the Exchange has quotes at the national best ask up to the message reception
     *
     * @return the value
     */
    public short instrumentsBa() {
        return Codec.getShortBE(buffer, offset + INSTRUMENTS_BA_OFFSET);
    }

    /**
     * Number of instruments at which the Exchange has greater volume at the national best ask up to the message reception
     *
     * @return the value
     */
    public short instrumentsGvBa() {
        return Codec.getShortBE(buffer, offset + INSTRUMENTS_GV_BA_OFFSET);
    }

    /**
     * Volume ratio between the total volume of the Exchange at the best ask and the national total volume at the best ask
     *
     * @return the value
     */
    public int ratioVAtBa() {
        return Codec.getIntBE(buffer, offset + RATIO_V_AT_BA_OFFSET);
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
        builder.append(", instrumentsBb=").append(instrumentsBb());
        builder.append(", instrumentsGvBb=").append(instrumentsGvBb());
        builder.append(", ratioVAtBb=").append(ratioVAtBb());
        builder.append(", instrumentsBa=").append(instrumentsBa());
        builder.append(", instrumentsGvBa=").append(instrumentsGvBa());
        builder.append(", ratioVAtBa=").append(ratioVAtBa());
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
