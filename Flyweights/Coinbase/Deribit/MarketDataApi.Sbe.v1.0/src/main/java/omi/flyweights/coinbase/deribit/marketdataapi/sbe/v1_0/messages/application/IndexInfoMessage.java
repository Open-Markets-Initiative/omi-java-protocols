package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;

/**
 * Represents the IndexInfoMessage message from the MarketDataApi protocol.
 *
 * <p>
 * IndexInfoMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 0;

    /**
     * Where {@link #indexPrice()} starts, from the message's start.
     */
    public static final int INDEX_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #indexPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_PRICE_DECIMALS = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexInfoMessage() {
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
     * indexId
     *
     * @return the value
     */
    public long indexId() {
        return Codec.getLongLE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * indexPrice
     *
     * @return the raw integer, the value times ten to the power of INDEX_PRICE_DECIMALS
     */
    public long indexPrice() {
        return Codec.getLongLE(buffer, offset + INDEX_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexId=").append(indexId());
        builder.append(", indexPrice=").append(indexPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
