package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.IoiQualityIndication;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.IoiQuantity;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.IoiSide;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.IoiTransactionType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.TextView;

/**
 * Represents the WaveForLiquidityMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * WaveForLiquidityMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WaveForLiquidityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wave For Liquidity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #ioiId()} starts, from the message's start.
     */
    public static final int IOI_ID_OFFSET = 20;

    /**
     * Where {@link #ioiTransactionType()} starts, from the message's start.
     */
    public static final int IOI_TRANSACTION_TYPE_OFFSET = 28;

    /**
     * Where {@link #originalIoiid()} starts, from the message's start.
     */
    public static final int ORIGINAL_IOIID_OFFSET = 29;

    /**
     * Where {@link #targetCounterparties()} starts, from the message's start.
     */
    public static final int TARGET_COUNTERPARTIES_OFFSET = 37;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 39;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 43;

    /**
     * Where {@link #ioiSide()} starts, from the message's start.
     */
    public static final int IOI_SIDE_OFFSET = 44;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 45;

    /**
     * Where {@link #ioiQuantity()} starts, from the message's start.
     */
    public static final int IOI_QUANTITY_OFFSET = 53;

    /**
     * Where {@link #ioiQualityIndication()} starts, from the message's start.
     */
    public static final int IOI_QUALITY_INDICATION_OFFSET = 54;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WaveForLiquidityMessage() {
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
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * iOIID
     *
     * @return the value
     */
    public long ioiId() {
        return Codec.getLongLE(buffer, offset + IOI_ID_OFFSET);
    }

    /**
     * iOITransactionType
     *
     * @return the value, or null when the protocol declares none for {@link #ioiTransactionTypeRaw()}
     */
    public IoiTransactionType ioiTransactionType() {
        return IoiTransactionType.get(ioiTransactionTypeRaw());
    }

    /**
     * iOITransactionType
     *
     * @return the value as it was sent
     */
    public short ioiTransactionTypeRaw() {
        return (short) (buffer.getByte(offset + IOI_TRANSACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * originalIOIID
     *
     * @return the value
     */
    public long originalIoiid() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_IOIID_OFFSET);
    }

    /**
     * TargetCounterparties_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short targetCounterparties() {
        return Codec.getShortLE(buffer, offset + TARGET_COUNTERPARTIES_OFFSET);
    }

    /**
     * EuronextDataDriven
     *
     * @return bit 0 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesEuronextDataDriven() {
        return (targetCounterparties() & 1L) != 0L;
    }

    /**
     * InterestLists
     *
     * @return bit 1 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesInterestLists() {
        return ((targetCounterparties() >>> 1) & 1L) != 0L;
    }

    /**
     * Holdings
     *
     * @return bit 2 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesHoldings() {
        return ((targetCounterparties() >>> 2) & 1L) != 0L;
    }

    /**
     * BuySide
     *
     * @return bit 3 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesBuySide() {
        return ((targetCounterparties() >>> 3) & 1L) != 0L;
    }

    /**
     * SellSide
     *
     * @return bit 4 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesSellSide() {
        return ((targetCounterparties() >>> 4) & 1L) != 0L;
    }

    /**
     * QualityOfSellSideCounterparty
     *
     * @return bit 5 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesQualityOfSellSideCounterparty() {
        return ((targetCounterparties() >>> 5) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistAMS
     *
     * @return bit 6 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesLocalCommunityOfSpecialistAms() {
        return ((targetCounterparties() >>> 6) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistPAR
     *
     * @return bit 7 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesLocalCommunityOfSpecialistPar() {
        return ((targetCounterparties() >>> 7) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistBRU
     *
     * @return bit 8 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesLocalCommunityOfSpecialistBru() {
        return ((targetCounterparties() >>> 8) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistLIS
     *
     * @return bit 9 of {@link #targetCounterparties()}
     */
    public boolean targetCounterpartiesLocalCommunityOfSpecialistLis() {
        return ((targetCounterparties() >>> 9) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 10 through 15 of {@link #targetCounterparties()}
     */
    public int targetCounterpartiesReserved11To() {
        return (int) ((targetCounterparties() >>> 10) & 0x3FL);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * iOISide
     *
     * @return the value, or null when the protocol declares none for {@link #ioiSideRaw()}
     */
    public IoiSide ioiSide() {
        return IoiSide.get(ioiSideRaw());
    }

    /**
     * iOISide
     *
     * @return the value as it was sent
     */
    public short ioiSideRaw() {
        return (short) (buffer.getByte(offset + IOI_SIDE_OFFSET) & 0xFF);
    }

    /**
     * orderQuantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQuantity() {
        return Codec.getLongLE(buffer, offset + ORDER_QUANTITY_OFFSET);
    }

    /**
     * iOIQuantity
     *
     * @return the value, or null when the protocol declares none for {@link #ioiQuantityRaw()}
     */
    public IoiQuantity ioiQuantity() {
        return IoiQuantity.get(ioiQuantityRaw());
    }

    /**
     * iOIQuantity
     *
     * @return the value as it was sent
     */
    public short ioiQuantityRaw() {
        return (short) (buffer.getByte(offset + IOI_QUANTITY_OFFSET) & 0xFF);
    }

    /**
     * iOIQualityIndication
     *
     * @return the value, or null when the protocol declares none for {@link #ioiQualityIndicationRaw()}
     */
    public IoiQualityIndication ioiQualityIndication() {
        return IoiQualityIndication.get(ioiQualityIndicationRaw());
    }

    /**
     * iOIQualityIndication
     *
     * @return the value as it was sent
     */
    public short ioiQualityIndicationRaw() {
        return (short) (buffer.getByte(offset + IOI_QUALITY_INDICATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", ioiId=").append(ioiId());
        IoiTransactionType ioiTransactionType = ioiTransactionType();
        if (ioiTransactionType == null) {
            builder.append(", ioiTransactionType=").append(ioiTransactionTypeRaw());
        }
        else {
            builder.append(", ioiTransactionType=").append(ioiTransactionType.name());
        }
        builder.append(", originalIoiid=").append(originalIoiid());
        builder.append(", targetCounterparties=").append(targetCounterparties());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        IoiSide ioiSide = ioiSide();
        if (ioiSide == null) {
            builder.append(", ioiSide=").append(ioiSideRaw());
        }
        else {
            builder.append(", ioiSide=").append(ioiSide.name());
        }
        builder.append(", orderQuantity=").append(Long.toUnsignedString(orderQuantity()));
        IoiQuantity ioiQuantity = ioiQuantity();
        if (ioiQuantity == null) {
            builder.append(", ioiQuantity=").append(ioiQuantityRaw());
        }
        else {
            builder.append(", ioiQuantity=").append(ioiQuantity.name());
        }
        IoiQualityIndication ioiQualityIndication = ioiQualityIndication();
        if (ioiQualityIndication == null) {
            builder.append(", ioiQualityIndication=").append(ioiQualityIndicationRaw());
        }
        else {
            builder.append(", ioiQualityIndication=").append(ioiQualityIndication.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
