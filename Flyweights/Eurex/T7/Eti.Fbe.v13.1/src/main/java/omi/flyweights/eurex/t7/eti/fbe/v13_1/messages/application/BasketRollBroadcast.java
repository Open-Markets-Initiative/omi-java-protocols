package omi.flyweights.eurex.t7.eti.fbe.v13_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.BasketAnonymity;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.BasketTradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.OptionalEarlyTerminationIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.BasketRootPartyGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.BasketRootPartyGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.NewBasketInstrmtMatchSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.NewBasketInstrmtMatchSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.NewBasketSideAllocGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.NewBasketSideAllocGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.OldBasketInstrmtMatchSideGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.OldBasketInstrmtMatchSideGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.OldBasketSideAllocGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.groups.OldBasketSideAllocGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.TextView;

/**
 * Represents the BasketRollBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BasketRollBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Basket Roll Broadcast";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 242;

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
     * Where {@link #basketExecId()} starts, from the message's start.
     */
    public static final int BASKET_EXEC_ID_OFFSET = 34;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 38;

    /**
     * Where {@link #basketProfileId()} starts, from the message's start.
     */
    public static final int BASKET_PROFILE_ID_OFFSET = 42;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 46;

    /**
     * Where {@link #noOldBasketSideAlloc()} starts, from the message's start.
     */
    public static final int NO_OLD_BASKET_SIDE_ALLOC_OFFSET = 48;

    /**
     * Where {@link #noNewBasketSideAlloc()} starts, from the message's start.
     */
    public static final int NO_NEW_BASKET_SIDE_ALLOC_OFFSET = 50;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 52;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 53;

    /**
     * Where {@link #noBasketRootPartyGrpsBc()} starts, from the message's start.
     */
    public static final int NO_BASKET_ROOT_PARTY_GRPS_BC_OFFSET = 54;

    /**
     * Where {@link #noOldBasketInstrmtMatchSides()} starts, from the message's start.
     */
    public static final int NO_OLD_BASKET_INSTRMT_MATCH_SIDES_OFFSET = 55;

    /**
     * Where {@link #noNewBasketInstrmtMatchSides()} starts, from the message's start.
     */
    public static final int NO_NEW_BASKET_INSTRMT_MATCH_SIDES_OFFSET = 56;

    /**
     * Where {@link #basketAnonymity()} starts, from the message's start.
     */
    public static final int BASKET_ANONYMITY_OFFSET = 57;

    /**
     * Where {@link #basketTradeReportText()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TEXT_OFFSET = 58;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 78;

    /**
     * Where {@link #oldBasketDataBcGrpCompTransactTime()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_TRANSACT_TIME_OFFSET = 98;

    /**
     * Where {@link #oldBasketDataBcGrpCompBasketTrdMatchId()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_BASKET_TRD_MATCH_ID_OFFSET = 106;

    /**
     * Where {@link #oldBasketDataBcGrpCompOrigBasketTrdMatchId()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_ORIG_BASKET_TRD_MATCH_ID_OFFSET = 114;

    /**
     * Where {@link #oldBasketDataBcGrpCompMaturityMonthYear()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET = 122;

    /**
     * Where {@link #oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET = 126;

    /**
     * Where {@link #oldBasketDataBcGrpCompBasketTradeReportType()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET = 127;

    /**
     * Where {@link #oldBasketDataBcGrpCompTradeReportId()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_TRADE_REPORT_ID_OFFSET = 128;

    /**
     * Where {@link #oldBasketDataBcGrpCompBasketTradeReportText()} starts, from the message's start.
     */
    public static final int OLD_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET = 148;

    /**
     * Where {@link #newBasketDataBcGrpCompTransactTime()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_TRANSACT_TIME_OFFSET = 170;

    /**
     * Where {@link #newBasketDataBcGrpCompBasketTrdMatchId()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_BASKET_TRD_MATCH_ID_OFFSET = 178;

    /**
     * Where {@link #newBasketDataBcGrpCompOrigBasketTrdMatchId()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_ORIG_BASKET_TRD_MATCH_ID_OFFSET = 186;

    /**
     * Where {@link #newBasketDataBcGrpCompMaturityMonthYear()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET = 194;

    /**
     * Where {@link #newBasketDataBcGrpCompOptionalEarlyTerminationIndicator()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET = 198;

    /**
     * Where {@link #newBasketDataBcGrpCompBasketTradeReportType()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET = 199;

    /**
     * Where {@link #newBasketDataBcGrpCompTradeReportId()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_TRADE_REPORT_ID_OFFSET = 200;

    /**
     * Where {@link #newBasketDataBcGrpCompBasketTradeReportText()} starts, from the message's start.
     */
    public static final int NEW_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET = 220;

    /**
     * Where {@link #basketRootPartyGrpComp()} starts, from the message's start.
     */
    public static final int BASKET_ROOT_PARTY_GRP_COMP_OFFSET = 242;

    private final TextView basketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView oldBasketDataBcGrpCompTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView oldBasketDataBcGrpCompBasketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView newBasketDataBcGrpCompTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView newBasketDataBcGrpCompBasketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final BasketRootPartyGrpCompList basketRootPartyGrpCompList = new BasketRootPartyGrpCompList();

    private final OldBasketInstrmtMatchSideGrpCompList oldBasketInstrmtMatchSideGrpCompList = new OldBasketInstrmtMatchSideGrpCompList();

    private final NewBasketInstrmtMatchSideGrpCompList newBasketInstrmtMatchSideGrpCompList = new NewBasketInstrmtMatchSideGrpCompList();

    private final OldBasketSideAllocGrpCompList oldBasketSideAllocGrpCompList = new OldBasketSideAllocGrpCompList();

    private final NewBasketSideAllocGrpCompList newBasketSideAllocGrpCompList = new NewBasketSideAllocGrpCompList();

    private int basketRootPartyGrpCompStart;

    private int basketRootPartyGrpCompCount;

    private int basketRootPartyGrpCompStride;

    private int basketRootPartyGrpCompEnd;

    private int oldBasketInstrmtMatchSideGrpCompStart;

    private int oldBasketInstrmtMatchSideGrpCompCount;

    private int oldBasketInstrmtMatchSideGrpCompStride;

    private int oldBasketInstrmtMatchSideGrpCompEnd;

    private int newBasketInstrmtMatchSideGrpCompStart;

    private int newBasketInstrmtMatchSideGrpCompCount;

    private int newBasketInstrmtMatchSideGrpCompStride;

    private int newBasketInstrmtMatchSideGrpCompEnd;

    private int oldBasketSideAllocGrpCompStart;

    private int oldBasketSideAllocGrpCompCount;

    private int oldBasketSideAllocGrpCompStride;

    private int oldBasketSideAllocGrpCompEnd;

    private int newBasketSideAllocGrpCompStart;

    private int newBasketSideAllocGrpCompCount;

    private int newBasketSideAllocGrpCompStride;

    private int newBasketSideAllocGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BasketRollBroadcast() {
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

        at = BASKET_ROOT_PARTY_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noBasketRootPartyGrpsBc();
        stride = BasketRootPartyGrpCompEntry.BYTE_LENGTH;
        basketRootPartyGrpCompStart = (int) at;
        basketRootPartyGrpCompCount = (int) count;
        basketRootPartyGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        basketRootPartyGrpCompEnd = (int) at;

        at = basketRootPartyGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noOldBasketInstrmtMatchSides();
        stride = OldBasketInstrmtMatchSideGrpCompEntry.BYTE_LENGTH;
        oldBasketInstrmtMatchSideGrpCompStart = (int) at;
        oldBasketInstrmtMatchSideGrpCompCount = (int) count;
        oldBasketInstrmtMatchSideGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oldBasketInstrmtMatchSideGrpCompEnd = (int) at;

        at = oldBasketInstrmtMatchSideGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noNewBasketInstrmtMatchSides();
        stride = NewBasketInstrmtMatchSideGrpCompEntry.BYTE_LENGTH;
        newBasketInstrmtMatchSideGrpCompStart = (int) at;
        newBasketInstrmtMatchSideGrpCompCount = (int) count;
        newBasketInstrmtMatchSideGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        newBasketInstrmtMatchSideGrpCompEnd = (int) at;

        at = newBasketInstrmtMatchSideGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noOldBasketSideAlloc();
        stride = OldBasketSideAllocGrpCompEntry.BYTE_LENGTH;
        oldBasketSideAllocGrpCompStart = (int) at;
        oldBasketSideAllocGrpCompCount = (int) count;
        oldBasketSideAllocGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oldBasketSideAllocGrpCompEnd = (int) at;

        at = oldBasketSideAllocGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noNewBasketSideAlloc();
        stride = NewBasketSideAllocGrpCompEntry.BYTE_LENGTH;
        newBasketSideAllocGrpCompStart = (int) at;
        newBasketSideAllocGrpCompCount = (int) count;
        newBasketSideAllocGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        newBasketSideAllocGrpCompEnd = (int) at;

        return (int) at;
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
     * Basket Exec Id
     *
     * @return the value
     */
    public long basketExecId() {
        return Codec.getIntLE(buffer, offset + BASKET_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Basket Profile Id
     *
     * @return the value
     */
    public long basketProfileId() {
        return Codec.getIntLE(buffer, offset + BASKET_PROFILE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trd Type
     *
     * @return the value, or null when the protocol declares none for {@link #trdTypeRaw()}
     */
    public TrdType trdType() {
        return TrdType.get(trdTypeRaw());
    }

    /**
     * Trd Type
     *
     * @return the value as it was sent
     */
    public int trdTypeRaw() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * No Old Basket Side Alloc
     *
     * @return the value
     */
    public int noOldBasketSideAlloc() {
        return Codec.getShortLE(buffer, offset + NO_OLD_BASKET_SIDE_ALLOC_OFFSET) & 0xFFFF;
    }

    /**
     * No New Basket Side Alloc
     *
     * @return the value
     */
    public int noNewBasketSideAlloc() {
        return Codec.getShortLE(buffer, offset + NO_NEW_BASKET_SIDE_ALLOC_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Trade Report Type
     *
     * @return the value as it was sent
     */
    public short tradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Message Event Source
     *
     * @return the value, or null when the protocol declares none for {@link #messageEventSourceRaw()}
     */
    public MessageEventSource messageEventSource() {
        return MessageEventSource.get(messageEventSourceRaw());
    }

    /**
     * Message Event Source
     *
     * @return the value as it was sent
     */
    public char messageEventSourceRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_EVENT_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * No Basket Root Party Grps Bc
     *
     * @return the value
     */
    public short noBasketRootPartyGrpsBc() {
        return (short) (buffer.getByte(offset + NO_BASKET_ROOT_PARTY_GRPS_BC_OFFSET) & 0xFF);
    }

    /**
     * No Old Basket Instrmt Match Sides
     *
     * @return the value
     */
    public short noOldBasketInstrmtMatchSides() {
        return (short) (buffer.getByte(offset + NO_OLD_BASKET_INSTRMT_MATCH_SIDES_OFFSET) & 0xFF);
    }

    /**
     * No New Basket Instrmt Match Sides
     *
     * @return the value
     */
    public short noNewBasketInstrmtMatchSides() {
        return (short) (buffer.getByte(offset + NO_NEW_BASKET_INSTRMT_MATCH_SIDES_OFFSET) & 0xFF);
    }

    /**
     * Basket Anonymity
     *
     * @return the value, or null when the protocol declares none for {@link #basketAnonymityRaw()}
     */
    public BasketAnonymity basketAnonymity() {
        return BasketAnonymity.get(basketAnonymityRaw());
    }

    /**
     * Basket Anonymity
     *
     * @return the value as it was sent
     */
    public short basketAnonymityRaw() {
        return (short) (buffer.getByte(offset + BASKET_ANONYMITY_OFFSET) & 0xFF);
    }

    /**
     * Basket Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketTradeReportText() {
        return basketTradeReportTextView.wrap(buffer, offset + BASKET_TRADE_REPORT_TEXT_OFFSET);
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oldBasketDataBcGrpCompTransactTime() {
        return Codec.getLongLE(buffer, offset + OLD_BASKET_DATA_BC_GRP_COMP_TRANSACT_TIME_OFFSET);
    }

    /**
     * Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oldBasketDataBcGrpCompBasketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + OLD_BASKET_DATA_BC_GRP_COMP_BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Orig Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oldBasketDataBcGrpCompOrigBasketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + OLD_BASKET_DATA_BC_GRP_COMP_ORIG_BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Maturity Month Year
     *
     * @return the value
     */
    public long oldBasketDataBcGrpCompMaturityMonthYear() {
        return Codec.getIntLE(buffer, offset + OLD_BASKET_DATA_BC_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #oldBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw()}
     */
    public OptionalEarlyTerminationIndicator oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator() {
        return OptionalEarlyTerminationIndicator.get(oldBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw());
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value as it was sent
     */
    public short oldBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw() {
        return (short) (buffer.getByte(offset + OLD_BASKET_DATA_BC_GRP_COMP_OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #oldBasketDataBcGrpCompBasketTradeReportTypeRaw()}
     */
    public BasketTradeReportType oldBasketDataBcGrpCompBasketTradeReportType() {
        return BasketTradeReportType.get(oldBasketDataBcGrpCompBasketTradeReportTypeRaw());
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value as it was sent
     */
    public short oldBasketDataBcGrpCompBasketTradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + OLD_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oldBasketDataBcGrpCompTradeReportId() {
        return oldBasketDataBcGrpCompTradeReportIdView.wrap(buffer, offset + OLD_BASKET_DATA_BC_GRP_COMP_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Basket Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oldBasketDataBcGrpCompBasketTradeReportText() {
        return oldBasketDataBcGrpCompBasketTradeReportTextView.wrap(buffer, offset + OLD_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET);
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long newBasketDataBcGrpCompTransactTime() {
        return Codec.getLongLE(buffer, offset + NEW_BASKET_DATA_BC_GRP_COMP_TRANSACT_TIME_OFFSET);
    }

    /**
     * Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newBasketDataBcGrpCompBasketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + NEW_BASKET_DATA_BC_GRP_COMP_BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Orig Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newBasketDataBcGrpCompOrigBasketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + NEW_BASKET_DATA_BC_GRP_COMP_ORIG_BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Maturity Month Year
     *
     * @return the value
     */
    public long newBasketDataBcGrpCompMaturityMonthYear() {
        return Codec.getIntLE(buffer, offset + NEW_BASKET_DATA_BC_GRP_COMP_MATURITY_MONTH_YEAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #newBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw()}
     */
    public OptionalEarlyTerminationIndicator newBasketDataBcGrpCompOptionalEarlyTerminationIndicator() {
        return OptionalEarlyTerminationIndicator.get(newBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw());
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value as it was sent
     */
    public short newBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw() {
        return (short) (buffer.getByte(offset + NEW_BASKET_DATA_BC_GRP_COMP_OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #newBasketDataBcGrpCompBasketTradeReportTypeRaw()}
     */
    public BasketTradeReportType newBasketDataBcGrpCompBasketTradeReportType() {
        return BasketTradeReportType.get(newBasketDataBcGrpCompBasketTradeReportTypeRaw());
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value as it was sent
     */
    public short newBasketDataBcGrpCompBasketTradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + NEW_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newBasketDataBcGrpCompTradeReportId() {
        return newBasketDataBcGrpCompTradeReportIdView.wrap(buffer, offset + NEW_BASKET_DATA_BC_GRP_COMP_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Basket Trade Report Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newBasketDataBcGrpCompBasketTradeReportText() {
        return newBasketDataBcGrpCompBasketTradeReportTextView.wrap(buffer, offset + NEW_BASKET_DATA_BC_GRP_COMP_BASKET_TRADE_REPORT_TEXT_OFFSET);
    }

    /**
     * Basket Root Party Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noBasketRootPartyGrpsBc()} counts
     */
    public BasketRootPartyGrpCompList basketRootPartyGrpComp() {
        return basketRootPartyGrpCompList.wrap(buffer, offset + basketRootPartyGrpCompStart, basketRootPartyGrpCompCount);
    }

    /**
     * Old Basket Instrmt Match Side Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOldBasketInstrmtMatchSides()} counts
     */
    public OldBasketInstrmtMatchSideGrpCompList oldBasketInstrmtMatchSideGrpComp() {
        return oldBasketInstrmtMatchSideGrpCompList.wrap(buffer, offset + oldBasketInstrmtMatchSideGrpCompStart, oldBasketInstrmtMatchSideGrpCompCount);
    }

    /**
     * New Basket Instrmt Match Side Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noNewBasketInstrmtMatchSides()} counts
     */
    public NewBasketInstrmtMatchSideGrpCompList newBasketInstrmtMatchSideGrpComp() {
        return newBasketInstrmtMatchSideGrpCompList.wrap(buffer, offset + newBasketInstrmtMatchSideGrpCompStart, newBasketInstrmtMatchSideGrpCompCount);
    }

    /**
     * Old Basket Side Alloc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noOldBasketSideAlloc()} counts
     */
    public OldBasketSideAllocGrpCompList oldBasketSideAllocGrpComp() {
        return oldBasketSideAllocGrpCompList.wrap(buffer, offset + oldBasketSideAllocGrpCompStart, oldBasketSideAllocGrpCompCount);
    }

    /**
     * New Basket Side Alloc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noNewBasketSideAlloc()} counts
     */
    public NewBasketSideAllocGrpCompList newBasketSideAllocGrpComp() {
        return newBasketSideAllocGrpCompList.wrap(buffer, offset + newBasketSideAllocGrpCompStart, newBasketSideAllocGrpCompCount);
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
        builder.append(", basketExecId=").append(basketExecId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", basketProfileId=").append(basketProfileId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        builder.append(", noOldBasketSideAlloc=").append(noOldBasketSideAlloc());
        builder.append(", noNewBasketSideAlloc=").append(noNewBasketSideAlloc());
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        builder.append(", noBasketRootPartyGrpsBc=").append(noBasketRootPartyGrpsBc());
        builder.append(", noOldBasketInstrmtMatchSides=").append(noOldBasketInstrmtMatchSides());
        builder.append(", noNewBasketInstrmtMatchSides=").append(noNewBasketInstrmtMatchSides());
        BasketAnonymity basketAnonymity = basketAnonymity();
        if (basketAnonymity == null) {
            builder.append(", basketAnonymity=").append(basketAnonymityRaw());
        }
        else {
            builder.append(", basketAnonymity=").append(basketAnonymity.name());
        }
        builder.append(", basketTradeReportText=").append(basketTradeReportText());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", oldBasketDataBcGrpCompTransactTime=").append(oldBasketDataBcGrpCompTransactTime());
        builder.append(", oldBasketDataBcGrpCompBasketTrdMatchId=").append(Long.toUnsignedString(oldBasketDataBcGrpCompBasketTrdMatchId()));
        builder.append(", oldBasketDataBcGrpCompOrigBasketTrdMatchId=").append(Long.toUnsignedString(oldBasketDataBcGrpCompOrigBasketTrdMatchId()));
        builder.append(", oldBasketDataBcGrpCompMaturityMonthYear=").append(oldBasketDataBcGrpCompMaturityMonthYear());
        OptionalEarlyTerminationIndicator oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator = oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator();
        if (oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator == null) {
            builder.append(", oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator=").append(oldBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw());
        }
        else {
            builder.append(", oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator=").append(oldBasketDataBcGrpCompOptionalEarlyTerminationIndicator.name());
        }
        BasketTradeReportType oldBasketDataBcGrpCompBasketTradeReportType = oldBasketDataBcGrpCompBasketTradeReportType();
        if (oldBasketDataBcGrpCompBasketTradeReportType == null) {
            builder.append(", oldBasketDataBcGrpCompBasketTradeReportType=").append(oldBasketDataBcGrpCompBasketTradeReportTypeRaw());
        }
        else {
            builder.append(", oldBasketDataBcGrpCompBasketTradeReportType=").append(oldBasketDataBcGrpCompBasketTradeReportType.name());
        }
        builder.append(", oldBasketDataBcGrpCompTradeReportId=").append(oldBasketDataBcGrpCompTradeReportId());
        builder.append(", oldBasketDataBcGrpCompBasketTradeReportText=").append(oldBasketDataBcGrpCompBasketTradeReportText());
        builder.append(", newBasketDataBcGrpCompTransactTime=").append(newBasketDataBcGrpCompTransactTime());
        builder.append(", newBasketDataBcGrpCompBasketTrdMatchId=").append(Long.toUnsignedString(newBasketDataBcGrpCompBasketTrdMatchId()));
        builder.append(", newBasketDataBcGrpCompOrigBasketTrdMatchId=").append(Long.toUnsignedString(newBasketDataBcGrpCompOrigBasketTrdMatchId()));
        builder.append(", newBasketDataBcGrpCompMaturityMonthYear=").append(newBasketDataBcGrpCompMaturityMonthYear());
        OptionalEarlyTerminationIndicator newBasketDataBcGrpCompOptionalEarlyTerminationIndicator = newBasketDataBcGrpCompOptionalEarlyTerminationIndicator();
        if (newBasketDataBcGrpCompOptionalEarlyTerminationIndicator == null) {
            builder.append(", newBasketDataBcGrpCompOptionalEarlyTerminationIndicator=").append(newBasketDataBcGrpCompOptionalEarlyTerminationIndicatorRaw());
        }
        else {
            builder.append(", newBasketDataBcGrpCompOptionalEarlyTerminationIndicator=").append(newBasketDataBcGrpCompOptionalEarlyTerminationIndicator.name());
        }
        BasketTradeReportType newBasketDataBcGrpCompBasketTradeReportType = newBasketDataBcGrpCompBasketTradeReportType();
        if (newBasketDataBcGrpCompBasketTradeReportType == null) {
            builder.append(", newBasketDataBcGrpCompBasketTradeReportType=").append(newBasketDataBcGrpCompBasketTradeReportTypeRaw());
        }
        else {
            builder.append(", newBasketDataBcGrpCompBasketTradeReportType=").append(newBasketDataBcGrpCompBasketTradeReportType.name());
        }
        builder.append(", newBasketDataBcGrpCompTradeReportId=").append(newBasketDataBcGrpCompTradeReportId());
        builder.append(", newBasketDataBcGrpCompBasketTradeReportText=").append(newBasketDataBcGrpCompBasketTradeReportText());
        builder.append(", basketRootPartyGrpComp=[");
        BasketRootPartyGrpCompList entries = basketRootPartyGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oldBasketInstrmtMatchSideGrpComp=[");
        OldBasketInstrmtMatchSideGrpCompList entries1 = oldBasketInstrmtMatchSideGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", newBasketInstrmtMatchSideGrpComp=[");
        NewBasketInstrmtMatchSideGrpCompList entries2 = newBasketInstrmtMatchSideGrpComp();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oldBasketSideAllocGrpComp=[");
        OldBasketSideAllocGrpCompList entries3 = oldBasketSideAllocGrpComp();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", newBasketSideAllocGrpComp=[");
        NewBasketSideAllocGrpCompList entries4 = newBasketSideAllocGrpComp();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
