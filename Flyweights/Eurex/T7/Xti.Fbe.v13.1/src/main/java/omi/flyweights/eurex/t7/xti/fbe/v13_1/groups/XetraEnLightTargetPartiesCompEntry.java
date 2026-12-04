package omi.flyweights.eurex.t7.xti.fbe.v13_1.groups;

import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.TextView;

/**
 * One entry of Xetra En Light Target Parties Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class XetraEnLightTargetPartiesCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #targetPartyIdExecutingTrader()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_ID_EXECUTING_TRADER_OFFSET = 0;

    /**
     * Where {@link #targetPartyExecutingFirm()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_EXECUTING_FIRM_OFFSET = 4;

    /**
     * Where {@link #targetPartyExecutingTrader()} starts, from the entry's start.
     */
    public static final int TARGET_PARTY_EXECUTING_TRADER_OFFSET = 9;

    private final TextView targetPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView targetPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public XetraEnLightTargetPartiesCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("targetPartyIdExecutingTrader=").append(targetPartyIdExecutingTrader());
        builder.append(", targetPartyExecutingFirm=").append(targetPartyExecutingFirm());
        builder.append(", targetPartyExecutingTrader=").append(targetPartyExecutingTrader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
