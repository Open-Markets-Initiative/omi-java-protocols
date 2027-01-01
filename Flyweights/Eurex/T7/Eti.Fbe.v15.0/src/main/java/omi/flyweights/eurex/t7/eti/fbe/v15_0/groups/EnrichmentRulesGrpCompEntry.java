package omi.flyweights.eurex.t7.eti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PartyIdOriginationMarket;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.TextView;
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
    public static final int BYTE_LENGTH = 104;

    /**
     * Where {@link #partyIdSponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_ID_SPONSORED_ACCESS_UNIT_OFFSET = 0;

    /**
     * Where {@link #enrichmentRuleId()} starts, from the entry's start.
     */
    public static final int ENRICHMENT_RULE_ID_OFFSET = 4;

    /**
     * Where {@link #partyIdOriginationMarket()} starts, from the entry's start.
     */
    public static final int PARTY_ID_ORIGINATION_MARKET_OFFSET = 6;

    /**
     * Where {@link #account()} starts, from the entry's start.
     */
    public static final int ACCOUNT_OFFSET = 7;

    /**
     * Where {@link #positionEffect()} starts, from the entry's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 9;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 10;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 15;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the entry's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 22;

    /**
     * Where {@link #partySponsoredAccessUnit()} starts, from the entry's start.
     */
    public static final int PARTY_SPONSORED_ACCESS_UNIT_OFFSET = 31;

    /**
     * Where {@link #freeText1()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 61;

    /**
     * Where {@link #freeText2()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 73;

    /**
     * Where {@link #freeText3()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 85;

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partySponsoredAccessUnitView = new TextView(30, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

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
     * Party Id Origination Market
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdOriginationMarketRaw()}
     */
    public PartyIdOriginationMarket partyIdOriginationMarket() {
        return PartyIdOriginationMarket.get(partyIdOriginationMarketRaw());
    }

    /**
     * Party Id Origination Market
     *
     * @return the value as it was sent
     */
    public short partyIdOriginationMarketRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_ORIGINATION_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountRaw() {
        return (Codec.getShortBE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFL);
    }

    /**
     * Position Effect
     *
     * @return the value, or null when the protocol declares none for {@link #positionEffectRaw()}
     */
    public PositionEffect positionEffect() {
        return PositionEffect.get(positionEffectRaw());
    }

    /**
     * Position Effect
     *
     * @return the value as it was sent
     */
    public char positionEffectRaw() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdTakeUpTradingFirm() {
        return partyIdTakeUpTradingFirmView.wrap(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdTakeUpTradingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdOrderOriginationFirm() {
        return partyIdOrderOriginationFirmView.wrap(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdOrderOriginationFirmRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Beneficiary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdBeneficiary() {
        return partyIdBeneficiaryView.wrap(buffer, offset + PARTY_ID_BENEFICIARY_OFFSET);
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
     * Free Text 3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText3() {
        return freeText3View.wrap(buffer, offset + FREE_TEXT_3_OFFSET);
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
        PartyIdOriginationMarket partyIdOriginationMarket = partyIdOriginationMarket();
        if (partyIdOriginationMarket == null) {
            builder.append(", partyIdOriginationMarket=").append(partyIdOriginationMarketRaw());
        }
        else {
            builder.append(", partyIdOriginationMarket=").append(partyIdOriginationMarket.name());
        }
        builder.append(", account=").append(account());
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        builder.append(", partyIdOrderOriginationFirm=").append(partyIdOrderOriginationFirm());
        builder.append(", partyIdBeneficiary=").append(partyIdBeneficiary());
        builder.append(", partySponsoredAccessUnit=").append(partySponsoredAccessUnit());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
