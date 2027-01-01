package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.CorporateActionStatus;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.CorporateActionType;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.TextView;

/**
 * Represents the CorporateActionEntryMessage message from the Mdf protocol.
 *
 * <p>
 * Displays the entries of assigned Corporate Action Codes to Order Books.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CorporateActionEntryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Corporate Action Entry Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #corporateActionId()} starts, from the message's start.
     */
    public static final int CORPORATE_ACTION_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 8;

    /**
     * Where {@link #corporateActionCode()} starts, from the message's start.
     */
    public static final int CORPORATE_ACTION_CODE_OFFSET = 12;

    /**
     * Where {@link #corporateActionType()} starts, from the message's start.
     */
    public static final int CORPORATE_ACTION_TYPE_OFFSET = 16;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 17;

    /**
     * Where {@link #endDate()} starts, from the message's start.
     */
    public static final int END_DATE_OFFSET = 21;

    /**
     * Where {@link #recordDate()} starts, from the message's start.
     */
    public static final int RECORD_DATE_OFFSET = 25;

    /**
     * Where {@link #corporateActionStatus()} starts, from the message's start.
     */
    public static final int CORPORATE_ACTION_STATUS_OFFSET = 29;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 30;

    private final TextView corporateActionCodeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CorporateActionEntryMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of a Corporate Action. (Currently set to 0)
     *
     * @return the value
     */
    public long corporateActionId() {
        return Codec.getIntBE(buffer, offset + CORPORATE_ACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The name of the CA Code (Appendix 1).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView corporateActionCode() {
        return corporateActionCodeView.wrap(buffer, offset + CORPORATE_ACTION_CODE_OFFSET);
    }

    /**
     * The name of the CA Code (Appendix 1).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long corporateActionCodeRaw() {
        return (Codec.getIntBE(buffer, offset + CORPORATE_ACTION_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The type of the CA Code.
     *
     * @return the value, or null when the protocol declares none for {@link #corporateActionTypeRaw()}
     */
    public CorporateActionType corporateActionType() {
        return CorporateActionType.get(corporateActionTypeRaw());
    }

    /**
     * The type of the CA Code.
     *
     * @return the value as it was sent
     */
    public char corporateActionTypeRaw() {
        return (char) (buffer.getByte(offset + CORPORATE_ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The first date the CA is active. (Currently set to 0)
     *
     * @return the value
     */
    public long startDate() {
        return Codec.getIntBE(buffer, offset + START_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The last date the CA is active. (Currently set to 0)
     *
     * @return the value
     */
    public long endDate() {
        return Codec.getIntBE(buffer, offset + END_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The record date for the CA. Informational field only. (Currently set to 0)
     *
     * @return the value
     */
    public long recordDate() {
        return Codec.getIntBE(buffer, offset + RECORD_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Corporate action status
     *
     * @return the value, or null when the protocol declares none for {@link #corporateActionStatusRaw()}
     */
    public CorporateActionStatus corporateActionStatus() {
        return CorporateActionStatus.get(corporateActionStatusRaw());
    }

    /**
     * Corporate action status
     *
     * @return the value as it was sent
     */
    public short corporateActionStatusRaw() {
        return (short) (buffer.getByte(offset + CORPORATE_ACTION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Currently set to 0. This field will be used in future releases
     *
     * @return the value
     */
    public short action() {
        return (short) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", corporateActionId=").append(corporateActionId());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", corporateActionCode=").append(corporateActionCode());
        CorporateActionType corporateActionType = corporateActionType();
        if (corporateActionType == null) {
            builder.append(", corporateActionType=").append(corporateActionTypeRaw());
        }
        else {
            builder.append(", corporateActionType=").append(corporateActionType.name());
        }
        builder.append(", startDate=").append(startDate());
        builder.append(", endDate=").append(endDate());
        builder.append(", recordDate=").append(recordDate());
        CorporateActionStatus corporateActionStatus = corporateActionStatus();
        if (corporateActionStatus == null) {
            builder.append(", corporateActionStatus=").append(corporateActionStatusRaw());
        }
        else {
            builder.append(", corporateActionStatus=").append(corporateActionStatus.name());
        }
        builder.append(", action=").append(action());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
