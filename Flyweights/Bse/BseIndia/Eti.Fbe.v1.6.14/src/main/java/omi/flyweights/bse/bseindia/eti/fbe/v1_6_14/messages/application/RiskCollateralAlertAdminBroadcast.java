package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplResendFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.Duration;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.IncrementDecrementStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.MarketId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.MemberType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.RrmState;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.SegmentIndicator;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.DecodeException;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the RiskCollateralAlertAdminBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RiskCollateralAlertAdminBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Risk Collateral Alert Admin Broadcast";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 106;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 25;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 26;

    /**
     * Where {@link #totalCollateral()} starts, from the message's start.
     */
    public static final int TOTAL_COLLATERAL_OFFSET = 34;

    /**
     * Where {@link #utilizedCollateral()} starts, from the message's start.
     */
    public static final int UTILIZED_COLLATERAL_OFFSET = 42;

    /**
     * Where {@link #unutilizedCollateral()} starts, from the message's start.
     */
    public static final int UNUTILIZED_COLLATERAL_OFFSET = 50;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 58;

    /**
     * Where {@link #percentageUtilized()} starts, from the message's start.
     */
    public static final int PERCENTAGE_UTILIZED_OFFSET = 66;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 70;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 74;

    /**
     * Where {@link #varTextLen()} starts, from the message's start.
     */
    public static final int VAR_TEXT_LEN_OFFSET = 76;

    /**
     * Where {@link #rrmState()} starts, from the message's start.
     */
    public static final int RRM_STATE_OFFSET = 78;

    /**
     * Where {@link #memberType()} starts, from the message's start.
     */
    public static final int MEMBER_TYPE_OFFSET = 79;

    /**
     * Where {@link #incrementDecrementStatus()} starts, from the message's start.
     */
    public static final int INCREMENT_DECREMENT_STATUS_OFFSET = 80;

    /**
     * Where {@link #segmentIndicator()} starts, from the message's start.
     */
    public static final int SEGMENT_INDICATOR_OFFSET = 81;

    /**
     * Where {@link #duration()} starts, from the message's start.
     */
    public static final int DURATION_OFFSET = 82;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 83;

    /**
     * Where {@link #businessUnitSymbol()} starts, from the message's start.
     */
    public static final int BUSINESS_UNIT_SYMBOL_OFFSET = 95;

    /**
     * Where {@link #varText()} starts, from the message's start.
     */
    public static final int VAR_TEXT_OFFSET = 106;

    private final TextView clientCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView businessUnitSymbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView varTextView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RiskCollateralAlertAdminBroadcast() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #varText()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #varTextLen()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = varTextLen();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Risk Collateral Alert Admin Broadcast states a Var Text of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Total Collateral
     *
     * @return the value
     */
    public long totalCollateral() {
        return Codec.getLongLE(buffer, offset + TOTAL_COLLATERAL_OFFSET);
    }

    /**
     * Utilized Collateral
     *
     * @return the value
     */
    public long utilizedCollateral() {
        return Codec.getLongLE(buffer, offset + UTILIZED_COLLATERAL_OFFSET);
    }

    /**
     * Unutilized Collateral
     *
     * @return the value
     */
    public long unutilizedCollateral() {
        return Codec.getLongLE(buffer, offset + UNUTILIZED_COLLATERAL_OFFSET);
    }

    /**
     * Orig Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long origTime() {
        return Codec.getLongLE(buffer, offset + ORIG_TIME_OFFSET);
    }

    /**
     * Percentage Utilized
     *
     * @return the value
     */
    public int percentageUtilized() {
        return Codec.getIntLE(buffer, offset + PERCENTAGE_UTILIZED_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Market Id
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * Market Id
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Var Text Len
     *
     * @return the value
     */
    public int varTextLen() {
        return Codec.getShortLE(buffer, offset + VAR_TEXT_LEN_OFFSET) & 0xFFFF;
    }

    /**
     * Rrm State
     *
     * @return the value, or null when the protocol declares none for {@link #rrmStateRaw()}
     */
    public RrmState rrmState() {
        return RrmState.get(rrmStateRaw());
    }

    /**
     * Rrm State
     *
     * @return the value as it was sent
     */
    public short rrmStateRaw() {
        return (short) (buffer.getByte(offset + RRM_STATE_OFFSET) & 0xFF);
    }

    /**
     * Member Type
     *
     * @return the value, or null when the protocol declares none for {@link #memberTypeRaw()}
     */
    public MemberType memberType() {
        return MemberType.get(memberTypeRaw());
    }

    /**
     * Member Type
     *
     * @return the value as it was sent
     */
    public short memberTypeRaw() {
        return (short) (buffer.getByte(offset + MEMBER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Increment Decrement Status
     *
     * @return the value, or null when the protocol declares none for {@link #incrementDecrementStatusRaw()}
     */
    public IncrementDecrementStatus incrementDecrementStatus() {
        return IncrementDecrementStatus.get(incrementDecrementStatusRaw());
    }

    /**
     * Increment Decrement Status
     *
     * @return the value as it was sent
     */
    public byte incrementDecrementStatusRaw() {
        return buffer.getByte(offset + INCREMENT_DECREMENT_STATUS_OFFSET);
    }

    /**
     * Segment Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #segmentIndicatorRaw()}
     */
    public SegmentIndicator segmentIndicator() {
        return SegmentIndicator.get(segmentIndicatorRaw());
    }

    /**
     * Segment Indicator
     *
     * @return the value as it was sent
     */
    public short segmentIndicatorRaw() {
        return (short) (buffer.getByte(offset + SEGMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Duration
     *
     * @return the value, or null when the protocol declares none for {@link #durationRaw()}
     */
    public Duration duration() {
        return Duration.get(durationRaw());
    }

    /**
     * Duration
     *
     * @return the value as it was sent
     */
    public short durationRaw() {
        return (short) (buffer.getByte(offset + DURATION_OFFSET) & 0xFF);
    }

    /**
     * Client Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Business Unit Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView businessUnitSymbol() {
        return businessUnitSymbolView.wrap(buffer, offset + BUSINESS_UNIT_SYMBOL_OFFSET);
    }

    /**
     * Business Unit Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long businessUnitSymbolRaw() {
        return Codec.getLongBE(buffer, offset + BUSINESS_UNIT_SYMBOL_OFFSET);
    }

    /**
     * Var Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView varText() {
        return varTextView.wrap(buffer, offset + VAR_TEXT_OFFSET, byteLength() - VAR_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", totalCollateral=").append(totalCollateral());
        builder.append(", utilizedCollateral=").append(utilizedCollateral());
        builder.append(", unutilizedCollateral=").append(unutilizedCollateral());
        builder.append(", origTime=").append(origTime());
        builder.append(", percentageUtilized=").append(percentageUtilized());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        builder.append(", varTextLen=").append(varTextLen());
        RrmState rrmState = rrmState();
        if (rrmState == null) {
            builder.append(", rrmState=").append(rrmStateRaw());
        }
        else {
            builder.append(", rrmState=").append(rrmState.name());
        }
        MemberType memberType = memberType();
        if (memberType == null) {
            builder.append(", memberType=").append(memberTypeRaw());
        }
        else {
            builder.append(", memberType=").append(memberType.name());
        }
        IncrementDecrementStatus incrementDecrementStatus = incrementDecrementStatus();
        if (incrementDecrementStatus == null) {
            builder.append(", incrementDecrementStatus=").append(incrementDecrementStatusRaw());
        }
        else {
            builder.append(", incrementDecrementStatus=").append(incrementDecrementStatus.name());
        }
        SegmentIndicator segmentIndicator = segmentIndicator();
        if (segmentIndicator == null) {
            builder.append(", segmentIndicator=").append(segmentIndicatorRaw());
        }
        else {
            builder.append(", segmentIndicator=").append(segmentIndicator.name());
        }
        Duration duration = duration();
        if (duration == null) {
            builder.append(", duration=").append(durationRaw());
        }
        else {
            builder.append(", duration=").append(duration.name());
        }
        builder.append(", clientCode=").append(clientCode());
        builder.append(", businessUnitSymbol=").append(businessUnitSymbol());
        builder.append(", varText=").append(varText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
