package omi.flyweights.eurex.t7.eti.fbe.v10_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.enums.TradeAllocStatus;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v10_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Side Alloc Grp Bc Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SideAllocGrpBcCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #allocQty()} starts, from the entry's start.
     */
    public static final int ALLOC_QTY_OFFSET = 0;

    /**
     * The decimal places of {@link #allocQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ALLOC_QTY_DECIMALS = 4;

    /**
     * Where {@link #reversalApprovalTime()} starts, from the entry's start.
     */
    public static final int REVERSAL_APPROVAL_TIME_OFFSET = 8;

    /**
     * Where {@link #individualAllocId()} starts, from the entry's start.
     */
    public static final int INDIVIDUAL_ALLOC_ID_OFFSET = 16;

    /**
     * Where {@link #tesEnrichmentRuleId()} starts, from the entry's start.
     */
    public static final int TES_ENRICHMENT_RULE_ID_OFFSET = 20;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 24;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 29;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 35;

    /**
     * Where {@link #tradeAllocStatus()} starts, from the entry's start.
     */
    public static final int TRADE_ALLOC_STATUS_OFFSET = 36;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SideAllocGrpBcCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Alloc Qty
     *
     * @return the raw integer, the value times ten to the power of ALLOC_QTY_DECIMALS
     */
    public long allocQty() {
        return Codec.getLongLE(buffer, offset + ALLOC_QTY_OFFSET);
    }

    /**
     * Reversal Approval Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long reversalApprovalTime() {
        return Codec.getLongLE(buffer, offset + REVERSAL_APPROVAL_TIME_OFFSET);
    }

    /**
     * Individual Alloc Id
     *
     * @return the value
     */
    public long individualAllocId() {
        return Codec.getIntLE(buffer, offset + INDIVIDUAL_ALLOC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Tes Enrichment Rule Id
     *
     * @return the value
     */
    public long tesEnrichmentRuleId() {
        return Codec.getIntLE(buffer, offset + TES_ENRICHMENT_RULE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingTrader() {
        return partyExecutingTraderView.wrap(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade Alloc Status
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAllocStatusRaw()}
     */
    public TradeAllocStatus tradeAllocStatus() {
        return TradeAllocStatus.get(tradeAllocStatusRaw());
    }

    /**
     * Trade Alloc Status
     *
     * @return the value as it was sent
     */
    public short tradeAllocStatusRaw() {
        return (short) (buffer.getByte(offset + TRADE_ALLOC_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("allocQty=").append(allocQty());
        builder.append(", reversalApprovalTime=").append(reversalApprovalTime());
        builder.append(", individualAllocId=").append(individualAllocId());
        builder.append(", tesEnrichmentRuleId=").append(tesEnrichmentRuleId());
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TradeAllocStatus tradeAllocStatus = tradeAllocStatus();
        if (tradeAllocStatus == null) {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatusRaw());
        }
        else {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
