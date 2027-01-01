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
 * Represents the MassCancelMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * MassCancelMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 20;

    /**
     * Where {@link #clientIdentificationShortcode()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORTCODE_OFFSET = 24;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #emmOptional()} starts, from the message's start.
     */
    public static final int EMM_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #instrumentGroupCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_CODE_OFFSET = 41;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 43;

    /**
     * Where {@link #logicalAccessIdOptional()} starts, from the message's start.
     */
    public static final int LOGICAL_ACCESS_ID_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #oePartitionIdOptional()} starts, from the message's start.
     */
    public static final int OE_PARTITION_ID_OPTIONAL_OFFSET = 48;

    /**
     * Where {@link #contractId()} starts, from the message's start.
     */
    public static final int CONTRACT_ID_OFFSET = 50;

    /**
     * Where {@link #maturity()} starts, from the message's start.
     */
    public static final int MATURITY_OFFSET = 54;

    /**
     * Where {@link #accountTypeOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OPTIONAL_OFFSET = 62;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 63;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView instrumentGroupCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView maturityView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelMessage() {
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
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * clientIdentificationShortcode
     *
     * @return the value
     */
    public int clientIdentificationShortcode() {
        return Codec.getIntLE(buffer, offset + CLIENT_IDENTIFICATION_SHORTCODE_OFFSET);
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
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", clientIdentificationShortcode=").append(clientIdentificationShortcode());
        builder.append(", clientOrderId=").append(clientOrderId());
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
