package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.MarketTypeId;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.Side;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Message;

/**
 * Represents the RfqMessage message from the Mdf protocol.
 *
 * <p>
 * Request for Quote Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #messageTimestamp()} starts, from the message's start.
     */
    public static final int MESSAGE_TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #rfqSystemId()} starts, from the message's start.
     */
    public static final int RFQ_SYSTEM_ID_OFFSET = 12;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 20;

    /**
     * Where {@link #underlyingMarketId()} starts, from the message's start.
     */
    public static final int UNDERLYING_MARKET_ID_OFFSET = 22;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 26;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Date time of the RFQ
     *
     * @return the value
     */
    public long messageTimestamp() {
        return Codec.getLongBE(buffer, offset + MESSAGE_TIMESTAMP_OFFSET);
    }

    /**
     * System ID of the RFQ
     *
     * @return the value
     */
    public long rfqSystemId() {
        return Codec.getLongBE(buffer, offset + RFQ_SYSTEM_ID_OFFSET);
    }

    /**
     * See Appendix C for the list of market types and IDs.
     *
     * @return the value, or null when the protocol declares none for {@link #marketTypeIdRaw()}
     */
    public MarketTypeId marketTypeId() {
        return MarketTypeId.get(marketTypeIdRaw());
    }

    /**
     * See Appendix C for the list of market types and IDs.
     *
     * @return the value as it was sent
     */
    public short marketTypeIdRaw() {
        return Codec.getShortBE(buffer, offset + MARKET_TYPE_ID_OFFSET);
    }

    /**
     * Unique identifier of the underlying market
     *
     * @return the value
     */
    public int underlyingMarketId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_MARKET_ID_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * 1 = Bid, 2 = Offer
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 = Bid, 2 = Offer
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", messageTimestamp=").append(messageTimestamp());
        builder.append(", rfqSystemId=").append(rfqSystemId());
        MarketTypeId marketTypeId = marketTypeId();
        if (marketTypeId == null) {
            builder.append(", marketTypeId=").append(marketTypeIdRaw());
        }
        else {
            builder.append(", marketTypeId=").append(marketTypeId.name());
        }
        builder.append(", underlyingMarketId=").append(underlyingMarketId());
        builder.append(", quantity=").append(quantity());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
