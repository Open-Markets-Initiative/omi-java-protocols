package omi.flyweights.eurex.t7.eti.fbe.v12_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.TextView;

/**
 * One entry of Smart Party Detail Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SmartPartyDetailGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #partyDetailExecutingUnit()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_EXECUTING_UNIT_OFFSET = 0;

    /**
     * Where {@link #partyDetailExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_EXECUTING_TRADER_OFFSET = 5;

    private final TextView partyDetailExecutingUnitView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyDetailExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SmartPartyDetailGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Party Detail Executing Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyDetailExecutingUnit() {
        return partyDetailExecutingUnitView.wrap(buffer, offset + PARTY_DETAIL_EXECUTING_UNIT_OFFSET);
    }

    /**
     * Party Detail Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyDetailExecutingTrader() {
        return partyDetailExecutingTraderView.wrap(buffer, offset + PARTY_DETAIL_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyDetailExecutingUnit=").append(partyDetailExecutingUnit());
        builder.append(", partyDetailExecutingTrader=").append(partyDetailExecutingTrader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
