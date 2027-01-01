package omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.types.Message;
import omi.flyweights.gpw.bondspot.bonds.xdp.v6_8.types.TextView;

/**
 * Represents the InterestForSettlementDayMessage message from the Bonds protocol.
 *
 * <p>
 * This message informs about the interest for settlement day for bonds and mortgage-backed bonds
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InterestForSettlementDayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Interest For Settlement Day Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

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
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 20;

    /**
     * Where {@link #interest()} starts, from the message's start.
     */
    public static final int INTEREST_OFFSET = 28;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 32;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 34;

    /**
     * Where {@link #interestScaleCode()} starts, from the message's start.
     */
    public static final int INTEREST_SCALE_CODE_OFFSET = 37;

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InterestForSettlementDayMessage() {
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
     * Settlement date (YYYYMMDD)
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long settlementDate() {
        return Codec.getClock(buffer, offset + SETTLEMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Interest for the settlement day defined by field "SettlementDate". Provided with 0 if settlement date is not significant
     *
     * @return the value
     */
    public long interest() {
        return Codec.getIntBE(buffer, offset + INTEREST_OFFSET) & 0xFFFFFFFFL;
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
     * Code of the currency in which the interest is determined
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Code of the currency in which the interest is determined
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Applicable to the interest for the settlement day
     *
     * @return the value
     */
    public short interestScaleCode() {
        return (short) (buffer.getByte(offset + INTEREST_SCALE_CODE_OFFSET) & 0xFF);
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
        builder.append(", settlementDate=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_DATE_OFFSET, 8);
        builder.append(", interest=").append(interest());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", currency=").append(currency());
        builder.append(", interestScaleCode=").append(interestScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
