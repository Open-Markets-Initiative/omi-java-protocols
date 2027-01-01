package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums.CollarRejType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums.OrderEventType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums.OrderSideOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums.RejectionOrigin;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.enums.TimeInForceOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.groups.ModifiableShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.groups.ModifiableShortCodesGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.groups.ShortCodesDetailsModifiableGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.groups.ShortCodesDetailsModifiableGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_70.types.TextView;

/**
 * Represents the DcShortOrderRejectMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCShortOrderRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcShortOrderRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Short Order Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 118;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #orderEventType()} starts, from the message's start.
     */
    public static final int ORDER_EVENT_TYPE_OFFSET = 20;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 21;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 29;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 37;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 45;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 46;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 54;

    /**
     * Where {@link #oeginFromMemberOptional()} starts, from the message's start.
     */
    public static final int OEGIN_FROM_MEMBER_OPTIONAL_OFFSET = 62;

    /**
     * Where {@link #oegoutTimeToMe()} starts, from the message's start.
     */
    public static final int OEGOUT_TIME_TO_ME_OFFSET = 70;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 78;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 86;

    /**
     * Where {@link #breachedCollarPrice()} starts, from the message's start.
     */
    public static final int BREACHED_COLLAR_PRICE_OFFSET = 90;

    /**
     * Where {@link #collarRejType()} starts, from the message's start.
     */
    public static final int COLLAR_REJ_TYPE_OFFSET = 98;

    /**
     * Where {@link #rejectedMessage()} starts, from the message's start.
     */
    public static final int REJECTED_MESSAGE_OFFSET = 99;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 100;

    /**
     * Where {@link #miFidIndicatorsOptional()} starts, from the message's start.
     */
    public static final int MI_FID_INDICATORS_OPTIONAL_OFFSET = 102;

    /**
     * Where {@link #oeSessionIdOptional()} starts, from the message's start.
     */
    public static final int OE_SESSION_ID_OPTIONAL_OFFSET = 103;

    /**
     * Where {@link #orderSideOptional()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OPTIONAL_OFFSET = 111;

    /**
     * Where {@link #timeInForceOptional()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OPTIONAL_OFFSET = 112;

    /**
     * Where {@link #rejectionOrigin()} starts, from the message's start.
     */
    public static final int REJECTION_ORIGIN_OFFSET = 113;

    /**
     * Where {@link #modifiableShortCodesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MODIFIABLE_SHORT_CODES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 114;

    /**
     * Where {@link #modifiableShortCodesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MODIFIABLE_SHORT_CODES_GROUPS_NUM_IN_GROUP_OFFSET = 115;

    /**
     * Where {@link #modifiableShortCodesGroup()} starts, from the message's start.
     */
    public static final int MODIFIABLE_SHORT_CODES_GROUP_OFFSET = 116;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final ModifiableShortCodesGroupList modifiableShortCodesGroupList = new ModifiableShortCodesGroupList();

    private final ShortCodesDetailsModifiableGroupList shortCodesDetailsModifiableGroupList = new ShortCodesDetailsModifiableGroupList();

    private int modifiableShortCodesGroupStart;

    private int modifiableShortCodesGroupCount;

    private int modifiableShortCodesGroupStride;

    private int modifiableShortCodesGroupEnd;

    private int shortCodesDetailsModifiableGroupStart;

    private int shortCodesDetailsModifiableGroupCount;

    private int shortCodesDetailsModifiableGroupStride;

    private int shortCodesDetailsModifiableGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcShortOrderRejectMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = MODIFIABLE_SHORT_CODES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = modifiableShortCodesGroupsNumInGroup();
        stride = modifiableShortCodesGroupsBlockLengthShort();
        if (stride < ModifiableShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Short Order Reject Message states its Modifiable Short Codes Group entries are " + stride + " bytes, fewer than the " + ModifiableShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        modifiableShortCodesGroupStart = (int) at;
        modifiableShortCodesGroupCount = (int) count;
        modifiableShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        modifiableShortCodesGroupEnd = (int) at;

        at = modifiableShortCodesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = shortCodesDetailsModifiableGroupsNumInGroup();
        stride = shortCodesDetailsModifiableGroupsBlockLengthShort();
        if (stride < ShortCodesDetailsModifiableGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Short Order Reject Message states its Short Codes Details Modifiable Group entries are " + stride + " bytes, fewer than the " + ShortCodesDetailsModifiableGroupEntry.BYTE_LENGTH + " this library reads");
        }
        shortCodesDetailsModifiableGroupStart = (int) at;
        shortCodesDetailsModifiableGroupCount = (int) count;
        shortCodesDetailsModifiableGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        shortCodesDetailsModifiableGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * orderEventType
     *
     * @return the value, or null when the protocol declares none for {@link #orderEventTypeRaw()}
     */
    public OrderEventType orderEventType() {
        return OrderEventType.get(orderEventTypeRaw());
    }

    /**
     * orderEventType
     *
     * @return the value as it was sent
     */
    public short orderEventTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTime() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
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
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oeginFromMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEGIN_FROM_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegoutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEGOUT_TIME_TO_ME_OFFSET);
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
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
     * breachedCollarPrice
     *
     * @return the value
     */
    public long breachedCollarPrice() {
        return Codec.getLongLE(buffer, offset + BREACHED_COLLAR_PRICE_OFFSET);
    }

    /**
     * collarRejType
     *
     * @return the value, or null when the protocol declares none for {@link #collarRejTypeRaw()}
     */
    public CollarRejType collarRejType() {
        return CollarRejType.get(collarRejTypeRaw());
    }

    /**
     * collarRejType
     *
     * @return the value as it was sent
     */
    public short collarRejTypeRaw() {
        return (short) (buffer.getByte(offset + COLLAR_REJ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * rejectedMessage
     *
     * @return the value
     */
    public short rejectedMessage() {
        return (short) (buffer.getByte(offset + REJECTED_MESSAGE_OFFSET) & 0xFF);
    }

    /**
     * errorCode
     *
     * @return the value
     */
    public int errorCode() {
        return Codec.getShortLE(buffer, offset + ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte miFidIndicatorsOptional() {
        return buffer.getByte(offset + MI_FID_INDICATORS_OPTIONAL_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #miFidIndicatorsOptional()}
     */
    public boolean miFidIndicatorsOptionalDeaIndicator() {
        return (miFidIndicatorsOptional() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #miFidIndicatorsOptional()}
     */
    public boolean miFidIndicatorsOptionalInvestmentAlgoIndicator() {
        return ((miFidIndicatorsOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #miFidIndicatorsOptional()}
     */
    public boolean miFidIndicatorsOptionalExecutionAlgoIndicator() {
        return ((miFidIndicatorsOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #miFidIndicatorsOptional()}
     */
    public boolean miFidIndicatorsOptionalCommodityDerivativeIndicator() {
        return ((miFidIndicatorsOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #miFidIndicatorsOptional()}
     */
    public boolean miFidIndicatorsOptionalDeferralIndicator() {
        return ((miFidIndicatorsOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * FRMARAMPLP
     *
     * @return bit 5 of {@link #miFidIndicatorsOptional()}
     */
    public boolean miFidIndicatorsOptionalFrmaramplp() {
        return ((miFidIndicatorsOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #miFidIndicatorsOptional()}
     */
    public int miFidIndicatorsOptionalReserved7To() {
        return (int) ((miFidIndicatorsOptional() >>> 6) & 0x3L);
    }

    /**
     * oESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oeSessionIdOptional() {
        return Codec.getLongLE(buffer, offset + OE_SESSION_ID_OPTIONAL_OFFSET);
    }

    /**
     * orderSide
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideOptionalRaw()}
     */
    public OrderSideOptional orderSideOptional() {
        return OrderSideOptional.get(orderSideOptionalRaw());
    }

    /**
     * orderSide
     *
     * @return the value as it was sent
     */
    public short orderSideOptionalRaw() {
        return (short) (buffer.getByte(offset + ORDER_SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceOptionalRaw()}
     */
    public TimeInForceOptional timeInForceOptional() {
        return TimeInForceOptional.get(timeInForceOptionalRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceOptionalRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * rejectionOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #rejectionOriginRaw()}
     */
    public RejectionOrigin rejectionOrigin() {
        return RejectionOrigin.get(rejectionOriginRaw());
    }

    /**
     * rejectionOrigin
     *
     * @return the value as it was sent
     */
    public short rejectionOriginRaw() {
        return (short) (buffer.getByte(offset + REJECTION_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short modifiableShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MODIFIABLE_SHORT_CODES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short modifiableShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MODIFIABLE_SHORT_CODES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short shortCodesDetailsModifiableGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsModifiableGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsModifiableGroupsBlockLengthShort() {
        return modifiableShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short shortCodesDetailsModifiableGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsModifiableGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsModifiableGroupsNumInGroup() {
        return modifiableShortCodesGroupEnd + 1;
    }

    /**
     * ModifiableShortCodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #modifiableShortCodesGroupsNumInGroup()} counts
     */
    public ModifiableShortCodesGroupList modifiableShortCodesGroup() {
        return modifiableShortCodesGroupList.wrap(buffer, offset + modifiableShortCodesGroupStart, modifiableShortCodesGroupCount, modifiableShortCodesGroupStride);
    }

    /**
     * ShortCodesDetailsModifiable
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #shortCodesDetailsModifiableGroupsNumInGroup()} counts
     */
    public ShortCodesDetailsModifiableGroupList shortCodesDetailsModifiableGroup() {
        return shortCodesDetailsModifiableGroupList.wrap(buffer, offset + shortCodesDetailsModifiableGroupStart, shortCodesDetailsModifiableGroupCount, shortCodesDetailsModifiableGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        OrderEventType orderEventType = orderEventType();
        if (orderEventType == null) {
            builder.append(", orderEventType=").append(orderEventTypeRaw());
        }
        else {
            builder.append(", orderEventType=").append(orderEventType.name());
        }
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", firmId=").append(firmId());
        builder.append(", oeginFromMemberOptional=").append(oeginFromMemberOptional());
        builder.append(", oegoutTimeToMe=").append(oegoutTimeToMe());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", breachedCollarPrice=").append(breachedCollarPrice());
        CollarRejType collarRejType = collarRejType();
        if (collarRejType == null) {
            builder.append(", collarRejType=").append(collarRejTypeRaw());
        }
        else {
            builder.append(", collarRejType=").append(collarRejType.name());
        }
        builder.append(", rejectedMessage=").append(rejectedMessage());
        builder.append(", errorCode=").append(errorCode());
        builder.append(", miFidIndicatorsOptional=").append(miFidIndicatorsOptional());
        builder.append(", oeSessionIdOptional=").append(Long.toUnsignedString(oeSessionIdOptional()));
        OrderSideOptional orderSideOptional = orderSideOptional();
        if (orderSideOptional == null) {
            builder.append(", orderSideOptional=").append(orderSideOptionalRaw());
        }
        else {
            builder.append(", orderSideOptional=").append(orderSideOptional.name());
        }
        TimeInForceOptional timeInForceOptional = timeInForceOptional();
        if (timeInForceOptional == null) {
            builder.append(", timeInForceOptional=").append(timeInForceOptionalRaw());
        }
        else {
            builder.append(", timeInForceOptional=").append(timeInForceOptional.name());
        }
        RejectionOrigin rejectionOrigin = rejectionOrigin();
        if (rejectionOrigin == null) {
            builder.append(", rejectionOrigin=").append(rejectionOriginRaw());
        }
        else {
            builder.append(", rejectionOrigin=").append(rejectionOrigin.name());
        }
        builder.append(", modifiableShortCodesGroupsBlockLengthShort=").append(modifiableShortCodesGroupsBlockLengthShort());
        builder.append(", modifiableShortCodesGroupsNumInGroup=").append(modifiableShortCodesGroupsNumInGroup());
        builder.append(", shortCodesDetailsModifiableGroupsBlockLengthShort=").append(shortCodesDetailsModifiableGroupsBlockLengthShort());
        builder.append(", shortCodesDetailsModifiableGroupsNumInGroup=").append(shortCodesDetailsModifiableGroupsNumInGroup());
        builder.append(", modifiableShortCodesGroup=[");
        ModifiableShortCodesGroupList entries = modifiableShortCodesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", shortCodesDetailsModifiableGroup=[");
        ShortCodesDetailsModifiableGroupList entries1 = shortCodesDetailsModifiableGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
