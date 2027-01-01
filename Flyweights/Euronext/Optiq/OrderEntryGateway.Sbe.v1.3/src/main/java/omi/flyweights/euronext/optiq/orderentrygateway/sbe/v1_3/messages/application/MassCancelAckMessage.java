package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.AccountTypeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.EmmOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.OptionType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.SideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.TextView;

/**
 * Represents the MassCancelAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * MassCancelAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTimeOptional()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #oegInFromMember()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_MEMBER_OFFSET = 20;

    /**
     * Where {@link #oegOutTimeToMe()} starts, from the message's start.
     */
    public static final int OEG_OUT_TIME_TO_ME_OFFSET = 28;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 36;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 44;

    /**
     * Where {@link #oegInFromMe()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OFFSET = 52;

    /**
     * Where {@link #oegOutToMember()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OFFSET = 60;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 68;

    /**
     * Where {@link #totalAffectedOrders()} starts, from the message's start.
     */
    public static final int TOTAL_AFFECTED_ORDERS_OFFSET = 76;

    /**
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 80;

    /**
     * Where {@link #emmOptional()} starts, from the message's start.
     */
    public static final int EMM_OPTIONAL_OFFSET = 84;

    /**
     * Where {@link #instrumentGroupCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_CODE_OFFSET = 85;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 87;

    /**
     * Where {@link #logicalAccessIdOptional()} starts, from the message's start.
     */
    public static final int LOGICAL_ACCESS_ID_OPTIONAL_OFFSET = 88;

    /**
     * Where {@link #oePartitionIdOptional()} starts, from the message's start.
     */
    public static final int OE_PARTITION_ID_OPTIONAL_OFFSET = 92;

    /**
     * Where {@link #contractId()} starts, from the message's start.
     */
    public static final int CONTRACT_ID_OFFSET = 94;

    /**
     * Where {@link #maturity()} starts, from the message's start.
     */
    public static final int MATURITY_OFFSET = 98;

    /**
     * Where {@link #accountTypeOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OPTIONAL_OFFSET = 106;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 107;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView instrumentGroupCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView maturityView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelAckMessage() {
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
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeOptional() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMember() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TIME_TO_ME_OFFSET);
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
     * oEGINFromME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMe() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutToMember() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OFFSET);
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
     * totalAffectedOrders
     *
     * @return the value
     */
    public int totalAffectedOrders() {
        return Codec.getIntLE(buffer, offset + TOTAL_AFFECTED_ORDERS_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndexOptional() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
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
     * instrumentGroupCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentGroupCode() {
        return instrumentGroupCodeView.wrap(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * instrumentGroupCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentGroupCodeRaw() {
        return (Codec.getShortBE(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * logicalAccessID
     *
     * @return the value
     */
    public long logicalAccessIdOptional() {
        return Codec.getIntLE(buffer, offset + LOGICAL_ACCESS_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * oEPartitionID
     *
     * @return the value
     */
    public int oePartitionIdOptional() {
        return Codec.getShortLE(buffer, offset + OE_PARTITION_ID_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * contractID
     *
     * @return the value
     */
    public long contractId() {
        return Codec.getIntLE(buffer, offset + CONTRACT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * maturity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturity() {
        return maturityView.wrap(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * maturity
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityRaw() {
        return Codec.getLongBE(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeOptionalRaw()}
     */
    public AccountTypeOptional accountTypeOptional() {
        return AccountTypeOptional.get(accountTypeOptionalRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * optionType
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * optionType
     *
     * @return the value as it was sent
     */
    public short optionTypeRaw() {
        return (short) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTimeOptional=").append(sendingTimeOptional());
        builder.append(", oegInFromMember=").append(oegInFromMember());
        builder.append(", oegOutTimeToMe=").append(oegOutTimeToMe());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", oegInFromMe=").append(oegInFromMe());
        builder.append(", oegOutToMember=").append(oegOutToMember());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", totalAffectedOrders=").append(totalAffectedOrders());
        builder.append(", symbolIndexOptional=").append(symbolIndexOptional());
        EmmOptional emmOptional = emmOptional();
        if (emmOptional == null) {
            builder.append(", emmOptional=").append(emmOptionalRaw());
        }
        else {
            builder.append(", emmOptional=").append(emmOptional.name());
        }
        builder.append(", instrumentGroupCode=").append(instrumentGroupCode());
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", logicalAccessIdOptional=").append(logicalAccessIdOptional());
        builder.append(", oePartitionIdOptional=").append(oePartitionIdOptional());
        builder.append(", contractId=").append(contractId());
        builder.append(", maturity=").append(maturity());
        AccountTypeOptional accountTypeOptional = accountTypeOptional();
        if (accountTypeOptional == null) {
            builder.append(", accountTypeOptional=").append(accountTypeOptionalRaw());
        }
        else {
            builder.append(", accountTypeOptional=").append(accountTypeOptional.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
