package omi.flyweights.gpw.wse.quotes.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.quotes.xdp.v6_8.enums.IoiTransType;
import omi.flyweights.gpw.wse.quotes.xdp.v6_8.enums.Side;
import omi.flyweights.gpw.wse.quotes.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.wse.quotes.xdp.v6_8.enums.TradeType;
import omi.flyweights.gpw.wse.quotes.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.quotes.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.quotes.xdp.v6_8.types.Message;
import omi.flyweights.gpw.wse.quotes.xdp.v6_8.types.TextView;

/**
 * Represents the IndicationOfInterestMessage message from the Quotes protocol.
 *
 * <p>
 * The Indication of Interest message disseminates an indication of interest for a given instrument to all participants
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicationOfInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indication Of Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 160;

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
     * Where {@link #ioiutpid()} starts, from the message's start.
     */
    public static final int IOIUTPID_OFFSET = 12;

    /**
     * Where {@link #ioiQty()} starts, from the message's start.
     */
    public static final int IOI_QTY_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #validityTime()} starts, from the message's start.
     */
    public static final int VALIDITY_TIME_OFFSET = 24;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 28;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 32;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 34;

    /**
     * Where {@link #ioiTransType()} starts, from the message's start.
     */
    public static final int IOI_TRANS_TYPE_OFFSET = 35;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 36;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 47;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 48;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 56;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 156;

    private final TextView firmIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView textView = new TextView(100, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicationOfInterestMessage() {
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
     * IOI identifier: uniqueness is guaranteed for the day for all instruments
     *
     * @return the value
     */
    public long ioiutpid() {
        return Codec.getIntBE(buffer, offset + IOIUTPID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional, IOI quantity
     *
     * @return the value
     */
    public long ioiQty() {
        return Codec.getIntBE(buffer, offset + IOI_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional, IOI price, to be calculated with PriceScaleCode
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional, indicates the IOI end of validity time (HHMMSS)
     *
     * @return the value
     */
    public long validityTime() {
        return Codec.getIntBE(buffer, offset + VALIDITY_TIME_OFFSET) & 0xFFFFFFFFL;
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
     * Applicable to all prices in the message
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the IOI type
     *
     * @return the value, or null when the protocol declares none for {@link #ioiTransTypeRaw()}
     */
    public IoiTransType ioiTransType() {
        return IoiTransType.get(ioiTransTypeRaw());
    }

    /**
     * Indicates the IOI type
     *
     * @return the value as it was sent
     */
    public char ioiTransTypeRaw() {
        return (char) (buffer.getByte(offset + IOI_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the Firm ID who issued the indication of interest if the IOI is not anonymous
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Indicates the side of the IOI
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the side of the IOI
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Optional, settlement date (YYYYMMDD)
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long settlementDate() {
        return Codec.getClock(buffer, offset + SETTLEMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Free text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * IOI trade type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * IOI trade type
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", ioiutpid=").append(ioiutpid());
        builder.append(", ioiQty=").append(ioiQty());
        builder.append(", price=").append(price());
        builder.append(", validityTime=").append(validityTime());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        IoiTransType ioiTransType = ioiTransType();
        if (ioiTransType == null) {
            builder.append(", ioiTransType=").append(ioiTransTypeRaw());
        }
        else {
            builder.append(", ioiTransType=").append(ioiTransType.name());
        }
        builder.append(", firmId=").append(firmId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", settlementDate=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_OFFSET, 8);
        builder.append(", text=").append(text());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
