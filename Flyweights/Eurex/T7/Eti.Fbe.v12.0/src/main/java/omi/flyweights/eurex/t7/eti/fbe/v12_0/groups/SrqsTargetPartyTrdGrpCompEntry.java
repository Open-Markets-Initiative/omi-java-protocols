package omi.flyweights.eurex.t7.eti.fbe.v12_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Srqs Target Party Trd Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SrqsTargetPartyTrdGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #sideLastQty()} starts, from the entry's start.
     */
    public static final int SIDE_LAST_QTY_OFFSET = 0;

    /**
     * The decimal places of {@link #sideLastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int SIDE_LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #quoteId()} starts, from the entry's start.
     */
    public static final int QUOTE_ID_OFFSET = 8;

    /**
     * Where {@link #targetPartyIdExecutingTrader()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET = 16;

    /**
     * Where {@link #targetPartyExecutingFirm()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_EXECUTING_FIRM_OFFSET = 20;

    /**
     * Where {@link #targetPartyExecutingTrader()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_EXECUTING_TRADER_OFFSET = 25;

    /**
     * Where {@link #targetPartyEnteringTrader()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_ENTERING_TRADER_OFFSET = 31;

    private final TextView targetPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView targetPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView targetPartyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SrqsTargetPartyTrdGrpCompEntry() {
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
     * Side Last Qty
     *
     * @return the raw integer, the value times ten to the power of SIDE_LAST_QTY_DECIMALS
     */
    public long sideLastQty() {
        return Codec.getLongLE(buffer, offset + SIDE_LAST_QTY_OFFSET);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Target Party Id Executing Trader
     *
     * @return the value
     */
    public long targetPartyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Target Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyExecutingFirm() {
        return targetPartyExecutingFirmView.wrap(buffer, offset + TARGET_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Target Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TARGET_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Target Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyExecutingTrader() {
        return targetPartyExecutingTraderView.wrap(buffer, offset + TARGET_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Target Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TARGET_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Target Party Entering Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetPartyEnteringTrader() {
        return targetPartyEnteringTraderView.wrap(buffer, offset + TARGET_PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Target Party Entering Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetPartyEnteringTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + TARGET_PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("sideLastQty=").append(sideLastQty());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", targetPartyIdExecutingTrader=").append(targetPartyIdExecutingTrader());
        builder.append(", targetPartyExecutingFirm=").append(targetPartyExecutingFirm());
        builder.append(", targetPartyExecutingTrader=").append(targetPartyExecutingTrader());
        builder.append(", targetPartyEnteringTrader=").append(targetPartyEnteringTrader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
