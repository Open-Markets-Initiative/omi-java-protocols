package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums.OpenPositionIndicator;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Message;

/**
 * Represents the OpenPositionMessage message from the MarketInformation protocol.
 *
 * <p>
 * The Open Position message indicates the current number of open positions for a particular instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenPositionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Position Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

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
     * Where {@link #tradingDate()} starts, from the message's start.
     */
    public static final int TRADING_DATE_OFFSET = 12;

    /**
     * Where {@link #openPosition()} starts, from the message's start.
     */
    public static final int OPEN_POSITION_OFFSET = 20;

    /**
     * Where {@link #transactionNumber()} starts, from the message's start.
     */
    public static final int TRANSACTION_NUMBER_OFFSET = 24;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 28;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 32;

    /**
     * Where {@link #openPositionIndicator()} starts, from the message's start.
     */
    public static final int OPEN_POSITION_INDICATOR_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenPositionMessage() {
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
     * Date of trading day (YYYYMMDD)
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradingDate() {
        return Codec.getClock(buffer, offset + TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Number of open positions
     *
     * @return the value
     */
    public long openPosition() {
        return Codec.getIntBE(buffer, offset + OPEN_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of transactions when OpenPositionIndicator = 0
     *
     * @return the value
     */
    public long transactionNumber() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * The field defines whether: -the NOP value being sent is a value calculated during the quotation based on the incoming TRANSACTION messages – and thus an estimated value -the NOP value being sent is the last on a given day -the value being sent is a verified value
     *
     * @return the value, or null when the protocol declares none for {@link #openPositionIndicatorRaw()}
     */
    public OpenPositionIndicator openPositionIndicator() {
        return OpenPositionIndicator.get(openPositionIndicatorRaw());
    }

    /**
     * The field defines whether: -the NOP value being sent is a value calculated during the quotation based on the incoming TRANSACTION messages – and thus an estimated value -the NOP value being sent is the last on a given day -the value being sent is a verified value
     *
     * @return the value as it was sent
     */
    public char openPositionIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_POSITION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", tradingDate=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_OFFSET, 8);
        builder.append(", openPosition=").append(openPosition());
        builder.append(", transactionNumber=").append(transactionNumber());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        OpenPositionIndicator openPositionIndicator = openPositionIndicator();
        if (openPositionIndicator == null) {
            builder.append(", openPositionIndicator=").append(openPositionIndicatorRaw());
        }
        else {
            builder.append(", openPositionIndicator=").append(openPositionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
