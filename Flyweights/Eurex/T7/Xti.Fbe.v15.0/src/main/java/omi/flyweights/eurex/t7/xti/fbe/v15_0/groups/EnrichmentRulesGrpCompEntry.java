package omi.flyweights.eurex.t7.xti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v15_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Enrichment Rules Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class EnrichmentRulesGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #partyIdSponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET = 0;

    /**
     * Where {@link #enrichmentRuleId()} starts, from the entry's start.
     */
    public static final int ENRICHMENT_RULE_ID_OFFSET = 4;

    /**
     * Where {@link #partySponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_SPONSORED_ACCESS_UNIT_OFFSET = 6;

    /**
     * Where {@link #freeText1()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 36;

    /**
     * Where {@link #freeText2()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 48;

    /**
     * Where {@link #freeText4()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 60;

    private final TextView partySponsoredAccessUnitView = new TextView(30, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public EnrichmentRulesGrpCompEntry() {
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
     * Party Id Sponsored Access Unit
     *
     * @return the value
     */
    public long partyIdSponsoredAccessUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Enrichment Rule Id
     *
     * @return the value
     */
    public int enrichmentRuleId() {
        return Codec.getShortLE(buffer, offset + ENRICHMENT_RULE_ID_OFFSET) & 0xFFFF;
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
     * Free Text 1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText1() {
        return freeText1View.wrap(buffer, offset + FREE_TEXT_1_OFFSET);
    }

    /**
     * Free Text 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText2() {
        return freeText2View.wrap(buffer, offset + FREE_TEXT_2_OFFSET);
    }

    /**
     * Free Text 4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText4() {
        return freeText4View.wrap(buffer, offset + FREE_TEXT_4_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partyIdSponsoredAccessUnit=").append(partyIdSponsoredAccessUnit());
        builder.append(", enrichmentRuleId=").append(enrichmentRuleId());
        builder.append(", partySponsoredAccessUnit=").append(partySponsoredAccessUnit());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
