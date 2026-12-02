package omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.enums.MdEntryType;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.enums.MdUpdateAction;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Message;

/**
 * Represents the OrderExecutionMessage message from the OrdersLogIncremental protocol.
 *
 * <p>
 * OrderExecutionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #mdEntryId()} starts, from the message's start.
     */
    public static final int MD_ENTRY_ID_OFFSET = 0;

    /**
     * Where {@link #mdEntryPxOptional()} starts, from the message's start.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_OFFSET = 8;

    /**
     * The decimal places of {@link #mdEntryPxOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_PX_OPTIONAL_DECIMALS = 5;

    /**
     * Where {@link #mdEntrySizeOptional()} starts, from the message's start.
     */
    public static final int MD_ENTRY_SIZE_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 5;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 32;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 40;

    /**
     * Where {@link #mdFlags()} starts, from the message's start.
     */
    public static final int MD_FLAGS_OFFSET = 48;

    /**
     * Where {@link #mdFlags2()} starts, from the message's start.
     */
    public static final int MD_FLAGS_2_OFFSET = 56;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 64;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 68;

    /**
     * Where {@link #mdUpdateAction()} starts, from the message's start.
     */
    public static final int MD_UPDATE_ACTION_OFFSET = 72;

    /**
     * Where {@link #mdEntryType()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_OFFSET = 73;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionMessage() {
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
     * MDEntryID
     *
     * @return the value
     */
    public long mdEntryId() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_ID_OFFSET);
    }

    /**
     * MDEntryPx
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_PX_OPTIONAL_DECIMALS
     */
    public long mdEntryPxOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OPTIONAL_OFFSET);
    }

    /**
     * MDEntrySize
     *
     * @return the value
     */
    public long mdEntrySizeOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OPTIONAL_OFFSET);
    }

    /**
     * LastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * LastQty
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * TradeID
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * MDFlagsSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long mdFlags() {
        return Codec.getLongLE(buffer, offset + MD_FLAGS_OFFSET);
    }

    /**
     * Day
     *
     * @return bit 0 of {@link #mdFlags()}
     */
    public boolean mdFlagsDay() {
        return (mdFlags() & 1L) != 0L;
    }

    /**
     * IOC
     *
     * @return bit 1 of {@link #mdFlags()}
     */
    public boolean mdFlagsIoc() {
        return ((mdFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * NonQuote
     *
     * @return bit 2 of {@link #mdFlags()}
     */
    public boolean mdFlagsNonQuote() {
        return ((mdFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * 9 unused bits
     *
     * @return bits 3 through 11 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits4To() {
        return (int) ((mdFlags() >>> 3) & 0x1FFL);
    }

    /**
     * EndOfTransaction
     *
     * @return bit 12 of {@link #mdFlags()}
     */
    public boolean mdFlagsEndOfTransaction() {
        return ((mdFlags() >>> 12) & 1L) != 0L;
    }

    /**
     * DueToCrossCancel
     *
     * @return bit 13 of {@link #mdFlags()}
     */
    public boolean mdFlagsDueToCrossCancel() {
        return ((mdFlags() >>> 13) & 1L) != 0L;
    }

    /**
     * SecondLeg
     *
     * @return bit 14 of {@link #mdFlags()}
     */
    public boolean mdFlagsSecondLeg() {
        return ((mdFlags() >>> 14) & 1L) != 0L;
    }

    /**
     * 4 unused bits
     *
     * @return bits 15 through 18 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits16To() {
        return (int) ((mdFlags() >>> 15) & 0xFL);
    }

    /**
     * FOK
     *
     * @return bit 19 of {@link #mdFlags()}
     */
    public boolean mdFlagsFok() {
        return ((mdFlags() >>> 19) & 1L) != 0L;
    }

    /**
     * Replace
     *
     * @return bit 20 of {@link #mdFlags()}
     */
    public boolean mdFlagsReplace() {
        return ((mdFlags() >>> 20) & 1L) != 0L;
    }

    /**
     * Cancel
     *
     * @return bit 21 of {@link #mdFlags()}
     */
    public boolean mdFlagsCancel() {
        return ((mdFlags() >>> 21) & 1L) != 0L;
    }

    /**
     * MassCancel
     *
     * @return bit 22 of {@link #mdFlags()}
     */
    public boolean mdFlagsMassCancel() {
        return ((mdFlags() >>> 22) & 1L) != 0L;
    }

    /**
     * 3 unused bits
     *
     * @return bits 23 through 25 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits24To() {
        return (int) ((mdFlags() >>> 23) & 0x7L);
    }

    /**
     * Negotiated
     *
     * @return bit 26 of {@link #mdFlags()}
     */
    public boolean mdFlagsNegotiated() {
        return ((mdFlags() >>> 26) & 1L) != 0L;
    }

    /**
     * MultiLeg
     *
     * @return bit 27 of {@link #mdFlags()}
     */
    public boolean mdFlagsMultiLeg() {
        return ((mdFlags() >>> 27) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 28 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnusedBit29() {
        return ((mdFlags() >>> 28) & 1L) != 0L;
    }

    /**
     * CrossTrade
     *
     * @return bit 29 of {@link #mdFlags()}
     */
    public boolean mdFlagsCrossTrade() {
        return ((mdFlags() >>> 29) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 30 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnusedBit31() {
        return ((mdFlags() >>> 30) & 1L) != 0L;
    }

    /**
     * NegotiatedMatchByRef
     *
     * @return bit 31 of {@link #mdFlags()}
     */
    public boolean mdFlagsNegotiatedMatchByRef() {
        return ((mdFlags() >>> 31) & 1L) != 0L;
    }

    /**
     * COD
     *
     * @return bit 32 of {@link #mdFlags()}
     */
    public boolean mdFlagsCod() {
        return ((mdFlags() >>> 32) & 1L) != 0L;
    }

    /**
     * 8 unused bits
     *
     * @return bits 33 through 40 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits34To() {
        return (int) ((mdFlags() >>> 33) & 0xFFL);
    }

    /**
     * ActiveSide
     *
     * @return bit 41 of {@link #mdFlags()}
     */
    public boolean mdFlagsActiveSide() {
        return ((mdFlags() >>> 41) & 1L) != 0L;
    }

    /**
     * PassiveSide
     *
     * @return bit 42 of {@link #mdFlags()}
     */
    public boolean mdFlagsPassiveSide() {
        return ((mdFlags() >>> 42) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 43 through 44 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits44To() {
        return (int) ((mdFlags() >>> 43) & 0x3L);
    }

    /**
     * Synthetic
     *
     * @return bit 45 of {@link #mdFlags()}
     */
    public boolean mdFlagsSynthetic() {
        return ((mdFlags() >>> 45) & 1L) != 0L;
    }

    /**
     * RFS
     *
     * @return bit 46 of {@link #mdFlags()}
     */
    public boolean mdFlagsRfs() {
        return ((mdFlags() >>> 46) & 1L) != 0L;
    }

    /**
     * 10 unused bits
     *
     * @return bits 47 through 56 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits48To() {
        return (int) ((mdFlags() >>> 47) & 0x3FFL);
    }

    /**
     * SyntheticPassive
     *
     * @return bit 57 of {@link #mdFlags()}
     */
    public boolean mdFlagsSyntheticPassive() {
        return ((mdFlags() >>> 57) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 58 through 59 of {@link #mdFlags()}
     */
    public int mdFlagsUnusedBits59To() {
        return (int) ((mdFlags() >>> 58) & 0x3L);
    }

    /**
     * BOC
     *
     * @return bit 60 of {@link #mdFlags()}
     */
    public boolean mdFlagsBoc() {
        return ((mdFlags() >>> 60) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 61 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnusedBit62() {
        return ((mdFlags() >>> 61) & 1L) != 0L;
    }

    /**
     * DuringDiscreteAuction
     *
     * @return bit 62 of {@link #mdFlags()}
     */
    public boolean mdFlagsDuringDiscreteAuction() {
        return ((mdFlags() >>> 62) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 63 of {@link #mdFlags()}
     */
    public boolean mdFlagsReserved() {
        return ((mdFlags() >>> 63) & 1L) != 0L;
    }

    /**
     * MDFlags2Set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long mdFlags2() {
        return Codec.getLongLE(buffer, offset + MD_FLAGS_2_OFFSET);
    }

    /**
     * Zero
     *
     * @return bit 0 of {@link #mdFlags2()}
     */
    public boolean mdFlags2Zero() {
        return (mdFlags2() & 1L) != 0L;
    }

    /**
     * 63 reserved bits
     *
     * @return bits 1 through 63 of {@link #mdFlags2()}
     */
    public long mdFlags2Reserved2To() {
        return (mdFlags2() >>> 1) & 0x7FFFFFFFFFFFFFFFL;
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * RptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MDUpdateAction
     *
     * @return the value, or null when the protocol declares none for {@link #mdUpdateActionRaw()}
     */
    public MdUpdateAction mdUpdateAction() {
        return MdUpdateAction.get(mdUpdateActionRaw());
    }

    /**
     * MDUpdateAction
     *
     * @return the value as it was sent
     */
    public short mdUpdateActionRaw() {
        return (short) (buffer.getByte(offset + MD_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * MDEntryType
     *
     * @return the value, or null when the protocol declares none for {@link #mdEntryTypeRaw()}
     */
    public MdEntryType mdEntryType() {
        return MdEntryType.get(mdEntryTypeRaw());
    }

    /**
     * MDEntryType
     *
     * @return the value as it was sent
     */
    public char mdEntryTypeRaw() {
        return (char) (buffer.getByte(offset + MD_ENTRY_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdEntryId=").append(mdEntryId());
        builder.append(", mdEntryPxOptional=").append(mdEntryPxOptional());
        builder.append(", mdEntrySizeOptional=").append(mdEntrySizeOptional());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", mdFlags=").append(mdFlags());
        builder.append(", mdFlags2=").append(mdFlags2());
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        MdUpdateAction mdUpdateAction = mdUpdateAction();
        if (mdUpdateAction == null) {
            builder.append(", mdUpdateAction=").append(mdUpdateActionRaw());
        }
        else {
            builder.append(", mdUpdateAction=").append(mdUpdateAction.name());
        }
        MdEntryType mdEntryType = mdEntryType();
        if (mdEntryType == null) {
            builder.append(", mdEntryType=").append(mdEntryTypeRaw());
        }
        else {
            builder.append(", mdEntryType=").append(mdEntryType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
