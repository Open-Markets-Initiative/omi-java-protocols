package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.enums.IndexLevelType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.enums.IndexPriceCode;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.types.Message;

/**
 * Represents the RealTimeIndexMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * RealTimeIndexMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RealTimeIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Real Time Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 9;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 10;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 18;

    /**
     * Where {@link #indexLevel()} starts, from the message's start.
     */
    public static final int INDEX_LEVEL_OFFSET = 22;

    /**
     * Where {@link #pctgOfCapitalization()} starts, from the message's start.
     */
    public static final int PCTG_OF_CAPITALIZATION_OFFSET = 30;

    /**
     * Where {@link #prctVarfromPrevClose()} starts, from the message's start.
     */
    public static final int PRCT_VARFROM_PREV_CLOSE_OFFSET = 38;

    /**
     * Where {@link #numTradedInstruments()} starts, from the message's start.
     */
    public static final int NUM_TRADED_INSTRUMENTS_OFFSET = 46;

    /**
     * Where {@link #indexLevelType()} starts, from the message's start.
     */
    public static final int INDEX_LEVEL_TYPE_OFFSET = 48;

    /**
     * Where {@link #indexPriceCode()} starts, from the message's start.
     */
    public static final int INDEX_PRICE_CODE_OFFSET = 49;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RealTimeIndexMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * indexLevel
     *
     * @return the value
     */
    public long indexLevel() {
        return Codec.getLongLE(buffer, offset + INDEX_LEVEL_OFFSET);
    }

    /**
     * pctgOfCapitalization
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long pctgOfCapitalization() {
        return Codec.getLongLE(buffer, offset + PCTG_OF_CAPITALIZATION_OFFSET);
    }

    /**
     * prctVarfromPrevClose
     *
     * @return the value
     */
    public long prctVarfromPrevClose() {
        return Codec.getLongLE(buffer, offset + PRCT_VARFROM_PREV_CLOSE_OFFSET);
    }

    /**
     * numTradedInstruments
     *
     * @return the value
     */
    public int numTradedInstruments() {
        return Codec.getShortLE(buffer, offset + NUM_TRADED_INSTRUMENTS_OFFSET) & 0xFFFF;
    }

    /**
     * indexLevelType
     *
     * @return the value, or null when the protocol declares none for {@link #indexLevelTypeRaw()}
     */
    public IndexLevelType indexLevelType() {
        return IndexLevelType.get(indexLevelTypeRaw());
    }

    /**
     * indexLevelType
     *
     * @return the value as it was sent
     */
    public short indexLevelTypeRaw() {
        return (short) (buffer.getByte(offset + INDEX_LEVEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * indexPriceCode
     *
     * @return the value, or null when the protocol declares none for {@link #indexPriceCodeRaw()}
     */
    public IndexPriceCode indexPriceCode() {
        return IndexPriceCode.get(indexPriceCodeRaw());
    }

    /**
     * indexPriceCode
     *
     * @return the value as it was sent
     */
    public short indexPriceCodeRaw() {
        return (short) (buffer.getByte(offset + INDEX_PRICE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventTime=").append(eventTime());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", indexLevel=").append(indexLevel());
        builder.append(", pctgOfCapitalization=").append(Long.toUnsignedString(pctgOfCapitalization()));
        builder.append(", prctVarfromPrevClose=").append(prctVarfromPrevClose());
        builder.append(", numTradedInstruments=").append(numTradedInstruments());
        IndexLevelType indexLevelType = indexLevelType();
        if (indexLevelType == null) {
            builder.append(", indexLevelType=").append(indexLevelTypeRaw());
        }
        else {
            builder.append(", indexLevelType=").append(indexLevelType.name());
        }
        IndexPriceCode indexPriceCode = indexPriceCode();
        if (indexPriceCode == null) {
            builder.append(", indexPriceCode=").append(indexPriceCodeRaw());
        }
        else {
            builder.append(", indexPriceCode=").append(indexPriceCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
