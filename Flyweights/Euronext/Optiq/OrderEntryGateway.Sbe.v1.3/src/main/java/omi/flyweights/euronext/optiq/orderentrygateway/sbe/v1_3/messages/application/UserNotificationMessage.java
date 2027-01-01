package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.UserStatus;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.TextView;

/**
 * Represents the UserNotificationMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * UserNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #executionWithinFirmShortCodeOptional()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #clientIdentificationShortcode()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORTCODE_OFFSET = 16;

    /**
     * Where {@link #familyId()} starts, from the message's start.
     */
    public static final int FAMILY_ID_OFFSET = 20;

    /**
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #userStatus()} starts, from the message's start.
     */
    public static final int USER_STATUS_OFFSET = 32;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView familyIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserNotificationMessage() {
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
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCodeOptional() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OPTIONAL_OFFSET);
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
     * familyID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView familyId() {
        return familyIdView.wrap(buffer, offset + FAMILY_ID_OFFSET);
    }

    /**
     * familyID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long familyIdRaw() {
        return Codec.getLongBE(buffer, offset + FAMILY_ID_OFFSET);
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
     * userStatus
     *
     * @return the value, or null when the protocol declares none for {@link #userStatusRaw()}
     */
    public UserStatus userStatus() {
        return UserStatus.get(userStatusRaw());
    }

    /**
     * userStatus
     *
     * @return the value as it was sent
     */
    public short userStatusRaw() {
        return (short) (buffer.getByte(offset + USER_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", executionWithinFirmShortCodeOptional=").append(executionWithinFirmShortCodeOptional());
        builder.append(", clientIdentificationShortcode=").append(clientIdentificationShortcode());
        builder.append(", familyId=").append(familyId());
        builder.append(", symbolIndexOptional=").append(symbolIndexOptional());
        UserStatus userStatus = userStatus();
        if (userStatus == null) {
            builder.append(", userStatus=").append(userStatusRaw());
        }
        else {
            builder.append(", userStatus=").append(userStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
