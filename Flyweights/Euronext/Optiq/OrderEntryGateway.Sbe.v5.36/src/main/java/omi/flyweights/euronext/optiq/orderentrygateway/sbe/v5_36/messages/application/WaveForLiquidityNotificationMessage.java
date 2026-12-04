package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.enums.EmmOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.enums.IoiQualityIndication;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.enums.IoiQuantity;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.enums.IoiSide;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.enums.IoiType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_36.types.TextView;

/**
 * Represents the WaveForLiquidityNotificationMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * WaveForLiquidityNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WaveForLiquidityNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wave For Liquidity Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 111;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #oegInFromMember()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_MEMBER_OFFSET = 20;

    /**
     * Where {@link #oegOutTimeToMe()} starts, from the message's start.
     */
    public static final int OEG_OUT_TIME_TO_ME_OFFSET = 28;

    /**
     * Where {@link #bookInOptional()} starts, from the message's start.
     */
    public static final int BOOK_IN_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #ioiIdOptional()} starts, from the message's start.
     */
    public static final int IOI_ID_OPTIONAL_OFFSET = 68;

    /**
     * Where {@link #exchangeIoiIdOptional()} starts, from the message's start.
     */
    public static final int EXCHANGE_IOI_ID_OPTIONAL_OFFSET = 76;

    /**
     * Where {@link #ioiType()} starts, from the message's start.
     */
    public static final int IOI_TYPE_OFFSET = 84;

    /**
     * Where {@link #originalIoiid()} starts, from the message's start.
     */
    public static final int ORIGINAL_IOIID_OFFSET = 85;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 93;

    /**
     * Where {@link #emmOptional()} starts, from the message's start.
     */
    public static final int EMM_OPTIONAL_OFFSET = 97;

    /**
     * Where {@link #ioiSide()} starts, from the message's start.
     */
    public static final int IOI_SIDE_OFFSET = 98;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 99;

    /**
     * Where {@link #ioiQuantity()} starts, from the message's start.
     */
    public static final int IOI_QUANTITY_OFFSET = 107;

    /**
     * Where {@link #ioiQualityIndication()} starts, from the message's start.
     */
    public static final int IOI_QUALITY_INDICATION_OFFSET = 108;

    /**
     * Where {@link #errorCodeOptional()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OPTIONAL_OFFSET = 109;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WaveForLiquidityNotificationMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegInFromMember() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegOutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TIME_TO_ME_OFFSET);
    }

    /**
     * bookIn
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bookInOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OPTIONAL_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bookOutTimeOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegInFromMeOptional() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * iOIID
     *
     * @return the value
     */
    public long ioiIdOptional() {
        return Codec.getLongLE(buffer, offset + IOI_ID_OPTIONAL_OFFSET);
    }

    /**
     * exchangeIOIID
     *
     * @return the value
     */
    public long exchangeIoiIdOptional() {
        return Codec.getLongLE(buffer, offset + EXCHANGE_IOI_ID_OPTIONAL_OFFSET);
    }

    /**
     * iOIType
     *
     * @return the value, or null when the protocol declares none for {@link #ioiTypeRaw()}
     */
    public IoiType ioiType() {
        return IoiType.get(ioiTypeRaw());
    }

    /**
     * iOIType
     *
     * @return the value as it was sent
     */
    public short ioiTypeRaw() {
        return (short) (buffer.getByte(offset + IOI_TYPE_OFFSET) & 0xFF);
    }

    /**
     * originalIOIID
     *
     * @return the value
     */
    public long originalIoiid() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_IOIID_OFFSET);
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
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmOptionalRaw()}
     */
    public EmmOptional emmOptional() {
        return EmmOptional.get(emmOptionalRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmOptionalRaw() {
        return (short) (buffer.getByte(offset + EMM_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * iOISide
     *
     * @return the value, or null when the protocol declares none for {@link #ioiSideRaw()}
     */
    public IoiSide ioiSide() {
        return IoiSide.get(ioiSideRaw());
    }

    /**
     * iOISide
     *
     * @return the value as it was sent
     */
    public short ioiSideRaw() {
        return (short) (buffer.getByte(offset + IOI_SIDE_OFFSET) & 0xFF);
    }

    /**
     * orderQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQuantity() {
        return Codec.getLongLE(buffer, offset + ORDER_QUANTITY_OFFSET);
    }

    /**
     * iOIQuantity
     *
     * @return the value, or null when the protocol declares none for {@link #ioiQuantityRaw()}
     */
    public IoiQuantity ioiQuantity() {
        return IoiQuantity.get(ioiQuantityRaw());
    }

    /**
     * iOIQuantity
     *
     * @return the value as it was sent
     */
    public short ioiQuantityRaw() {
        return (short) (buffer.getByte(offset + IOI_QUANTITY_OFFSET) & 0xFF);
    }

    /**
     * iOIQualityIndication
     *
     * @return the value, or null when the protocol declares none for {@link #ioiQualityIndicationRaw()}
     */
    public IoiQualityIndication ioiQualityIndication() {
        return IoiQualityIndication.get(ioiQualityIndicationRaw());
    }

    /**
     * iOIQualityIndication
     *
     * @return the value as it was sent
     */
    public short ioiQualityIndicationRaw() {
        return (short) (buffer.getByte(offset + IOI_QUALITY_INDICATION_OFFSET) & 0xFF);
    }

    /**
     * errorCode
     *
     * @return the value
     */
    public int errorCodeOptional() {
        return Codec.getShortLE(buffer, offset + ERROR_CODE_OPTIONAL_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", oegInFromMember=").append(Long.toUnsignedString(oegInFromMember()));
        builder.append(", oegOutTimeToMe=").append(Long.toUnsignedString(oegOutTimeToMe()));
        builder.append(", bookInOptional=").append(Long.toUnsignedString(bookInOptional()));
        builder.append(", bookOutTimeOptional=").append(Long.toUnsignedString(bookOutTimeOptional()));
        builder.append(", oegInFromMeOptional=").append(Long.toUnsignedString(oegInFromMeOptional()));
        builder.append(", oegOutToMemberOptional=").append(Long.toUnsignedString(oegOutToMemberOptional()));
        builder.append(", ioiIdOptional=").append(ioiIdOptional());
        builder.append(", exchangeIoiIdOptional=").append(exchangeIoiIdOptional());
        IoiType ioiType = ioiType();
        if (ioiType == null) {
            builder.append(", ioiType=").append(ioiTypeRaw());
        }
        else {
            builder.append(", ioiType=").append(ioiType.name());
        }
        builder.append(", originalIoiid=").append(originalIoiid());
        builder.append(", symbolIndex=").append(symbolIndex());
        EmmOptional emmOptional = emmOptional();
        if (emmOptional == null) {
            builder.append(", emmOptional=").append(emmOptionalRaw());
        }
        else {
            builder.append(", emmOptional=").append(emmOptional.name());
        }
        IoiSide ioiSide = ioiSide();
        if (ioiSide == null) {
            builder.append(", ioiSide=").append(ioiSideRaw());
        }
        else {
            builder.append(", ioiSide=").append(ioiSide.name());
        }
        builder.append(", orderQuantity=").append(Long.toUnsignedString(orderQuantity()));
        IoiQuantity ioiQuantity = ioiQuantity();
        if (ioiQuantity == null) {
            builder.append(", ioiQuantity=").append(ioiQuantityRaw());
        }
        else {
            builder.append(", ioiQuantity=").append(ioiQuantity.name());
        }
        IoiQualityIndication ioiQualityIndication = ioiQualityIndication();
        if (ioiQualityIndication == null) {
            builder.append(", ioiQualityIndication=").append(ioiQualityIndicationRaw());
        }
        else {
            builder.append(", ioiQualityIndication=").append(ioiQualityIndication.name());
        }
        builder.append(", errorCodeOptional=").append(errorCodeOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
