package omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums.AlgorithmIndicator;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums.MaturityIndicator;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums.MessageIndicator;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums.MessageLevel;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.types.Message;

/**
 * Represents the YieldToMaturityMessage message from the Bonds protocol.
 *
 * <p>
 * This message informs about the values of particular types of yield to maturity (YTM)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class YieldToMaturityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Yield To Maturity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 12;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 24;

    /**
     * Where {@link #ytmScaleCode()} starts, from the message's start.
     */
    public static final int YTM_SCALE_CODE_OFFSET = 26;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 27;

    /**
     * Where {@link #ytm()} starts, from the message's start.
     */
    public static final int YTM_OFFSET = 28;

    /**
     * Where {@link #messageIndicator()} starts, from the message's start.
     */
    public static final int MESSAGE_INDICATOR_OFFSET = 32;

    /**
     * Where {@link #algorithmIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHM_INDICATOR_OFFSET = 33;

    /**
     * Where {@link #maturityIndicator()} starts, from the message's start.
     */
    public static final int MATURITY_INDICATOR_OFFSET = 34;

    /**
     * Where {@link #messageLevel()} starts, from the message's start.
     */
    public static final int MESSAGE_LEVEL_OFFSET = 35;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 36;

    /**
     * Where {@link #tradeIdNumber()} starts, from the message's start.
     */
    public static final int TRADE_ID_NUMBER_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public YieldToMaturityMessage() {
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
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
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
     * Stock Exchange date (YYYYMMDD)
     *
     * @return the value
     */
    public long date() {
        return Codec.getIntBE(buffer, offset + DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the value of the price depending on the indicator in field MessageIndicator
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Applicable to the YTM
     *
     * @return the value
     */
    public short ytmScaleCode() {
        return (short) (buffer.getByte(offset + YTM_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Applicable to the price
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the values of the Yield To Maturity depending on the indicator in field MessageIndicator
     *
     * @return the value
     */
    public long ytm() {
        return Codec.getIntBE(buffer, offset + YTM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the value of the fields 'Price' and 'YTM'
     *
     * @return the value, or null when the protocol declares none for {@link #messageIndicatorRaw()}
     */
    public MessageIndicator messageIndicator() {
        return MessageIndicator.get(messageIndicatorRaw());
    }

    /**
     * Indicates the value of the fields 'Price' and 'YTM'
     *
     * @return the value as it was sent
     */
    public char messageIndicatorRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Field includes information about the methodology of calculating YTM
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmIndicatorRaw()}
     */
    public AlgorithmIndicator algorithmIndicator() {
        return AlgorithmIndicator.get(algorithmIndicatorRaw());
    }

    /**
     * Field includes information about the methodology of calculating YTM
     *
     * @return the value as it was sent
     */
    public char algorithmIndicatorRaw() {
        return (char) (buffer.getByte(offset + ALGORITHM_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Maturity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #maturityIndicatorRaw()}
     */
    public MaturityIndicator maturityIndicator() {
        return MaturityIndicator.get(maturityIndicatorRaw());
    }

    /**
     * Maturity Indicator
     *
     * @return the value as it was sent
     */
    public char maturityIndicatorRaw() {
        return (char) (buffer.getByte(offset + MATURITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Message Level
     *
     * @return the value, or null when the protocol declares none for {@link #messageLevelRaw()}
     */
    public MessageLevel messageLevel() {
        return MessageLevel.get(messageLevelRaw());
    }

    /**
     * Message Level
     *
     * @return the value as it was sent
     */
    public char messageLevelRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Maturity date (YYYYMMDD)
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntBE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * If the field "Message indicator" = 'T', it is the unique trade number for the given instrument during the given trading session
     *
     * @return the value
     */
    public long tradeIdNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_ID_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", date=").append(date());
        builder.append(", price=").append(price());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", ytmScaleCode=").append(ytmScaleCode());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        builder.append(", ytm=").append(ytm());
        MessageIndicator messageIndicator = messageIndicator();
        if (messageIndicator == null) {
            builder.append(", messageIndicator=").append(messageIndicatorRaw());
        }
        else {
            builder.append(", messageIndicator=").append(messageIndicator.name());
        }
        AlgorithmIndicator algorithmIndicator = algorithmIndicator();
        if (algorithmIndicator == null) {
            builder.append(", algorithmIndicator=").append(algorithmIndicatorRaw());
        }
        else {
            builder.append(", algorithmIndicator=").append(algorithmIndicator.name());
        }
        MaturityIndicator maturityIndicator = maturityIndicator();
        if (maturityIndicator == null) {
            builder.append(", maturityIndicator=").append(maturityIndicatorRaw());
        }
        else {
            builder.append(", maturityIndicator=").append(maturityIndicator.name());
        }
        MessageLevel messageLevel = messageLevel();
        if (messageLevel == null) {
            builder.append(", messageLevel=").append(messageLevelRaw());
        }
        else {
            builder.append(", messageLevel=").append(messageLevel.name());
        }
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", tradeIdNumber=").append(tradeIdNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
