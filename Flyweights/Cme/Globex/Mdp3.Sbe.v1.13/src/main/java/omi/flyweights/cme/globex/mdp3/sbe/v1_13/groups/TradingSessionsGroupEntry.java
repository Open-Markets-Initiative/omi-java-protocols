package omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Trading Sessions Group.
 *
 * <p>
 * Number of scheduled Trading Dates
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TradingSessionsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #tradeDate()} starts, from the entry's start.
     */
    public static final int TRADE_DATE_OFFSET = 0;

    /**
     * Where {@link #settlDate()} starts, from the entry's start.
     */
    public static final int SETTL_DATE_OFFSET = 2;

    /**
     * Where {@link #maturityDate()} starts, from the entry's start.
     */
    public static final int MATURITY_DATE_OFFSET = 4;

    /**
     * Where {@link #securityAltId()} starts, from the entry's start.
     */
    public static final int SECURITY_ALT_ID_OFFSET = 6;

    private final TextView securityAltIdView = new TextView(12, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TradingSessionsGroupEntry() {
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
     * Trade Session Date
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Settle (Value) Date corresponding to Trade Date
     *
     * @return the value
     */
    public int settlDate() {
        return Codec.getShortLE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Maturity Date
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Expanded instrument description. Will contain either ISIN or CUSIP
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityAltId() {
        return securityAltIdView.wrap(buffer, offset + SECURITY_ALT_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("tradeDate=").append(tradeDate());
        builder.append(", settlDate=").append(settlDate());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", securityAltId=").append(securityAltId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
