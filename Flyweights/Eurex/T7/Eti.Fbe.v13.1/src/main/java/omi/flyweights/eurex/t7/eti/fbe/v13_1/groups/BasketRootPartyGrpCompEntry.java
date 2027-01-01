package omi.flyweights.eurex.t7.eti.fbe.v13_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v13_1.enums.RootPartySubIdType;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Basket Root Party Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BasketRootPartyGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #rootPartySubIdType()} starts, from the entry's start.
     */
    public static final int ROOT_PARTY_SUB_ID_TYPE_OFFSET = 0;

    /**
     * Where {@link #rootPartyContraFirm()} starts, from the entry's start.
     */
    public static final int ROOT_PARTY_CONTRA_FIRM_OFFSET = 2;

    /**
     * Where {@link #rootPartyContraTrader()} starts, from the entry's start.
     */
    public static final int ROOT_PARTY_CONTRA_TRADER_OFFSET = 7;

    /**
     * Where {@link #basketSideTradeReportId()} starts, from the entry's start.
     */
    public static final int BASKET_SIDE_TRADE_REPORT_ID_OFFSET = 13;

    private final TextView rootPartyContraFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyContraTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView basketSideTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BasketRootPartyGrpCompEntry() {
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
     * Root Party Sub Id Type
     *
     * @return the value, or null when the protocol declares none for {@link #rootPartySubIdTypeRaw()}
     */
    public RootPartySubIdType rootPartySubIdType() {
        return RootPartySubIdType.get(rootPartySubIdTypeRaw());
    }

    /**
     * Root Party Sub Id Type
     *
     * @return the value as it was sent
     */
    public int rootPartySubIdTypeRaw() {
        return Codec.getShortLE(buffer, offset + ROOT_PARTY_SUB_ID_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Root Party Contra Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraFirm() {
        return rootPartyContraFirmView.wrap(buffer, offset + ROOT_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraTrader() {
        return rootPartyContraTraderView.wrap(buffer, offset + ROOT_PARTY_CONTRA_TRADER_OFFSET);
    }

    /**
     * Root Party Contra Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_PARTY_CONTRA_TRADER_OFFSET);
    }

    /**
     * Basket Side Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketSideTradeReportId() {
        return basketSideTradeReportIdView.wrap(buffer, offset + BASKET_SIDE_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        RootPartySubIdType rootPartySubIdType = rootPartySubIdType();
        if (rootPartySubIdType == null) {
            builder.append("rootPartySubIdType=").append(rootPartySubIdTypeRaw());
        }
        else {
            builder.append("rootPartySubIdType=").append(rootPartySubIdType.name());
        }
        builder.append(", rootPartyContraFirm=").append(rootPartyContraFirm());
        builder.append(", rootPartyContraTrader=").append(rootPartyContraTrader());
        builder.append(", basketSideTradeReportId=").append(basketSideTradeReportId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
