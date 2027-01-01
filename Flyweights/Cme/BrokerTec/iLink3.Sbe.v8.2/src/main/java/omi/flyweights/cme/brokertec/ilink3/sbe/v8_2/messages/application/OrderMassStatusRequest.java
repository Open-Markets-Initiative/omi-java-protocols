package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums.MassStatusReqType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums.MassStatusTif;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums.OrdStatusReqType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.TextView;

/**
 * Represents the OrderMassStatusRequest message from the iLink3 protocol.
 *
 * <p>
 * The Order Mass Status Request message requests the status for orders matching criteria specified within the request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassStatusRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Status Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #massStatusReqId()} starts, from the message's start.
     */
    public static final int MASS_STATUS_REQ_ID_OFFSET = 8;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 17;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 21;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 41;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 49;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 55;

    /**
     * Where {@link #securityIdOptional()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #massStatusReqType()} starts, from the message's start.
     */
    public static final int MASS_STATUS_REQ_TYPE_OFFSET = 64;

    /**
     * Where {@link #ordStatusReqType()} starts, from the message's start.
     */
    public static final int ORD_STATUS_REQ_TYPE_OFFSET = 65;

    /**
     * Where {@link #massStatusTif()} starts, from the message's start.
     */
    public static final int MASS_STATUS_TIF_OFFSET = 66;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 67;

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassStatusRequest() {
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
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Unique ID of OrderMassStatusRequest as assigned by the customer and present in Execution Report as well
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long massStatusReqId() {
        return Codec.getLongLE(buffer, offset + MASS_STATUS_REQ_ID_OFFSET);
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value as it was sent
     */
    public short manualOrderIndicatorRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Operator ID. Should be unique per Firm ID. Assigned value used to identify specific message originator. Represents last individual or team in charge of the system which modifies the order before submission to the Globex platform, or if not modified from initiator (party role=118), last individual or team in charge of the system, which submit the order to the Globex platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    /**
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
    }

    /**
     * Specifies the Product Group for which working orders should be cancelled. Conditionally required if MassActionScope="Product Group" (Tag1374=10). Will be ignored if present for any other criteria specified in MassActionScope besides Product Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Specifies the Product Group for which working orders should be cancelled. Conditionally required if MassActionScope="Product Group" (Tag1374=10). Will be ignored if present for any other criteria specified in MassActionScope besides Product Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView location() {
        return locationView.wrap(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Conditionally required if MassActionScope="Instrument" (Tag 1374=1). Will be ignored if present for any other criteria specified in MassActionScope besides Instrument
     *
     * @return the value
     */
    public int securityIdOptional() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OPTIONAL_OFFSET);
    }

    /**
     * Specifies the scope of the OrderMassStatusRequest within the context of working orders only. Status will be returned for all orders matching the criteria specified here for Session and Firm
     *
     * @return the value, or null when the protocol declares none for {@link #massStatusReqTypeRaw()}
     */
    public MassStatusReqType massStatusReqType() {
        return MassStatusReqType.get(massStatusReqTypeRaw());
    }

    /**
     * Specifies the scope of the OrderMassStatusRequest within the context of working orders only. Status will be returned for all orders matching the criteria specified here for Session and Firm
     *
     * @return the value as it was sent
     */
    public short massStatusReqTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_STATUS_REQ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * If present — specifies the scope of the OrderMassStatusRequest within the context of MassStatusRequestType (585) and Session and Firm for working orders only. Status will be returned for all orders matching the criteria specified here for Session and Firm combination
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusReqTypeRaw()}
     */
    public OrdStatusReqType ordStatusReqType() {
        return OrdStatusReqType.get(ordStatusReqTypeRaw());
    }

    /**
     * If present — specifies the scope of the OrderMassStatusRequest within the context of MassStatusRequestType (585) and Session and Firm for working orders only. Status will be returned for all orders matching the criteria specified here for Session and Firm combination
     *
     * @return the value as it was sent
     */
    public short ordStatusReqTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_STATUS_REQ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Specifies the scope of the OrderMassStatusRequest within the context of MassStatusRequestType (585) if present. Absence of this field is interpreted as Day &amp; GTC &amp; GTD. FAK is excluded since scope is limited to working orders only
     *
     * @return the value, or null when the protocol declares none for {@link #massStatusTifRaw()}
     */
    public MassStatusTif massStatusTif() {
        return MassStatusTif.get(massStatusTifRaw());
    }

    /**
     * Specifies the scope of the OrderMassStatusRequest within the context of MassStatusRequestType (585) if present. Absence of this field is interpreted as Day &amp; GTC &amp; GTD. FAK is excluded since scope is limited to working orders only
     *
     * @return the value as it was sent
     */
    public short massStatusTifRaw() {
        return (short) (buffer.getByte(offset + MASS_STATUS_TIF_OFFSET) & 0xFF);
    }

    /**
     * Specifies the market segment (physical match engine partition) for which working orders should be cancelled. Conditionally Required if MassActionScope="Market Segment" (Tag 1374=9). Will be ignored if present for any other criteria specified in MassActionScope besides Market Segment
     *
     * @return the value
     */
    public short marketSegmentId() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", massStatusReqId=").append(Long.toUnsignedString(massStatusReqId()));
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", seqNum=").append(seqNum());
        builder.append(", senderId=").append(senderId());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", location=").append(location());
        builder.append(", securityIdOptional=").append(securityIdOptional());
        MassStatusReqType massStatusReqType = massStatusReqType();
        if (massStatusReqType == null) {
            builder.append(", massStatusReqType=").append(massStatusReqTypeRaw());
        }
        else {
            builder.append(", massStatusReqType=").append(massStatusReqType.name());
        }
        OrdStatusReqType ordStatusReqType = ordStatusReqType();
        if (ordStatusReqType == null) {
            builder.append(", ordStatusReqType=").append(ordStatusReqTypeRaw());
        }
        else {
            builder.append(", ordStatusReqType=").append(ordStatusReqType.name());
        }
        MassStatusTif massStatusTif = massStatusTif();
        if (massStatusTif == null) {
            builder.append(", massStatusTif=").append(massStatusTifRaw());
        }
        else {
            builder.append(", massStatusTif=").append(massStatusTif.name());
        }
        builder.append(", marketSegmentId=").append(marketSegmentId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
