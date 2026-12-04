package omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.enums.QuoteCondition;
import omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.enums.TypeOfAskPrice;
import omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.enums.TypeOfBidPrice;
import omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.quotes.xdp.v6_8.types.Message;

/**
 * Represents the QuotesAndBbo5Message message from the Quotes protocol.
 *
 * <p>
 * A Quotes &amp; BBO5 message indicates the modification of one or more of the N best limits (N being the number of limits disseminated for the given exchange 1 ) for an instrument and, during the Pre-Opening phase, the modification of the "market summary" for the instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuotesAndBbo5Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quotes And Bbo 5 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 8;

    /**
     * Where {@link #quoteLinkId()} starts, from the message's start.
     */
    public static final int QUOTE_LINK_ID_OFFSET = 12;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 16;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 20;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 24;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 28;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 32;

    /**
     * Where {@link #numberAskOrders()} starts, from the message's start.
     */
    public static final int NUMBER_ASK_ORDERS_OFFSET = 36;

    /**
     * Where {@link #numberBidOrders()} starts, from the message's start.
     */
    public static final int NUMBER_BID_ORDERS_OFFSET = 38;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 40;

    /**
     * Where {@link #typeOfAskPrice()} starts, from the message's start.
     */
    public static final int TYPE_OF_ASK_PRICE_OFFSET = 42;

    /**
     * Where {@link #typeOfBidPrice()} starts, from the message's start.
     */
    public static final int TYPE_OF_BID_PRICE_OFFSET = 43;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 44;

    /**
     * Where {@link #quoteNumber()} starts, from the message's start.
     */
    public static final int QUOTE_NUMBER_OFFSET = 45;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 46;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuotesAndBbo5Message() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Not used
     *
     * @return the value
     */
    public long quoteLinkId() {
        return Codec.getIntBE(buffer, offset + QUOTE_LINK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask Price for Quote or BBO (To be calculated with the ScaleCode) Specific values: '0' - Limit Deletion 'FF FF FF FE ' - Market Order or Market To Limit Order
     *
     * @return the value
     */
    public long askPrice() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of shares requested in sell orders at the ask price
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid Price for Quote or BBO (To be calculated with the ScaleCode) Specific values: '0' - Limit Deletion 'FF FF FF FE ' - Market Order or Market To Limit Order
     *
     * @return the value
     */
    public long bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of securities requested in buy orders at the bid price
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of sell orders at the ask price
     *
     * @return the value
     */
    public int numberAskOrders() {
        return Codec.getShortBE(buffer, offset + NUMBER_ASK_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * Number of buy orders at the bid price Set to 1 when QuoteNumber is equal to 0 (Market Summary)
     *
     * @return the value
     */
    public int numberBidOrders() {
        return Codec.getShortBE(buffer, offset + NUMBER_BID_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Type Of Ask Price
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfAskPriceRaw()}
     */
    public TypeOfAskPrice typeOfAskPrice() {
        return TypeOfAskPrice.get(typeOfAskPriceRaw());
    }

    /**
     * Type Of Ask Price
     *
     * @return the value as it was sent
     */
    public short typeOfAskPriceRaw() {
        return (short) (buffer.getByte(offset + TYPE_OF_ASK_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Type Of Bid Price
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfBidPriceRaw()}
     */
    public TypeOfBidPrice typeOfBidPrice() {
        return TypeOfBidPrice.get(typeOfBidPriceRaw());
    }

    /**
     * Type Of Bid Price
     *
     * @return the value as it was sent
     */
    public short typeOfBidPriceRaw() {
        return (short) (buffer.getByte(offset + TYPE_OF_BID_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Liquidity provider presence indicator, only provided for instruments traded on a LP quote driven book
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Liquidity provider presence indicator, only provided for instruments traded on a LP quote driven book
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the level in the order book for the given aggregate quote, derived from it's price value
     *
     * @return the value
     */
    public short quoteNumber() {
        return (short) (buffer.getByte(offset + QUOTE_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Applicable to all prices in the message
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", quoteLinkId=").append(quoteLinkId());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", numberAskOrders=").append(numberAskOrders());
        builder.append(", numberBidOrders=").append(numberBidOrders());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        TypeOfAskPrice typeOfAskPrice = typeOfAskPrice();
        if (typeOfAskPrice == null) {
            builder.append(", typeOfAskPrice=").append(typeOfAskPriceRaw());
        }
        else {
            builder.append(", typeOfAskPrice=").append(typeOfAskPrice.name());
        }
        TypeOfBidPrice typeOfBidPrice = typeOfBidPrice();
        if (typeOfBidPrice == null) {
            builder.append(", typeOfBidPrice=").append(typeOfBidPriceRaw());
        }
        else {
            builder.append(", typeOfBidPrice=").append(typeOfBidPrice.name());
        }
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", quoteNumber=").append(quoteNumber());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
