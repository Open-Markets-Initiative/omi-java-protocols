package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums.StatusStatusType;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.types.Message;

/**
 * Represents the QuoteUpdateCustomerInterestMessage message from the MarketData protocol.
 *
 * <p>
 * QuoteUpdateCustomerInterestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteUpdateCustomerInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Update Customer Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 12;

    /**
     * Where {@link #bidCustomerSize()} starts, from the message's start.
     */
    public static final int BID_CUSTOMER_SIZE_OFFSET = 16;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 28;

    /**
     * Where {@link #askCustomerSize()} starts, from the message's start.
     */
    public static final int ASK_CUSTOMER_SIZE_OFFSET = 32;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 8;

    /**
     * Where {@link #statusStatusType()} starts, from the message's start.
     */
    public static final int STATUS_STATUS_TYPE_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteUpdateCustomerInterestMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * bidSize
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * bidCustomerSize
     *
     * @return the value
     */
    public long bidCustomerSize() {
        return Codec.getIntLE(buffer, offset + BID_CUSTOMER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * bidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * askSize
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * askCustomerSize
     *
     * @return the value
     */
    public long askCustomerSize() {
        return Codec.getIntLE(buffer, offset + ASK_CUSTOMER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * askPrice
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #statusStatusTypeRaw()}
     */
    public StatusStatusType statusStatusType() {
        return StatusStatusType.get(statusStatusTypeRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public byte statusStatusTypeRaw() {
        return buffer.getByte(offset + STATUS_STATUS_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", bidCustomerSize=").append(bidCustomerSize());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askSize=").append(askSize());
        builder.append(", askCustomerSize=").append(askCustomerSize());
        builder.append(", askPrice=").append(askPrice());
        StatusStatusType statusStatusType = statusStatusType();
        if (statusStatusType == null) {
            builder.append(", statusStatusType=").append(statusStatusTypeRaw());
        }
        else {
            builder.append(", statusStatusType=").append(statusStatusType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
