package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the IndexSummary message from the SnapshotFullDepth protocol.
 *
 * <p>
 * The index summary message provides a summary of the data calculated in a stock index for a given day
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexSummary extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Summary";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 77;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #openingIndexValue()} starts, from the message's start.
     */
    public static final int OPENING_INDEX_VALUE_OFFSET = 4;

    /**
     * The decimal places of {@link #openingIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_INDEX_VALUE_DECIMALS = 8;

    /**
     * Where {@link #sessionLow()} starts, from the message's start.
     */
    public static final int SESSION_LOW_OFFSET = 12;

    /**
     * The decimal places of {@link #sessionLow()}: its raw integer is the value times ten to this power.
     */
    public static final int SESSION_LOW_DECIMALS = 8;

    /**
     * Where {@link #sessionHigh()} starts, from the message's start.
     */
    public static final int SESSION_HIGH_OFFSET = 20;

    /**
     * The decimal places of {@link #sessionHigh()}: its raw integer is the value times ten to this power.
     */
    public static final int SESSION_HIGH_DECIMALS = 8;

    /**
     * Where {@link #closingIndexValue()} starts, from the message's start.
     */
    public static final int CLOSING_INDEX_VALUE_OFFSET = 28;

    /**
     * The decimal places of {@link #closingIndexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_INDEX_VALUE_DECIMALS = 8;

    /**
     * Where {@link #presenceFlagsIndexSummaryPresenceFlags()} starts, from the message's start.
     */
    public static final int PRESENCE_FLAGS_INDEX_SUMMARY_PRESENCE_FLAGS_OFFSET = 36;

    /**
     * Where {@link #sessionAvg()} starts, from the message's start.
     */
    public static final int SESSION_AVG_OFFSET = 37;

    /**
     * The decimal places of {@link #sessionAvg()}: its raw integer is the value times ten to this power.
     */
    public static final int SESSION_AVG_DECIMALS = 8;

    /**
     * Where {@link #pctChangeIndexValPrevSession()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_SESSION_OFFSET = 45;

    /**
     * The decimal places of {@link #pctChangeIndexValPrevSession()}: its raw integer is the value times ten to this power.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_SESSION_DECIMALS = 8;

    /**
     * Where {@link #pctChangeIndexValPrevYear()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_YEAR_OFFSET = 53;

    /**
     * The decimal places of {@link #pctChangeIndexValPrevYear()}: its raw integer is the value times ten to this power.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_YEAR_DECIMALS = 8;

    /**
     * Where {@link #closingCapitalisationPortfolio()} starts, from the message's start.
     */
    public static final int CLOSING_CAPITALISATION_PORTFOLIO_OFFSET = 61;

    /**
     * The decimal places of {@link #closingCapitalisationPortfolio()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_CAPITALISATION_PORTFOLIO_DECIMALS = 2;

    /**
     * Where {@link #indIndexOpeningPortfolio()} starts, from the message's start.
     */
    public static final int IND_INDEX_OPENING_PORTFOLIO_OFFSET = 69;

    /**
     * The decimal places of {@link #indIndexOpeningPortfolio()}: its raw integer is the value times ten to this power.
     */
    public static final int IND_INDEX_OPENING_PORTFOLIO_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexSummary() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Opening index value
     *
     * @return the raw integer, the value times ten to the power of OPENING_INDEX_VALUE_DECIMALS
     */
    public long openingIndexValue() {
        return Codec.getLongLE(buffer, offset + OPENING_INDEX_VALUE_OFFSET);
    }

    /**
     * Lowest value of the day
     *
     * @return the raw integer, the value times ten to the power of SESSION_LOW_DECIMALS
     */
    public long sessionLow() {
        return Codec.getLongLE(buffer, offset + SESSION_LOW_OFFSET);
    }

    /**
     * Highest value of the day
     *
     * @return the raw integer, the value times ten to the power of SESSION_HIGH_DECIMALS
     */
    public long sessionHigh() {
        return Codec.getLongLE(buffer, offset + SESSION_HIGH_OFFSET);
    }

    /**
     * Closing index value
     *
     * @return the raw integer, the value times ten to the power of CLOSING_INDEX_VALUE_DECIMALS
     */
    public long closingIndexValue() {
        return Codec.getLongLE(buffer, offset + CLOSING_INDEX_VALUE_OFFSET);
    }

    /**
     * Indicates presence of values within IndexSummary fields
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte presenceFlagsIndexSummaryPresenceFlags() {
        return buffer.getByte(offset + PRESENCE_FLAGS_INDEX_SUMMARY_PRESENCE_FLAGS_OFFSET);
    }

    /**
     * Has Session Avg
     *
     * @return bit 0 of {@link #presenceFlagsIndexSummaryPresenceFlags()}
     */
    public boolean presenceFlagsIndexSummaryPresenceFlagsHasSessionAvg() {
        return (presenceFlagsIndexSummaryPresenceFlags() & 1L) != 0L;
    }

    /**
     * Reserved 17 Index Summary Presence Flags
     *
     * @return bits 1 through 7 of {@link #presenceFlagsIndexSummaryPresenceFlags()}
     */
    public int presenceFlagsIndexSummaryPresenceFlagsReserved17IndexSummaryPresenceFlags() {
        return (int) ((presenceFlagsIndexSummaryPresenceFlags() >>> 1) & 0x7FL);
    }

    /**
     * Average value of the day
     *
     * @return the raw integer, the value times ten to the power of SESSION_AVG_DECIMALS
     */
    public long sessionAvg() {
        return Codec.getLongLE(buffer, offset + SESSION_AVG_OFFSET);
    }

    /**
     * Percentage change of the index value in relation to the value of the closing index from the previous session
     *
     * @return the raw integer, the value times ten to the power of PCT_CHANGE_INDEX_VAL_PREV_SESSION_DECIMALS
     */
    public long pctChangeIndexValPrevSession() {
        return Codec.getLongLE(buffer, offset + PCT_CHANGE_INDEX_VAL_PREV_SESSION_OFFSET);
    }

    /**
     * Percentage change of the index value in relation to its value at the end of the previous year
     *
     * @return the raw integer, the value times ten to the power of PCT_CHANGE_INDEX_VAL_PREV_YEAR_DECIMALS
     */
    public long pctChangeIndexValPrevYear() {
        return Codec.getLongLE(buffer, offset + PCT_CHANGE_INDEX_VAL_PREV_YEAR_OFFSET);
    }

    /**
     * Capitalisation of the portfolio for the closing index expressed in the currency of the index, on basis of which the closing index is calculated
     *
     * @return the raw integer, the value times ten to the power of CLOSING_CAPITALISATION_PORTFOLIO_DECIMALS
     */
    public long closingCapitalisationPortfolio() {
        return Codec.getLongLE(buffer, offset + CLOSING_CAPITALISATION_PORTFOLIO_OFFSET);
    }

    /**
     * Indicator of the index opening portfolio W(t)
     *
     * @return the raw integer, the value times ten to the power of IND_INDEX_OPENING_PORTFOLIO_DECIMALS
     */
    public long indIndexOpeningPortfolio() {
        return Codec.getLongLE(buffer, offset + IND_INDEX_OPENING_PORTFOLIO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", openingIndexValue=").append(openingIndexValue());
        builder.append(", sessionLow=").append(sessionLow());
        builder.append(", sessionHigh=").append(sessionHigh());
        builder.append(", closingIndexValue=").append(closingIndexValue());
        builder.append(", presenceFlagsIndexSummaryPresenceFlags=").append(presenceFlagsIndexSummaryPresenceFlags());
        builder.append(", sessionAvg=").append(sessionAvg());
        builder.append(", pctChangeIndexValPrevSession=").append(pctChangeIndexValPrevSession());
        builder.append(", pctChangeIndexValPrevYear=").append(pctChangeIndexValPrevYear());
        builder.append(", closingCapitalisationPortfolio=").append(closingCapitalisationPortfolio());
        builder.append(", indIndexOpeningPortfolio=").append(indIndexOpeningPortfolio());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
