package omi.flyweights.eurex.t7.eti.fbe.v14_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.PartyDetailRoleQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.PartyDetailStatus;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Party Details Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PartyDetailsGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #partyDetailIdExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_ID_EXECUTING_TRADER_OFFSET = 0;

    /**
     * Where {@link #partyIdSponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET = 4;

    /**
     * Where {@link #partyDetailExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_EXECUTING_TRADER_OFFSET = 8;

    /**
     * Where {@link #partyDetailRoleQualifier()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_ROLE_QUALIFIER_OFFSET = 14;

    /**
     * Where {@link #partyDetailStatus()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_STATUS_OFFSET = 15;

    /**
     * Where {@link #partyDetailDeskId()} starts, from the entry's start.
     */
    public static final int PARTY_DETAIL_DESK_ID_OFFSET = 16;

    /**
     * Where {@link #partySponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_SPONSORED_ACCESS_UNIT_OFFSET = 19;

    private final TextView partyDetailExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView partyDetailDeskIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView partySponsoredAccessUnitView = new TextView(30, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PartyDetailsGrpCompEntry() {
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
     * Party Detail Id Executing Trader
     *
     * @return the value
     */
    public long partyDetailIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + PARTY_DETAIL_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Sponsored Access Unit
     *
     * @return the value
     */
    public long partyIdSponsoredAccessUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET) & 0xFFFFFFFFL;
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
     * Party Detail Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyDetailExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_DETAIL_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Detail Role Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #partyDetailRoleQualifierRaw()}
     */
    public PartyDetailRoleQualifier partyDetailRoleQualifier() {
        return PartyDetailRoleQualifier.get(partyDetailRoleQualifierRaw());
    }

    /**
     * Party Detail Role Qualifier
     *
     * @return the value as it was sent
     */
    public short partyDetailRoleQualifierRaw() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_ROLE_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Party Detail Status
     *
     * @return the value, or null when the protocol declares none for {@link #partyDetailStatusRaw()}
     */
    public PartyDetailStatus partyDetailStatus() {
        return PartyDetailStatus.get(partyDetailStatusRaw());
    }

    /**
     * Party Detail Status
     *
     * @return the value as it was sent
     */
    public short partyDetailStatusRaw() {
        return (short) (buffer.getByte(offset + PARTY_DETAIL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Party Detail Desk Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyDetailDeskId() {
        return partyDetailDeskIdView.wrap(buffer, offset + PARTY_DETAIL_DESK_ID_OFFSET);
    }

    /**
     * Party Detail Desk Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyDetailDeskIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PARTY_DETAIL_DESK_ID_OFFSET);
    }

    /**
     * Party Sponsored Access Unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partySponsoredAccessUnit() {
        return partySponsoredAccessUnitView.wrap(buffer, offset + PARTY_SPONSORED_ACCESS_UNIT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyDetailIdExecutingTrader=").append(partyDetailIdExecutingTrader());
        builder.append(", partyIdSponsoredAccessUnit=").append(partyIdSponsoredAccessUnit());
        builder.append(", partyDetailExecutingTrader=").append(partyDetailExecutingTrader());
        PartyDetailRoleQualifier partyDetailRoleQualifier = partyDetailRoleQualifier();
        if (partyDetailRoleQualifier == null) {
            builder.append(", partyDetailRoleQualifier=").append(partyDetailRoleQualifierRaw());
        }
        else {
            builder.append(", partyDetailRoleQualifier=").append(partyDetailRoleQualifier.name());
        }
        PartyDetailStatus partyDetailStatus = partyDetailStatus();
        if (partyDetailStatus == null) {
            builder.append(", partyDetailStatus=").append(partyDetailStatusRaw());
        }
        else {
            builder.append(", partyDetailStatus=").append(partyDetailStatus.name());
        }
        builder.append(", partyDetailDeskId=").append(partyDetailDeskId());
        builder.append(", partySponsoredAccessUnit=").append(partySponsoredAccessUnit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
