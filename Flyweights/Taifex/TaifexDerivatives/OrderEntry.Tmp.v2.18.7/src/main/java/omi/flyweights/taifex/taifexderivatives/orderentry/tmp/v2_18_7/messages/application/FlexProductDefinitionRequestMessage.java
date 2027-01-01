package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.ApplicationType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.CallPutCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.ExpiryType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.MsgTypeExt;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.SecurityRequestType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.Type;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.TextView;

/**
 * Represents the FlexProductDefinitionRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * FLEX Product Definition request message, which the futures commission merchant submits through the order and execution report line and Taifex answers with RX20.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FlexProductDefinitionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Flex Product Definition Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #msgTypeExt()} starts, from the message's start.
     */
    public static final int MSG_TYPE_EXT_OFFSET = 0;

    /**
     * Where {@link #preserve()} starts, from the message's start.
     */
    public static final int PRESERVE_OFFSET = 1;

    /**
     * Where {@link #msgTimeNs()} starts, from the message's start.
     */
    public static final int MSG_TIME_NS_OFFSET = 2;

    /**
     * Where {@link #securityRequestType()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_TYPE_OFFSET = 6;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 7;

    /**
     * Where {@link #type()} starts, from the message's start.
     */
    public static final int TYPE_OFFSET = 11;

    /**
     * Where {@link #fcmId()} starts, from the message's start.
     */
    public static final int FCM_ID_OFFSET = 12;

    /**
     * Where {@link #investorAcno()} starts, from the message's start.
     */
    public static final int INVESTOR_ACNO_OFFSET = 14;

    /**
     * Where {@link #applicationType()} starts, from the message's start.
     */
    public static final int APPLICATION_TYPE_OFFSET = 18;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 19;

    /**
     * Where {@link #expiryType()} starts, from the message's start.
     */
    public static final int EXPIRY_TYPE_OFFSET = 22;

    /**
     * Where {@link #contractDate()} starts, from the message's start.
     */
    public static final int CONTRACT_DATE_OFFSET = 23;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 31;

    /**
     * Where {@link #callPutCode()} starts, from the message's start.
     */
    public static final int CALL_PUT_CODE_OFFSET = 35;

    private final TextView rootSymbolView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FlexProductDefinitionRequestMessage() {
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
     * Expanded MessageType, by which additional subcategories of a MessageType assign different functionalities based on each specific definition.
     *
     * @return the value, or null when the protocol declares none for {@link #msgTypeExtRaw()}
     */
    public MsgTypeExt msgTypeExt() {
        return MsgTypeExt.get(msgTypeExtRaw());
    }

    /**
     * Expanded MessageType, by which additional subcategories of a MessageType assign different functionalities based on each specific definition.
     *
     * @return the value as it was sent
     */
    public short msgTypeExtRaw() {
        return (short) (buffer.getByte(offset + MSG_TYPE_EXT_OFFSET) & 0xFF);
    }

    /**
     * Preserve, whose default is 0.
     *
     * @return the value
     */
    public short preserve() {
        return (short) (buffer.getByte(offset + PRESERVE_OFFSET) & 0xFF);
    }

    /**
     * Nanosecond-level timing details for the msg_time field in the hdr, of which currently only data at the microsecond level is available.
     *
     * @return the value
     */
    public long msgTimeNs() {
        return Codec.getIntBE(buffer, offset + MSG_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of Security Definition Request.
     *
     * @return the value, or null when the protocol declares none for {@link #securityRequestTypeRaw()}
     */
    public SecurityRequestType securityRequestType() {
        return SecurityRequestType.get(securityRequestTypeRaw());
    }

    /**
     * Type of Security Definition Request.
     *
     * @return the value as it was sent
     */
    public char securityRequestTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Unique ID of a Security Definition Request.
     *
     * @return the value
     */
    public long securityReqId() {
        return Codec.getIntBE(buffer, offset + SECURITY_REQ_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of the product the definition is requested for.
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * Type of the product the definition is requested for.
     *
     * @return the value as it was sent
     */
    public char typeRaw() {
        return (char) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
    }

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the value
     */
    public int fcmId() {
        return Codec.getShortBE(buffer, offset + FCM_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Investor account No.
     *
     * @return the value
     */
    public long investorAcno() {
        return Codec.getIntBE(buffer, offset + INVESTOR_ACNO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Application type, naming who applies for the product definition.
     *
     * @return the value, or null when the protocol declares none for {@link #applicationTypeRaw()}
     */
    public ApplicationType applicationType() {
        return ApplicationType.get(applicationTypeRaw());
    }

    /**
     * Application type, naming who applies for the product definition.
     *
     * @return the value as it was sent
     */
    public char applicationTypeRaw() {
        return (char) (buffer.getByte(offset + APPLICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Product ID, referring to XP09.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Product ID, referring to XP09.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootSymbolRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Expiry type.
     *
     * @return the value, or null when the protocol declares none for {@link #expiryTypeRaw()}
     */
    public ExpiryType expiryType() {
        return ExpiryType.get(expiryTypeRaw());
    }

    /**
     * Expiry type.
     *
     * @return the value as it was sent
     */
    public char expiryTypeRaw() {
        return (char) (buffer.getByte(offset + EXPIRY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Contract date, in the form yyyymmdd.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long contractDate() {
        return Codec.getClock(buffer, offset + CONTRACT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Strike price, which for options refers to the decimal places of the same root symbol in XP09 and for futures is filled with 0.
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Call/put option code, left blank for futures.
     *
     * @return the value, or null when the protocol declares none for {@link #callPutCodeRaw()}
     */
    public CallPutCode callPutCode() {
        return CallPutCode.get(callPutCodeRaw());
    }

    /**
     * Call/put option code, left blank for futures.
     *
     * @return the value as it was sent
     */
    public char callPutCodeRaw() {
        return (char) (buffer.getByte(offset + CALL_PUT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MsgTypeExt msgTypeExt = msgTypeExt();
        if (msgTypeExt == null) {
            builder.append("msgTypeExt=").append(msgTypeExtRaw());
        }
        else {
            builder.append("msgTypeExt=").append(msgTypeExt.name());
        }
        builder.append(", preserve=").append(preserve());
        builder.append(", msgTimeNs=").append(msgTimeNs());
        SecurityRequestType securityRequestType = securityRequestType();
        if (securityRequestType == null) {
            builder.append(", securityRequestType=").append(securityRequestTypeRaw());
        }
        else {
            builder.append(", securityRequestType=").append(securityRequestType.name());
        }
        builder.append(", securityReqId=").append(securityReqId());
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        builder.append(", fcmId=").append(fcmId());
        builder.append(", investorAcno=").append(investorAcno());
        ApplicationType applicationType = applicationType();
        if (applicationType == null) {
            builder.append(", applicationType=").append(applicationTypeRaw());
        }
        else {
            builder.append(", applicationType=").append(applicationType.name());
        }
        builder.append(", rootSymbol=").append(rootSymbol());
        ExpiryType expiryType = expiryType();
        if (expiryType == null) {
            builder.append(", expiryType=").append(expiryTypeRaw());
        }
        else {
            builder.append(", expiryType=").append(expiryType.name());
        }
        builder.append(", contractDate=");
        Codec.appendText(builder, buffer, offset + CONTRACT_DATE_OFFSET, 8);
        builder.append(", strikePrice=").append(strikePrice());
        CallPutCode callPutCode = callPutCode();
        if (callPutCode == null) {
            builder.append(", callPutCode=").append(callPutCodeRaw());
        }
        else {
            builder.append(", callPutCode=").append(callPutCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
