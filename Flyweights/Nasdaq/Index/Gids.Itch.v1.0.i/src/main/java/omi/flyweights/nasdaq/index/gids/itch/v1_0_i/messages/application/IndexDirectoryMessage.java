package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.DisseminationFlag;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.FinancialProductType;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.IndexSettlementType;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.IndexUsage;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.MarketCapSize;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.State;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Codec;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.DecodeException;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Flyweight;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.TextView;

/**
 * Represents the IndexDirectoryMessage message from the Gids protocol.
 *
 * <p>
 * Relays instrument level or reference data for Nasdaq and third party indexes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Directory Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 73;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #disseminationFlag()} starts, from the message's start.
     */
    public static final int DISSEMINATION_FLAG_OFFSET = 22;

    /**
     * Where {@link #financialProductType()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_TYPE_OFFSET = 23;

    /**
     * Where {@link #brand()} starts, from the message's start.
     */
    public static final int BRAND_OFFSET = 24;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 26;

    /**
     * Where {@link #strategy()} starts, from the message's start.
     */
    public static final int STRATEGY_OFFSET = 29;

    /**
     * Where {@link #assetType()} starts, from the message's start.
     */
    public static final int ASSET_TYPE_OFFSET = 32;

    /**
     * Where {@link #marketCapSize()} starts, from the message's start.
     */
    public static final int MARKET_CAP_SIZE_OFFSET = 34;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 35;

    /**
     * Where {@link #geography()} starts, from the message's start.
     */
    public static final int GEOGRAPHY_OFFSET = 38;

    /**
     * Where {@link #indexSettlementType()} starts, from the message's start.
     */
    public static final int INDEX_SETTLEMENT_TYPE_OFFSET = 42;

    /**
     * Where {@link #indexCalculationMethod()} starts, from the message's start.
     */
    public static final int INDEX_CALCULATION_METHOD_OFFSET = 43;

    /**
     * Where {@link #state()} starts, from the message's start.
     */
    public static final int STATE_OFFSET = 46;

    /**
     * Where {@link #indexUsage()} starts, from the message's start.
     */
    public static final int INDEX_USAGE_OFFSET = 47;

    /**
     * Where {@link #schedule()} starts, from the message's start.
     */
    public static final int SCHEDULE_OFFSET = 48;

    /**
     * Where {@link #frequency()} starts, from the message's start.
     */
    public static final int FREQUENCY_OFFSET = 51;

    /**
     * Where {@link #numberOfIssueParticipationMessages()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUE_PARTICIPATION_MESSAGES_OFFSET = 55;

    /**
     * Where {@link #baseValue()} starts, from the message's start.
     */
    public static final int BASE_VALUE_OFFSET = 59;

    /**
     * The decimal places of {@link #baseValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BASE_VALUE_DECIMALS = 11;

    /**
     * Where {@link #baseDate()} starts, from the message's start.
     */
    public static final int BASE_DATE_OFFSET = 67;

    /**
     * Where {@link #nameLength()} starts, from the message's start.
     */
    public static final int NAME_LENGTH_OFFSET = 71;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 73;

    private final TextView instrumentIdView = new TextView(18, (byte) ' ', false, true);

    private final TextView brandView = new TextView(2, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(3, (byte) ' ', false, true);

    private final TextView strategyView = new TextView(3, (byte) ' ', false, true);

    private final TextView assetTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView geographyView = new TextView(4, (byte) ' ', false, true);

    private final TextView indexCalculationMethodView = new TextView(3, (byte) ' ', false, true);

    private final TextView scheduleView = new TextView(3, (byte) ' ', false, true);

    private final TextView frequencyView = new TextView(4, (byte) ' ', false, true);

    private final TextView instrumentNameView = new TextView(0, (byte) ' ', false, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexDirectoryMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it, and {@link #instrumentName()}.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when {@link #nameLength()} states a width no payload has
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        long stated = nameLength();
        if (stated < 0 || stated + 0 < 0) {
            throw new DecodeException("Index Directory Message states a Instrument Name of " + stated + " bytes");
        }
        length += stated + 0;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Reflects nanosecond portion of timestamp.
     *
     * @return the value
     */
    public int nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * The instrument identifier for the Index.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentId() {
        return instrumentIdView.wrap(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Flag to indicate if the index detail messages will be disseminated via GIDS 2.0 for the Instrument ID during the current system date.
     *
     * @return the value, or null when the protocol declares none for {@link #disseminationFlagRaw()}
     */
    public DisseminationFlag disseminationFlag() {
        return DisseminationFlag.get(disseminationFlagRaw());
    }

    /**
     * Flag to indicate if the index detail messages will be disseminated via GIDS 2.0 for the Instrument ID during the current system date.
     *
     * @return the value as it was sent
     */
    public char disseminationFlagRaw() {
        return (char) (buffer.getByte(offset + DISSEMINATION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductTypeRaw()}
     */
    public FinancialProductType financialProductType() {
        return FinancialProductType.get(financialProductTypeRaw());
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value as it was sent
     */
    public char financialProductTypeRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brand() {
        return brandView.wrap(buffer, offset + BRAND_OFFSET);
    }

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brandRaw() {
        return (Codec.getShortBE(buffer, offset + BRAND_OFFSET) & 0xFFFFL);
    }

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SERIES_OFFSET);
    }

    /**
     * The Index strategy for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategy() {
        return strategyView.wrap(buffer, offset + STRATEGY_OFFSET);
    }

    /**
     * The Index strategy for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long strategyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + STRATEGY_OFFSET);
    }

    /**
     * The primary asset class for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView assetType() {
        return assetTypeView.wrap(buffer, offset + ASSET_TYPE_OFFSET);
    }

    /**
     * The primary asset class for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long assetTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ASSET_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * The Index market capitalization size for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCapSizeRaw()}
     */
    public MarketCapSize marketCapSize() {
        return MarketCapSize.get(marketCapSizeRaw());
    }

    /**
     * The Index market capitalization size for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value as it was sent
     */
    public char marketCapSizeRaw() {
        return (char) (buffer.getByte(offset + MARKET_CAP_SIZE_OFFSET) & 0xFF);
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Denotes the Index Geography code associated with the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView geography() {
        return geographyView.wrap(buffer, offset + GEOGRAPHY_OFFSET);
    }

    /**
     * Denotes the Index Geography code associated with the Instrument ID. Refer to Appendix A for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long geographyRaw() {
        return (Codec.getIntBE(buffer, offset + GEOGRAPHY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Denotes the Index Settlement Type. Populated for Index Settlement Symbols only.
     *
     * @return the value, or null when the protocol declares none for {@link #indexSettlementTypeRaw()}
     */
    public IndexSettlementType indexSettlementType() {
        return IndexSettlementType.get(indexSettlementTypeRaw());
    }

    /**
     * Denotes the Index Settlement Type. Populated for Index Settlement Symbols only.
     *
     * @return the value as it was sent
     */
    public char indexSettlementTypeRaw() {
        return (char) (buffer.getByte(offset + INDEX_SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Index Calculation Method code associated with the Instrument ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexCalculationMethod() {
        return indexCalculationMethodView.wrap(buffer, offset + INDEX_CALCULATION_METHOD_OFFSET);
    }

    /**
     * Denotes the Index Calculation Method code associated with the Instrument ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexCalculationMethodRaw() {
        return Codec.getUnsigned3BE(buffer, offset + INDEX_CALCULATION_METHOD_OFFSET);
    }

    /**
     * Denotes the current Index state associated with the Instrument ID.
     *
     * @return the value, or null when the protocol declares none for {@link #stateRaw()}
     */
    public State state() {
        return State.get(stateRaw());
    }

    /**
     * Denotes the current Index state associated with the Instrument ID.
     *
     * @return the value as it was sent
     */
    public char stateRaw() {
        return (char) (buffer.getByte(offset + STATE_OFFSET) & 0xFF);
    }

    /**
     * Denotes the current Index usage code associated with the Instrument ID.
     *
     * @return the value, or null when the protocol declares none for {@link #indexUsageRaw()}
     */
    public IndexUsage indexUsage() {
        return IndexUsage.get(indexUsageRaw());
    }

    /**
     * Denotes the current Index usage code associated with the Instrument ID.
     *
     * @return the value as it was sent
     */
    public char indexUsageRaw() {
        return (char) (buffer.getByte(offset + INDEX_USAGE_OFFSET) & 0xFF);
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView schedule() {
        return scheduleView.wrap(buffer, offset + SCHEDULE_OFFSET);
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long scheduleRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SCHEDULE_OFFSET);
    }

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView frequency() {
        return frequencyView.wrap(buffer, offset + FREQUENCY_OFFSET);
    }

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long frequencyRaw() {
        return (Codec.getIntBE(buffer, offset + FREQUENCY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Reflects the number of Issue Participation messages associated with the given Index Instrument ID; zero if not supported.
     *
     * @return the value
     */
    public int numberOfIssueParticipationMessages() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_ISSUE_PARTICIPATION_MESSAGES_OFFSET);
    }

    /**
     * Index value at inception.
     *
     * @return the raw integer, the value times ten to the power of BASE_VALUE_DECIMALS
     */
    public long baseValue() {
        return Codec.getLongBE(buffer, offset + BASE_VALUE_OFFSET);
    }

    /**
     * Inception date of the index.
     *
     * @return the value
     */
    public long baseDate() {
        return Codec.getIntBE(buffer, offset + BASE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of bytes for the Instrument Name field to follow.
     *
     * @return the value
     */
    public short nameLength() {
        return Codec.getShortBE(buffer, offset + NAME_LENGTH_OFFSET);
    }

    /**
     * The Instrument Name or Index Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET, byteLength() - INSTRUMENT_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", instrumentId=").append(instrumentId());
        DisseminationFlag disseminationFlag = disseminationFlag();
        if (disseminationFlag == null) {
            builder.append(", disseminationFlag=").append(disseminationFlagRaw());
        }
        else {
            builder.append(", disseminationFlag=").append(disseminationFlag.name());
        }
        FinancialProductType financialProductType = financialProductType();
        if (financialProductType == null) {
            builder.append(", financialProductType=").append(financialProductTypeRaw());
        }
        else {
            builder.append(", financialProductType=").append(financialProductType.name());
        }
        builder.append(", brand=").append(brand());
        builder.append(", series=").append(series());
        builder.append(", strategy=").append(strategy());
        builder.append(", assetType=").append(assetType());
        MarketCapSize marketCapSize = marketCapSize();
        if (marketCapSize == null) {
            builder.append(", marketCapSize=").append(marketCapSizeRaw());
        }
        else {
            builder.append(", marketCapSize=").append(marketCapSize.name());
        }
        builder.append(", currency=").append(currency());
        builder.append(", geography=").append(geography());
        IndexSettlementType indexSettlementType = indexSettlementType();
        if (indexSettlementType == null) {
            builder.append(", indexSettlementType=").append(indexSettlementTypeRaw());
        }
        else {
            builder.append(", indexSettlementType=").append(indexSettlementType.name());
        }
        builder.append(", indexCalculationMethod=").append(indexCalculationMethod());
        State state = state();
        if (state == null) {
            builder.append(", state=").append(stateRaw());
        }
        else {
            builder.append(", state=").append(state.name());
        }
        IndexUsage indexUsage = indexUsage();
        if (indexUsage == null) {
            builder.append(", indexUsage=").append(indexUsageRaw());
        }
        else {
            builder.append(", indexUsage=").append(indexUsage.name());
        }
        builder.append(", schedule=").append(schedule());
        builder.append(", frequency=").append(frequency());
        builder.append(", numberOfIssueParticipationMessages=").append(numberOfIssueParticipationMessages());
        builder.append(", baseValue=").append(baseValue());
        builder.append(", baseDate=").append(baseDate());
        builder.append(", nameLength=").append(nameLength());
        builder.append(", instrumentName=").append(instrumentName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
