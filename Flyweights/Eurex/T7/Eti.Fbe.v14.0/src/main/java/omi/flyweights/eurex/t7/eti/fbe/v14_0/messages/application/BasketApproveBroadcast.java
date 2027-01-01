package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.BasketTradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.OptionalEarlyTerminationIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.PartyIdEnteringFirm;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketRootPartyGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketRootPartyGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketSideAllocExtBcGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.BasketSideAllocExtBcGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.TextView;

/**
 * Represents the BasketApproveBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BasketApproveBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Basket Approve Broadcast";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 130;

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
     * Where {@link #basketTrdMatchId()} starts, from the message's start.
     */
    public static final int BASKET_TRD_MATCH_ID_OFFSET = 34;

    /**
     * Where {@link #origBasketTrdMatchId()} starts, from the message's start.
     */
    public static final int ORIG_BASKET_TRD_MATCH_ID_OFFSET = 42;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 50;

    /**
     * Where {@link #basketExecId()} starts, from the message's start.
     */
    public static final int BASKET_EXEC_ID_OFFSET = 58;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 62;

    /**
     * Where {@link #basketProfileId()} starts, from the message's start.
     */
    public static final int BASKET_PROFILE_ID_OFFSET = 66;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 70;

    /**
     * Where {@link #noBasketSideAlloc()} starts, from the message's start.
     */
    public static final int NO_BASKET_SIDE_ALLOC_OFFSET = 72;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 74;

    /**
     * Where {@link #basketTradeReportType()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TYPE_OFFSET = 75;

    /**
     * Where {@link #optionalEarlyTerminationIndicator()} starts, from the message's start.
     */
    public static final int OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET = 76;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 77;

    /**
     * Where {@link #noBasketRootPartyGrps()} starts, from the message's start.
     */
    public static final int NO_BASKET_ROOT_PARTY_GRPS_OFFSET = 78;

    /**
     * Where {@link #partyIdEnteringFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_FIRM_OFFSET = 79;

    /**
     * Where {@link #partyEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ENTERING_TRADER_OFFSET = 80;

    /**
     * Where {@link #basketTradeReportText()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_REPORT_TEXT_OFFSET = 86;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 106;

    /**
     * Where {@link #basketRootPartyGrpComp()} starts, from the message's start.
     */
    public static final int BASKET_ROOT_PARTY_GRP_COMP_OFFSET = 130;

    private final TextView partyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView basketTradeReportTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final BasketRootPartyGrpCompList basketRootPartyGrpCompList = new BasketRootPartyGrpCompList();

    private final BasketSideAllocExtBcGrpCompList basketSideAllocExtBcGrpCompList = new BasketSideAllocExtBcGrpCompList();

    private int basketRootPartyGrpCompStart;

    private int basketRootPartyGrpCompCount;

    private int basketRootPartyGrpCompStride;

    private int basketRootPartyGrpCompEnd;

    private int basketSideAllocExtBcGrpCompStart;

    private int basketSideAllocExtBcGrpCompCount;

    private int basketSideAllocExtBcGrpCompStride;

    private int basketSideAllocExtBcGrpCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BasketApproveBroadcast() {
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
        count = noBasketRootPartyGrps();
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
        count = noBasketSideAlloc();
        stride = BasketSideAllocExtBcGrpCompEntry.BYTE_LENGTH;
        basketSideAllocExtBcGrpCompStart = (int) at;
        basketSideAllocExtBcGrpCompCount = (int) count;
        basketSideAllocExtBcGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        basketSideAllocExtBcGrpCompEnd = (int) at;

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
     * Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long basketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Orig Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origBasketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + ORIG_BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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
     * No Basket Side Alloc
     *
     * @return the value
     */
    public int noBasketSideAlloc() {
        return Codec.getShortLE(buffer, offset + NO_BASKET_SIDE_ALLOC_OFFSET) & 0xFFFF;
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
     * Basket Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #basketTradeReportTypeRaw()}
     */
    public BasketTradeReportType basketTradeReportType() {
        return BasketTradeReportType.get(basketTradeReportTypeRaw());
    }

    /**
     * Basket Trade Report Type
     *
     * @return the value as it was sent
     */
    public short basketTradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + BASKET_TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #optionalEarlyTerminationIndicatorRaw()}
     */
    public OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator() {
        return OptionalEarlyTerminationIndicator.get(optionalEarlyTerminationIndicatorRaw());
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value as it was sent
     */
    public short optionalEarlyTerminationIndicatorRaw() {
        return (short) (buffer.getByte(offset + OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET) & 0xFF);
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
     * No Basket Root Party Grps
     *
     * @return the value
     */
    public short noBasketRootPartyGrps() {
        return (short) (buffer.getByte(offset + NO_BASKET_ROOT_PARTY_GRPS_OFFSET) & 0xFF);
    }

    /**
     * Party Id Entering Firm
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdEnteringFirmRaw()}
     */
    public PartyIdEnteringFirm partyIdEnteringFirm() {
        return PartyIdEnteringFirm.get(partyIdEnteringFirmRaw());
    }

    /**
     * Party Id Entering Firm
     *
     * @return the value as it was sent
     */
    public short partyIdEnteringFirmRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_ENTERING_FIRM_OFFSET) & 0xFF);
    }

    /**
     * Party Entering Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyEnteringTrader() {
        return partyEnteringTraderView.wrap(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Party Entering Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyEnteringTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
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
     * Basket Root Party Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noBasketRootPartyGrps()} counts
     */
    public BasketRootPartyGrpCompList basketRootPartyGrpComp() {
        return basketRootPartyGrpCompList.wrap(buffer, offset + basketRootPartyGrpCompStart, basketRootPartyGrpCompCount);
    }

    /**
     * Basket Side Alloc Ext Bc Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noBasketSideAlloc()} counts
     */
    public BasketSideAllocExtBcGrpCompList basketSideAllocExtBcGrpComp() {
        return basketSideAllocExtBcGrpCompList.wrap(buffer, offset + basketSideAllocExtBcGrpCompStart, basketSideAllocExtBcGrpCompCount);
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
        builder.append(", basketTrdMatchId=").append(Long.toUnsignedString(basketTrdMatchId()));
        builder.append(", origBasketTrdMatchId=").append(Long.toUnsignedString(origBasketTrdMatchId()));
        builder.append(", transactTime=").append(transactTime());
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
        builder.append(", noBasketSideAlloc=").append(noBasketSideAlloc());
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        BasketTradeReportType basketTradeReportType = basketTradeReportType();
        if (basketTradeReportType == null) {
            builder.append(", basketTradeReportType=").append(basketTradeReportTypeRaw());
        }
        else {
            builder.append(", basketTradeReportType=").append(basketTradeReportType.name());
        }
        OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator = optionalEarlyTerminationIndicator();
        if (optionalEarlyTerminationIndicator == null) {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicatorRaw());
        }
        else {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicator.name());
        }
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        builder.append(", noBasketRootPartyGrps=").append(noBasketRootPartyGrps());
        PartyIdEnteringFirm partyIdEnteringFirm = partyIdEnteringFirm();
        if (partyIdEnteringFirm == null) {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirmRaw());
        }
        else {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirm.name());
        }
        builder.append(", partyEnteringTrader=").append(partyEnteringTrader());
        builder.append(", basketTradeReportText=").append(basketTradeReportText());
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", basketRootPartyGrpComp=[");
        BasketRootPartyGrpCompList entries = basketRootPartyGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", basketSideAllocExtBcGrpComp=[");
        BasketSideAllocExtBcGrpCompList entries1 = basketSideAllocExtBcGrpComp();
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
