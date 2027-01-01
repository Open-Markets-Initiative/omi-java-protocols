package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.BrokenDatesRequestGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.BrokenDatesRequestGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.RequestLegsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.RequestLegsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the SecurityDefinitionRequest message from the iLink3 protocol.
 *
 * <p>
 * The Security Definition Request message creates a User Defined Spread (UDS) instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 78;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 8;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 17;

    /**
     * Where {@link #senderIdOptional()} starts, from the message's start.
     */
    public static final int SENDER_ID_OPTIONAL_OFFSET = 21;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 41;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 49;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 57;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 62;

    /**
     * Where {@link #endDate()} starts, from the message's start.
     */
    public static final int END_DATE_OFFSET = 64;

    /**
     * Where {@link #maxNoOfSubstitutions()} starts, from the message's start.
     */
    public static final int MAX_NO_OF_SUBSTITUTIONS_OFFSET = 66;

    /**
     * Where {@link #sourceRepoId()} starts, from the message's start.
     */
    public static final int SOURCE_REPO_ID_OFFSET = 67;

    /**
     * Where {@link #brokenDateTermType()} starts, from the message's start.
     */
    public static final int BROKEN_DATE_TERM_TYPE_OFFSET = 71;

    /**
     * Where {@link #requestLegsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int REQUEST_LEGS_GROUPS_BLOCK_LENGTH_OFFSET = 72;

    /**
     * Where {@link #requestLegsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int REQUEST_LEGS_GROUPS_NUM_IN_GROUP_OFFSET = 74;

    /**
     * Where {@link #requestLegsGroup()} starts, from the message's start.
     */
    public static final int REQUEST_LEGS_GROUP_OFFSET = 75;

    private final TextView senderIdOptionalView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securitySubTypeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final RequestLegsGroupList requestLegsGroupList = new RequestLegsGroupList();

    private final BrokenDatesRequestGroupList brokenDatesRequestGroupList = new BrokenDatesRequestGroupList();

    private int requestLegsGroupStart;

    private int requestLegsGroupCount;

    private int requestLegsGroupStride;

    private int requestLegsGroupEnd;

    private int brokenDatesRequestGroupStart;

    private int brokenDatesRequestGroupCount;

    private int brokenDatesRequestGroupStride;

    private int brokenDatesRequestGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionRequest() {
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

        at = REQUEST_LEGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = requestLegsGroupsNumInGroup();
        stride = requestLegsGroupsBlockLength();
        if (stride < RequestLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Request states its Request Legs Group entries are " + stride + " bytes, fewer than the " + RequestLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        requestLegsGroupStart = (int) at;
        requestLegsGroupCount = (int) count;
        requestLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        requestLegsGroupEnd = (int) at;

        at = requestLegsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = brokenDatesRequestGroupsNumInGroup();
        stride = brokenDatesRequestGroupsBlockLength();
        if (stride < BrokenDatesRequestGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Request states its Broken Dates Request Group entries are " + stride + " bytes, fewer than the " + BrokenDatesRequestGroupEntry.BYTE_LENGTH + " this library reads");
        }
        brokenDatesRequestGroupStart = (int) at;
        brokenDatesRequestGroupCount = (int) count;
        brokenDatesRequestGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        brokenDatesRequestGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Unique identifier for a security definition request. It is incumbent on the market participant to maintain uniqueness
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityReqId() {
        return Codec.getLongLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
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
    public TextView senderIdOptional() {
        return senderIdOptionalView.wrap(buffer, offset + SENDER_ID_OPTIONAL_OFFSET);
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
     * Identifies specific type of UDS; valid values are COMBO, COVERED and REPO
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySubType() {
        return securitySubTypeView.wrap(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
    }

    /**
     * Identifies specific type of UDS; valid values are COMBO, COVERED and REPO
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySubTypeRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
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
     * Start date of a financing deal, i.e. the date the buyer pays the seller cash and takes control of the collateral
     *
     * @return the value
     */
    public int startDate() {
        return Codec.getShortLE(buffer, offset + START_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * End date of a financing deal, i.e. the date the seller reimburses the buyer and takes back control of the collateral
     *
     * @return the value
     */
    public int endDate() {
        return Codec.getShortLE(buffer, offset + END_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Max number of substitutions allowed. The value of 0 indicates that substitutions are not allowed.
     *
     * @return the value
     */
    public short maxNoOfSubstitutions() {
        return (short) (buffer.getByte(offset + MAX_NO_OF_SUBSTITUTIONS_OFFSET) & 0xFF);
    }

    /**
     * Represents the source repo instrument on which the new tailor made repo should be modeled on
     *
     * @return the value
     */
    public int sourceRepoId() {
        return Codec.getIntLE(buffer, offset + SOURCE_REPO_ID_OFFSET);
    }

    /**
     * Defines how user defined tailor made repo contract is to be broken down into different broken dates
     *
     * @return the value
     */
    public short brokenDateTermType() {
        return (short) (buffer.getByte(offset + BROKEN_DATE_TERM_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int requestLegsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + REQUEST_LEGS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short requestLegsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + REQUEST_LEGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int brokenDatesRequestGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfBrokenDatesRequestGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfBrokenDatesRequestGroupsBlockLength() {
        return requestLegsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short brokenDatesRequestGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfBrokenDatesRequestGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfBrokenDatesRequestGroupsNumInGroup() {
        return requestLegsGroupEnd + 2;
    }

    /**
     * Up to 26 legs (i.e., repeating groups) supported for UDS for options. Up to 40 legs (i.e., repeating groups) supported for UDS for futures. Will be set to 0 for REPO
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #requestLegsGroupsNumInGroup()} counts
     */
    public RequestLegsGroupList requestLegsGroup() {
        return requestLegsGroupList.wrap(buffer, offset + requestLegsGroupStart, requestLegsGroupCount, requestLegsGroupStride);
    }

    /**
     * Used to indicate the number of custom bespoke broken dates for user defined tailor made repo
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #brokenDatesRequestGroupsNumInGroup()} counts
     */
    public BrokenDatesRequestGroupList brokenDatesRequestGroup() {
        return brokenDatesRequestGroupList.wrap(buffer, offset + brokenDatesRequestGroupStart, brokenDatesRequestGroupCount, brokenDatesRequestGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", securityReqId=").append(Long.toUnsignedString(securityReqId()));
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", seqNum=").append(seqNum());
        builder.append(", senderIdOptional=").append(senderIdOptional());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", securitySubType=").append(securitySubType());
        builder.append(", location=").append(location());
        builder.append(", startDate=").append(startDate());
        builder.append(", endDate=").append(endDate());
        builder.append(", maxNoOfSubstitutions=").append(maxNoOfSubstitutions());
        builder.append(", sourceRepoId=").append(sourceRepoId());
        builder.append(", brokenDateTermType=").append(brokenDateTermType());
        builder.append(", requestLegsGroupsBlockLength=").append(requestLegsGroupsBlockLength());
        builder.append(", requestLegsGroupsNumInGroup=").append(requestLegsGroupsNumInGroup());
        builder.append(", brokenDatesRequestGroupsBlockLength=").append(brokenDatesRequestGroupsBlockLength());
        builder.append(", brokenDatesRequestGroupsNumInGroup=").append(brokenDatesRequestGroupsNumInGroup());
        builder.append(", requestLegsGroup=[");
        RequestLegsGroupList entries = requestLegsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", brokenDatesRequestGroup=[");
        BrokenDatesRequestGroupList entries1 = brokenDatesRequestGroup();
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
