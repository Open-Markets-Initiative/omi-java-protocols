package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.enums.GuaranteeFlagOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.enums.SessionOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.enums.TradeType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.groups.ShortTradeDeclarationsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.groups.ShortTradeDeclarationsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_56.types.Message;

/**
 * Represents the DcShortTradeDeclarationMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCShortTradeDeclarationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcShortTradeDeclarationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Short Trade Declaration Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 61;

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
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 20;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 28;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 29;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 33;

    /**
     * Where {@link #crossOrderIndicator()} starts, from the message's start.
     */
    public static final int CROSS_ORDER_INDICATOR_OFFSET = 37;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 38;

    /**
     * Where {@link #publicationTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_TIME_OFFSET = 46;

    /**
     * Where {@link #sessionOptional()} starts, from the message's start.
     */
    public static final int SESSION_OPTIONAL_OFFSET = 54;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 55;

    /**
     * Where {@link #settlementPeriodOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OPTIONAL_OFFSET = 56;

    /**
     * Where {@link #settlementFlagOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_FLAG_OPTIONAL_OFFSET = 57;

    /**
     * Where {@link #guaranteeFlagOptional()} starts, from the message's start.
     */
    public static final int GUARANTEE_FLAG_OPTIONAL_OFFSET = 58;

    /**
     * Where {@link #shortTradeDeclarationsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int SHORT_TRADE_DECLARATIONS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 59;

    /**
     * Where {@link #shortTradeDeclarationsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SHORT_TRADE_DECLARATIONS_GROUPS_NUM_IN_GROUP_OFFSET = 60;

    /**
     * Where {@link #shortTradeDeclarationsGroup()} starts, from the message's start.
     */
    public static final int SHORT_TRADE_DECLARATIONS_GROUP_OFFSET = 61;

    private final ShortTradeDeclarationsGroupList shortTradeDeclarationsGroupList = new ShortTradeDeclarationsGroupList();

    private int shortTradeDeclarationsGroupStart;

    private int shortTradeDeclarationsGroupCount;

    private int shortTradeDeclarationsGroupStride;

    private int shortTradeDeclarationsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcShortTradeDeclarationMessage() {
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

        at = SHORT_TRADE_DECLARATIONS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = shortTradeDeclarationsGroupsNumInGroup();
        stride = shortTradeDeclarationsGroupsBlockLengthShort();
        if (stride < ShortTradeDeclarationsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Short Trade Declaration Message states its Short Trade Declarations Group entries are " + stride + " bytes, fewer than the " + ShortTradeDeclarationsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        shortTradeDeclarationsGroupStart = (int) at;
        shortTradeDeclarationsGroupCount = (int) count;
        shortTradeDeclarationsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        shortTradeDeclarationsGroupEnd = (int) at;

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
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * executionID
     *
     * @return the value
     */
    public long executionId() {
        return Codec.getIntLE(buffer, offset + EXECUTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * crossOrderIndicator
     *
     * @return the value
     */
    public short crossOrderIndicator() {
        return (short) (buffer.getByte(offset + CROSS_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * tradeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * publicationTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long publicationTime() {
        return Codec.getLongLE(buffer, offset + PUBLICATION_TIME_OFFSET);
    }

    /**
     * session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionOptionalRaw()}
     */
    public SessionOptional sessionOptional() {
        return SessionOptional.get(sessionOptionalRaw());
    }

    /**
     * session
     *
     * @return the value as it was sent
     */
    public short sessionOptionalRaw() {
        return (short) (buffer.getByte(offset + SESSION_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * tradeType
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * tradeType
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * settlementPeriod
     *
     * @return the value
     */
    public short settlementPeriodOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_PERIOD_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * settlementFlag
     *
     * @return the value
     */
    public short settlementFlagOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_FLAG_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * guaranteeFlag
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteeFlagOptionalRaw()}
     */
    public GuaranteeFlagOptional guaranteeFlagOptional() {
        return GuaranteeFlagOptional.get(guaranteeFlagOptionalRaw());
    }

    /**
     * guaranteeFlag
     *
     * @return the value as it was sent
     */
    public short guaranteeFlagOptionalRaw() {
        return (short) (buffer.getByte(offset + GUARANTEE_FLAG_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short shortTradeDeclarationsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + SHORT_TRADE_DECLARATIONS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short shortTradeDeclarationsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SHORT_TRADE_DECLARATIONS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * ShortTradeDeclarations
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #shortTradeDeclarationsGroupsNumInGroup()} counts
     */
    public ShortTradeDeclarationsGroupList shortTradeDeclarationsGroup() {
        return shortTradeDeclarationsGroupList.wrap(buffer, offset + shortTradeDeclarationsGroupStart, shortTradeDeclarationsGroupCount, shortTradeDeclarationsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", executionId=").append(executionId());
        builder.append(", crossOrderIndicator=").append(crossOrderIndicator());
        builder.append(", tradeTime=").append(tradeTime());
        builder.append(", publicationTime=").append(publicationTime());
        SessionOptional sessionOptional = sessionOptional();
        if (sessionOptional == null) {
            builder.append(", sessionOptional=").append(sessionOptionalRaw());
        }
        else {
            builder.append(", sessionOptional=").append(sessionOptional.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", settlementPeriodOptional=").append(settlementPeriodOptional());
        builder.append(", settlementFlagOptional=").append(settlementFlagOptional());
        GuaranteeFlagOptional guaranteeFlagOptional = guaranteeFlagOptional();
        if (guaranteeFlagOptional == null) {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptionalRaw());
        }
        else {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptional.name());
        }
        builder.append(", shortTradeDeclarationsGroupsBlockLengthShort=").append(shortTradeDeclarationsGroupsBlockLengthShort());
        builder.append(", shortTradeDeclarationsGroupsNumInGroup=").append(shortTradeDeclarationsGroupsNumInGroup());
        builder.append(", shortTradeDeclarationsGroup=[");
        ShortTradeDeclarationsGroupList entries = shortTradeDeclarationsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
