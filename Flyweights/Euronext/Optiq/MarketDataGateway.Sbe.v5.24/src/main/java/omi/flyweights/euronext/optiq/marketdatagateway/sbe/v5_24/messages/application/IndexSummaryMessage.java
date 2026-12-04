package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_24.types.Message;

/**
 * Represents the IndexSummaryMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * IndexSummaryMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 126;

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
     * Where {@link #openingLevel()} starts, from the message's start.
     */
    public static final int OPENING_LEVEL_OFFSET = 22;

    /**
     * Where {@link #openingTime()} starts, from the message's start.
     */
    public static final int OPENING_TIME_OFFSET = 30;

    /**
     * Where {@link #confirmedReferenceLevel()} starts, from the message's start.
     */
    public static final int CONFIRMED_REFERENCE_LEVEL_OFFSET = 38;

    /**
     * Where {@link #confirmedReferenceTime()} starts, from the message's start.
     */
    public static final int CONFIRMED_REFERENCE_TIME_OFFSET = 46;

    /**
     * Where {@link #closingReferenceLevel()} starts, from the message's start.
     */
    public static final int CLOSING_REFERENCE_LEVEL_OFFSET = 54;

    /**
     * Where {@link #closingReferenceTime()} starts, from the message's start.
     */
    public static final int CLOSING_REFERENCE_TIME_OFFSET = 62;

    /**
     * Where {@link #prctVarfromPrevClose()} starts, from the message's start.
     */
    public static final int PRCT_VARFROM_PREV_CLOSE_OFFSET = 70;

    /**
     * Where {@link #highLevel()} starts, from the message's start.
     */
    public static final int HIGH_LEVEL_OFFSET = 78;

    /**
     * Where {@link #highTime()} starts, from the message's start.
     */
    public static final int HIGH_TIME_OFFSET = 86;

    /**
     * Where {@link #lowLevel()} starts, from the message's start.
     */
    public static final int LOW_LEVEL_OFFSET = 94;

    /**
     * Where {@link #lowTime()} starts, from the message's start.
     */
    public static final int LOW_TIME_OFFSET = 102;

    /**
     * Where {@link #liquidationLevel()} starts, from the message's start.
     */
    public static final int LIQUIDATION_LEVEL_OFFSET = 110;

    /**
     * Where {@link #liquidationTime()} starts, from the message's start.
     */
    public static final int LIQUIDATION_TIME_OFFSET = 118;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexSummaryMessage() {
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
     * openingLevel
     *
     * @return the value
     */
    public long openingLevel() {
        return Codec.getLongLE(buffer, offset + OPENING_LEVEL_OFFSET);
    }

    /**
     * openingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long openingTime() {
        return Codec.getLongLE(buffer, offset + OPENING_TIME_OFFSET);
    }

    /**
     * confirmedReferenceLevel
     *
     * @return the value
     */
    public long confirmedReferenceLevel() {
        return Codec.getLongLE(buffer, offset + CONFIRMED_REFERENCE_LEVEL_OFFSET);
    }

    /**
     * confirmedReferenceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long confirmedReferenceTime() {
        return Codec.getLongLE(buffer, offset + CONFIRMED_REFERENCE_TIME_OFFSET);
    }

    /**
     * closingReferenceLevel
     *
     * @return the value
     */
    public long closingReferenceLevel() {
        return Codec.getLongLE(buffer, offset + CLOSING_REFERENCE_LEVEL_OFFSET);
    }

    /**
     * closingReferenceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long closingReferenceTime() {
        return Codec.getLongLE(buffer, offset + CLOSING_REFERENCE_TIME_OFFSET);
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
     * highLevel
     *
     * @return the value
     */
    public long highLevel() {
        return Codec.getLongLE(buffer, offset + HIGH_LEVEL_OFFSET);
    }

    /**
     * highTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long highTime() {
        return Codec.getLongLE(buffer, offset + HIGH_TIME_OFFSET);
    }

    /**
     * lowLevel
     *
     * @return the value
     */
    public long lowLevel() {
        return Codec.getLongLE(buffer, offset + LOW_LEVEL_OFFSET);
    }

    /**
     * lowTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lowTime() {
        return Codec.getLongLE(buffer, offset + LOW_TIME_OFFSET);
    }

    /**
     * liquidationLevel
     *
     * @return the value
     */
    public long liquidationLevel() {
        return Codec.getLongLE(buffer, offset + LIQUIDATION_LEVEL_OFFSET);
    }

    /**
     * liquidationTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long liquidationTime() {
        return Codec.getLongLE(buffer, offset + LIQUIDATION_TIME_OFFSET);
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
        builder.append(", openingLevel=").append(openingLevel());
        builder.append(", openingTime=").append(openingTime());
        builder.append(", confirmedReferenceLevel=").append(confirmedReferenceLevel());
        builder.append(", confirmedReferenceTime=").append(confirmedReferenceTime());
        builder.append(", closingReferenceLevel=").append(closingReferenceLevel());
        builder.append(", closingReferenceTime=").append(closingReferenceTime());
        builder.append(", prctVarfromPrevClose=").append(prctVarfromPrevClose());
        builder.append(", highLevel=").append(highLevel());
        builder.append(", highTime=").append(highTime());
        builder.append(", lowLevel=").append(lowLevel());
        builder.append(", lowTime=").append(lowTime());
        builder.append(", liquidationLevel=").append(liquidationLevel());
        builder.append(", liquidationTime=").append(liquidationTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
