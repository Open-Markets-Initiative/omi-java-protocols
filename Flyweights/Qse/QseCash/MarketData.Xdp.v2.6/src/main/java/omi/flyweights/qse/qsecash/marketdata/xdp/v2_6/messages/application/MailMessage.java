package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.PriorityIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TypeOfMessage;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.TextView;

/**
 * Represents the MailMessage message from the MarketData protocol.
 *
 * <p>
 * A Mail message carries a free text notice broadcast to market participants.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MailMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mail Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 964;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 8;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 12;

    /**
     * Where {@link #eMailMsgNumber()} starts, from the message's start.
     */
    public static final int E_MAIL_MSG_NUMBER_OFFSET = 14;

    /**
     * Where {@link #numberOfMessage()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MESSAGE_OFFSET = 16;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 18;

    /**
     * Where {@link #instrumentGroupCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_CODE_OFFSET = 20;

    /**
     * Where {@link #priorityIndicator()} starts, from the message's start.
     */
    public static final int PRIORITY_INDICATOR_OFFSET = 24;

    /**
     * Where {@link #typeOfMessage()} starts, from the message's start.
     */
    public static final int TYPE_OF_MESSAGE_OFFSET = 25;

    /**
     * Where {@link #addressType()} starts, from the message's start.
     */
    public static final int ADDRESS_TYPE_OFFSET = 26;

    /**
     * Where {@link #title()} starts, from the message's start.
     */
    public static final int TITLE_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 108;

    private final TextView instrumentGroupCodeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView addressTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView titleView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(854, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MailMessage() {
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
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Helps in rebuilding a mail message that was sent in several messages
     *
     * @return the value
     */
    public int eMailMsgNumber() {
        return Codec.getShortBE(buffer, offset + E_MAIL_MSG_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Helps in rebuilding a mail message that was sent in several transmission (between 1 to 20)
     *
     * @return the value
     */
    public int numberOfMessage() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_MESSAGE_OFFSET) & 0xFFFF;
    }

    /**
     * Current sequence number message
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getShortBE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument Group / Class Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentGroupCode() {
        return instrumentGroupCodeView.wrap(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * Instrument Group / Class Identification
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentGroupCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * Urgency of the mail, valid values: ‘O’ - Urgent message
     *
     * @return the value, or null when the protocol declares none for {@link #priorityIndicatorRaw()}
     */
    public PriorityIndicator priorityIndicator() {
        return PriorityIndicator.get(priorityIndicatorRaw());
    }

    /**
     * Urgency of the mail, valid values: ‘O’ - Urgent message
     *
     * @return the value as it was sent
     */
    public char priorityIndicatorRaw() {
        return (char) (buffer.getByte(offset + PRIORITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * General contents of the message
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfMessageRaw()}
     */
    public TypeOfMessage typeOfMessage() {
        return TypeOfMessage.get(typeOfMessageRaw());
    }

    /**
     * General contents of the message
     *
     * @return the value as it was sent
     */
    public char typeOfMessageRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_MESSAGE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the users to whom the message is addressed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView addressType() {
        return addressTypeView.wrap(buffer, offset + ADDRESS_TYPE_OFFSET);
    }

    /**
     * Indicates the users to whom the message is addressed
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long addressTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ADDRESS_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Title of the mail
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView title() {
        return titleView.wrap(buffer, offset + TITLE_OFFSET);
    }

    /**
     * Text, line break (@), page break (#)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", eMailMsgNumber=").append(eMailMsgNumber());
        builder.append(", numberOfMessage=").append(numberOfMessage());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", instrumentGroupCode=").append(instrumentGroupCode());
        PriorityIndicator priorityIndicator = priorityIndicator();
        if (priorityIndicator == null) {
            builder.append(", priorityIndicator=").append(priorityIndicatorRaw());
        }
        else {
            builder.append(", priorityIndicator=").append(priorityIndicator.name());
        }
        TypeOfMessage typeOfMessage = typeOfMessage();
        if (typeOfMessage == null) {
            builder.append(", typeOfMessage=").append(typeOfMessageRaw());
        }
        else {
            builder.append(", typeOfMessage=").append(typeOfMessage.name());
        }
        builder.append(", addressType=").append(addressType());
        builder.append(", title=").append(title());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
