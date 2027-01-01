package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.AutoQuoteRequest;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExpirationCycle;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SecurityResponseType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.BrokenDatesResponseGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.BrokenDatesResponseGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.ResponseLegsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.ResponseLegsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the SecurityDefinitionResponse message from the iLink3 protocol.
 *
 * <p>
 * This message is sent in response to an attempt to create a new security definition.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Response";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 436;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 12;

    /**
     * Where {@link #financialInstrumentFullName()} starts, from the message's start.
     */
    public static final int FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET = 268;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 303;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 323;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 343;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 351;

    /**
     * Where {@link #securityResponseId()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_ID_OFFSET = 359;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 367;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 375;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 381;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 387;

    /**
     * Where {@link #securityIdOptional()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 392;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 396;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 399;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 401;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 402;

    /**
     * Where {@link #week()} starts, from the message's start.
     */
    public static final int WEEK_OFFSET = 403;

    /**
     * Where {@link #delayDuration()} starts, from the message's start.
     */
    public static final int DELAY_DURATION_OFFSET = 404;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 406;

    /**
     * Where {@link #endDate()} starts, from the message's start.
     */
    public static final int END_DATE_OFFSET = 408;

    /**
     * Where {@link #maxNoOfSubstitutions()} starts, from the message's start.
     */
    public static final int MAX_NO_OF_SUBSTITUTIONS_OFFSET = 410;

    /**
     * Where {@link #sourceRepoId()} starts, from the message's start.
     */
    public static final int SOURCE_REPO_ID_OFFSET = 411;

    /**
     * Where {@link #terminationType()} starts, from the message's start.
     */
    public static final int TERMINATION_TYPE_OFFSET = 415;

    /**
     * Where {@link #securityResponseType()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_TYPE_OFFSET = 423;

    /**
     * Where {@link #expirationCycle()} starts, from the message's start.
     */
    public static final int EXPIRATION_CYCLE_OFFSET = 424;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 425;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 426;

    /**
     * Where {@link #autoQuoteRequest()} starts, from the message's start.
     */
    public static final int AUTO_QUOTE_REQUEST_OFFSET = 427;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 428;

    /**
     * Where {@link #brokenDateTermType()} starts, from the message's start.
     */
    public static final int BROKEN_DATE_TERM_TYPE_OFFSET = 429;

    /**
     * Where {@link #responseLegsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int RESPONSE_LEGS_GROUPS_BLOCK_LENGTH_OFFSET = 430;

    /**
     * Where {@link #responseLegsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int RESPONSE_LEGS_GROUPS_NUM_IN_GROUP_OFFSET = 432;

    /**
     * Where {@link #responseLegsGroup()} starts, from the message's start.
     */
    public static final int RESPONSE_LEGS_GROUP_OFFSET = 433;

    private final TextView textView = new TextView(256, (byte) '\u0000', false, true);

    private final TextView financialInstrumentFullNameView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView terminationTypeView = new TextView(8, (byte) '\u0000', false, true);

    private final ResponseLegsGroupList responseLegsGroupList = new ResponseLegsGroupList();

    private final BrokenDatesResponseGroupList brokenDatesResponseGroupList = new BrokenDatesResponseGroupList();

    private int responseLegsGroupStart;

    private int responseLegsGroupCount;

    private int responseLegsGroupStride;

    private int responseLegsGroupEnd;

    private int brokenDatesResponseGroupStart;

    private int brokenDatesResponseGroupCount;

    private int brokenDatesResponseGroupStride;

    private int brokenDatesResponseGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionResponse() {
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

        at = RESPONSE_LEGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = responseLegsGroupsNumInGroup();
        stride = responseLegsGroupsBlockLength();
        if (stride < ResponseLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Response states its Response Legs Group entries are " + stride + " bytes, fewer than the " + ResponseLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        responseLegsGroupStart = (int) at;
        responseLegsGroupCount = (int) count;
        responseLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        responseLegsGroupEnd = (int) at;

        at = responseLegsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = brokenDatesResponseGroupsNumInGroup();
        stride = brokenDatesResponseGroupsBlockLength();
        if (stride < BrokenDatesResponseGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Response states its Broken Dates Response Group entries are " + stride + " bytes, fewer than the " + BrokenDatesResponseGroupEntry.BYTE_LENGTH + " this library reads");
        }
        brokenDatesResponseGroupStart = (int) at;
        brokenDatesResponseGroupCount = (int) count;
        brokenDatesResponseGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        brokenDatesResponseGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Reject reason details. Will be used only for descriptive rejects
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * Long name of the instrument for TM Repo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView financialInstrumentFullName() {
        return financialInstrumentFullNameView.wrap(buffer, offset + FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET);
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
     * Instrument Short Name for TM Repo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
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
     * Unique ID of a SecurityDefinition message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityResponseId() {
        return Codec.getLongLE(buffer, offset + SECURITY_RESPONSE_ID_OFFSET);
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
     * Indicates type of security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Indicates type of security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_TYPE_OFFSET);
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
     * Identifies the currency for the price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Identifies the currency for the price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * YYYY
     *
     * @return the value
     */
    public int year() {
        return Codec.getShortLE(buffer, offset + YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * MM
     *
     * @return the value
     */
    public short month() {
        return (short) (buffer.getByte(offset + MONTH_OFFSET) & 0xFF);
    }

    /**
     * DD
     *
     * @return the value
     */
    public short day() {
        return (short) (buffer.getByte(offset + DAY_OFFSET) & 0xFF);
    }

    /**
     * WW
     *
     * @return the value
     */
    public short week() {
        return (short) (buffer.getByte(offset + WEEK_OFFSET) & 0xFF);
    }

    /**
     * Not being currently used
     *
     * @return the value
     */
    public int delayDuration() {
        return Codec.getShortLE(buffer, offset + DELAY_DURATION_OFFSET) & 0xFFFF;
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
     * Represents the term code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView terminationType() {
        return terminationTypeView.wrap(buffer, offset + TERMINATION_TYPE_OFFSET);
    }

    /**
     * Represents the term code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long terminationTypeRaw() {
        return Codec.getLongBE(buffer, offset + TERMINATION_TYPE_OFFSET);
    }

    /**
     * Type of security definition message response.
     *
     * @return the value, or null when the protocol declares none for {@link #securityResponseTypeRaw()}
     */
    public SecurityResponseType securityResponseType() {
        return SecurityResponseType.get(securityResponseTypeRaw());
    }

    /**
     * Type of security definition message response.
     *
     * @return the value as it was sent
     */
    public short securityResponseTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * For tag 827-ExpirationCycle=2, instrument expires as indicated in market data Security Definition (tag 35-MsgType=d) repeating block: Tag 865-EventType=7 (Last Eligible Trade Date) Tag 1145-EventTime
     *
     * @return the value, or null when the protocol declares none for {@link #expirationCycleRaw()}
     */
    public ExpirationCycle expirationCycle() {
        return ExpirationCycle.get(expirationCycleRaw());
    }

    /**
     * For tag 827-ExpirationCycle=2, instrument expires as indicated in market data Security Definition (tag 35-MsgType=d) repeating block: Tag 865-EventType=7 (Last Eligible Trade Date) Tag 1145-EventTime
     *
     * @return the value as it was sent
     */
    public short expirationCycleRaw() {
        return (short) (buffer.getByte(offset + EXPIRATION_CYCLE_OFFSET) & 0xFF);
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
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value, or null when the protocol declares none for {@link #splitMsgRaw()}
     */
    public SplitMsg splitMsg() {
        return SplitMsg.get(splitMsgRaw());
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value as it was sent
     */
    public short splitMsgRaw() {
        return (short) (buffer.getByte(offset + SPLIT_MSG_OFFSET) & 0xFF);
    }

    /**
     * Boolean flag (0/1) to automatically send a quote request message following the security definition (35=d) message.
     *
     * @return the value, or null when the protocol declares none for {@link #autoQuoteRequestRaw()}
     */
    public AutoQuoteRequest autoQuoteRequest() {
        return AutoQuoteRequest.get(autoQuoteRequestRaw());
    }

    /**
     * Boolean flag (0/1) to automatically send a quote request message following the security definition (35=d) message.
     *
     * @return the value as it was sent
     */
    public short autoQuoteRequestRaw() {
        return (short) (buffer.getByte(offset + AUTO_QUOTE_REQUEST_OFFSET) & 0xFF);
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value, or null when the protocol declares none for {@link #possRetransFlagRaw()}
     */
    public PossRetransFlag possRetransFlag() {
        return PossRetransFlag.get(possRetransFlagRaw());
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value as it was sent
     */
    public short possRetransFlagRaw() {
        return (short) (buffer.getByte(offset + POSS_RETRANS_FLAG_OFFSET) & 0xFF);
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
    public int responseLegsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + RESPONSE_LEGS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short responseLegsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + RESPONSE_LEGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int brokenDatesResponseGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfBrokenDatesResponseGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfBrokenDatesResponseGroupsBlockLength() {
        return responseLegsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short brokenDatesResponseGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfBrokenDatesResponseGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfBrokenDatesResponseGroupsNumInGroup() {
        return responseLegsGroupEnd + 2;
    }

    /**
     * Number of legs (repeating groups).
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #responseLegsGroupsNumInGroup()} counts
     */
    public ResponseLegsGroupList responseLegsGroup() {
        return responseLegsGroupList.wrap(buffer, offset + responseLegsGroupStart, responseLegsGroupCount, responseLegsGroupStride);
    }

    /**
     * Used to indicate the number of custom bespoke broken dates for user defined tailor made repo
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #brokenDatesResponseGroupsNumInGroup()} counts
     */
    public BrokenDatesResponseGroupList brokenDatesResponseGroup() {
        return brokenDatesResponseGroupList.wrap(buffer, offset + brokenDatesResponseGroupStart, brokenDatesResponseGroupCount, brokenDatesResponseGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", text=").append(text());
        builder.append(", financialInstrumentFullName=").append(financialInstrumentFullName());
        builder.append(", senderId=").append(senderId());
        builder.append(", symbol=").append(symbol());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", securityReqId=").append(Long.toUnsignedString(securityReqId()));
        builder.append(", securityResponseId=").append(Long.toUnsignedString(securityResponseId()));
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", securityType=").append(securityType());
        builder.append(", location=").append(location());
        builder.append(", securityIdOptional=").append(securityIdOptional());
        builder.append(", currency=").append(currency());
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        builder.append(", week=").append(week());
        builder.append(", delayDuration=").append(delayDuration());
        builder.append(", startDate=").append(startDate());
        builder.append(", endDate=").append(endDate());
        builder.append(", maxNoOfSubstitutions=").append(maxNoOfSubstitutions());
        builder.append(", sourceRepoId=").append(sourceRepoId());
        builder.append(", terminationType=").append(terminationType());
        SecurityResponseType securityResponseType = securityResponseType();
        if (securityResponseType == null) {
            builder.append(", securityResponseType=").append(securityResponseTypeRaw());
        }
        else {
            builder.append(", securityResponseType=").append(securityResponseType.name());
        }
        ExpirationCycle expirationCycle = expirationCycle();
        if (expirationCycle == null) {
            builder.append(", expirationCycle=").append(expirationCycleRaw());
        }
        else {
            builder.append(", expirationCycle=").append(expirationCycle.name());
        }
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        SplitMsg splitMsg = splitMsg();
        if (splitMsg == null) {
            builder.append(", splitMsg=").append(splitMsgRaw());
        }
        else {
            builder.append(", splitMsg=").append(splitMsg.name());
        }
        AutoQuoteRequest autoQuoteRequest = autoQuoteRequest();
        if (autoQuoteRequest == null) {
            builder.append(", autoQuoteRequest=").append(autoQuoteRequestRaw());
        }
        else {
            builder.append(", autoQuoteRequest=").append(autoQuoteRequest.name());
        }
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        builder.append(", brokenDateTermType=").append(brokenDateTermType());
        builder.append(", responseLegsGroupsBlockLength=").append(responseLegsGroupsBlockLength());
        builder.append(", responseLegsGroupsNumInGroup=").append(responseLegsGroupsNumInGroup());
        builder.append(", brokenDatesResponseGroupsBlockLength=").append(brokenDatesResponseGroupsBlockLength());
        builder.append(", brokenDatesResponseGroupsNumInGroup=").append(brokenDatesResponseGroupsNumInGroup());
        builder.append(", responseLegsGroup=[");
        ResponseLegsGroupList entries = responseLegsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", brokenDatesResponseGroup=[");
        BrokenDatesResponseGroupList entries1 = brokenDatesResponseGroup();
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
